from odoo import models, fields, api
from datetime import timedelta
from odoo import models, fields, api
from odoo.exceptions import ValidationError

class ingreso(models.Model):
     _name = 'modulin.ingreso'
     _description = 'modulin.ingreso'
     _rec_name = "id"
     
     habitacion = fields.Many2one("modulin.habitacion")
     #Para que solo salgan las camas de las habitaciones elegidas y que esten libres
     cama = fields.Many2one("modulin.cama", domain="[('habitacion', '=', habitacion), ('libre', '=', True)]")
     nombreCama = fields.Selection(related='cama.numero')
     fecha_ingreso = fields.Date(required=True, default=fields.Date.context_today)
     
     sintomas = fields.Char()
     activo = fields.Boolean(default=True)
     


     # Nuevo campo calculado
     dias_ingresado = fields.Integer(
          compute="_compute_dias_ingresado",
          store=True
     )

     @api.depends('fecha_ingreso')
     def _compute_dias_ingresado(self):
          hoy = fields.Date.context_today(self)
          for record in self:
               if record.fecha_ingreso:
                    fecha_fin = hoy
                    diferencia = (fecha_fin - record.fecha_ingreso).days
                    record.dias_ingresado = max(diferencia, 0)
               else:
                    record.dias_ingresado = 0

     @api.constrains('fecha_ ingreso')
     def _check_fecha_ingreso_semana(self):
        hoy = fields.Date.context_today(self)
        hace_una_semana = hoy - timedelta(days=7)

        for record in self:
            if record.fecha_ingreso:
                if record.fecha_ingreso < hace_una_semana:
                    raise ValidationError("No se pueden registrar ingresos con más de una semana de antigüedad.")
                if record.fecha_ingreso > hoy:
                    raise ValidationError("La fecha de ingreso no puede ser futura.")
