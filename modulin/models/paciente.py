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
     