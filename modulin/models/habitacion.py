from odoo import models, fields, api

class habitacion(models.Model):
     _name = 'modulin.habitacion'
     _description = 'modulin.habitacion'
     _rec_name = "Nombre"
     
     Nombre = fields.Char()
     camas = fields.One2many("modulin.cama", "habitacion")
     