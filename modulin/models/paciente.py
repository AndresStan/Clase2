from odoo import models, fields, api

class Paciente(models.Model):
     _name = 'modulin.paciente'
     _description = 'modulin.paciente'
     _rec_name = "Nombre"
     
     Nombre = fields.Char()
     Apellidos = fields.Char()
     telefono = fields.Char()
     direccion = fields.Char()
     poblacion = fields.Char()
     provincia = fields.Char()
     codigo_postal = fields.Char()
     telefono = fields.Char()
     fecha_nacimiento = fields.Date()
     
     
     def _get_default_country(self):
          codigo = self.env.company.country_id.code
          country = self.env['res.country'].search([('code', '=', codigo)], limit=1)
          return country

     nacionalidad = fields.Many2one('res.country', default=_get_default_country)

     
     