from odoo import models, fields, api

class Medico(models.Model):
     _name = 'modulin.medico'
     _description = 'modulin.medico'
     _rec_name = "Nombre"
     
     Nombre = fields.Char()
     Apellidos = fields.Char()
     telefono = fields.Char()
     especialidad = fields.Char()
     numero_de_colegiado = fields.Char()
     foto = fields.Image(string="Foto", max_width=256, max_height=256)
     
     
     _sql_constraints = [
        (
            'numero_de_colegiado_unique',                # 1. Nombre interno de la restricción
            'UNIQUE(numero_de_colegiado)',                # 2. Regla SQL
            'El número de colegiado ya existe. Debe ser único.'  # 3. Mensaje de error al usuario
        )
    ]     