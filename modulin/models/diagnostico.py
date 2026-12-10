from odoo import models, fields, api

class diagnostico(models.Model):
     _name = 'modulin.diagnostico'
     _description = 'modulin.diagnostico'
     _rec_name = "id"
     
     titulo = fields.Char()
     Paciente = fields.Many2one("modulin.paciente")
     Medico = fields.Many2one("modulin.medico")
     diagnostico = fields.Char()
     fecha = fields.Date(default=fields.Date.context_today)
     
     
     