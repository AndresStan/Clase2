# from odoo import http


# class Modulin(http.Controller):
#     @http.route('/modulin/modulin', auth='public')
#     def index(self, **kw):
#         return "Hello, world"

#     @http.route('/modulin/modulin/objects', auth='public')
#     def list(self, **kw):
#         return http.request.render('modulin.listing', {
#             'root': '/modulin/modulin',
#             'objects': http.request.env['modulin.modulin'].search([]),
#         })

#     @http.route('/modulin/modulin/objects/<model("modulin.modulin"):obj>', auth='public')
#     def object(self, obj, **kw):
#         return http.request.render('modulin.object', {
#             'object': obj
#         })

