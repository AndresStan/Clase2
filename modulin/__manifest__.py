{
    'name': "modulin",

    'summary': "Este es mi pequeño gran modulo",

    'description': """
Este va a ser mi pedazo de modulo para estudiar el dia de antes de el examen de odoo sabes es loco que solo estudie las cosas casi que el dia de antes y me este sacando este puto grado de mierda
    """,

    'author': "StanStash",
    'website': "https://www.stanstash.org",

    # Categories can be used to filter modules in modules listing
    # Check https://github.com/odoo/odoo/blob/15.0/odoo/addons/base/data/ir_module_category_data.xml
    # for the full list
    'category': 'Uncategorized',
    'version': '0.2',

    # any module necessary for this one to work correctly
    'depends': ['base'],

    # always loaded
    'data': [
        'security/ir.model.access.csv',
        'views/views.xml',
        'views/templates.xml',
    ],
    # only loaded in demonstration mode
    'demo': [
        'demo/medicos.xml',
        'demo/pacientes.xml',
    ],
}

