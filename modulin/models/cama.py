from odoo import models, fields, api

class cama(models.Model):
     _name = 'modulin.cama'
     _description = 'modulin.cama'
     _rec_name = "numero"
     
     habitacion = fields.Many2one("modulin.habitacion", required=True)
     numero = fields.Selection([('1', 'Grande'), ('2', 'Pequena')])
     
     # Campo calculado: será False si hay algún ingreso activo en esta cama y habitación
     libre = fields.Boolean(
            string="Libre",
            compute="_compute_libre",
            store=True,
            default=True
     )
     
     # Campo que uso para el api.depends pero que no muestro porque no me interesa .views
     ingreso_ids = fields.One2many("modulin.ingreso", "cama", string="Ingresos")

     @api.depends('ingreso_ids.activo', 'ingreso_ids.habitacion', 'ingreso_ids.cama')
     def _compute_libre(self):
        for record in self:
            # Comprueba si existe algún ingreso activo asignado a esta cama y a su misma habitación
            ocupada = any(
                ing.activo and ing.habitacion == record.habitacion
                for ing in record.ingreso_ids
            )
            record.libre = not ocupada