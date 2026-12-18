from PyQt6.QtCore import QLocale
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtGui import QDoubleValidator, QIntValidator
from vista.ventanaCarreraCR import CarreraMainWindow
from controlador.controladorCarrera import ControllerCarrera
from vista.ventanaInscripccionCR import InscripccionMainWindow
from controlador.controladorInscripccion import ControllerInscripccion
from vista.ventanaClubCR import ClubesMainWindow
from controlador.controladorClub import ControllerClub
from vista.ventanaCorredoresCR import CorredorMainWindow
from controlador.controladorCorredor import ControllerCorredor
class ControllerPadre:

    def __init__(self, ventana):

        self.v = ventana #dentro de def __init__ utilizo ventana. 
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
        
        self.v.BotonCarreras.clicked.connect(self.abrir_ventana_carreras)
        self.v.BotonInscripciones.clicked.connect(self.abrir_ventana_inscripccion)
        self.v.BotonClubes.clicked.connect(self.abrir_ventana_clubes)
        self.v.BotonCorredores.clicked.connect(self.abrir_ventana_corredores)
        
    def abrir_ventana_carreras(self):
        self.ventana = CarreraMainWindow()
        self.v.controlador = ControllerCarrera(self.ventana)
        self.ventana.show()
        
    def abrir_ventana_clubes(self):
        self.ventana = ClubesMainWindow()
        self.v.controlador = ControllerClub(self.ventana)
        self.ventana.show()
        
    def abrir_ventana_corredores(self):
        self.ventana = CorredorMainWindow()
        self.v.controlador = ControllerCorredor(self.ventana)
        self.ventana.show()    
        
    def abrir_ventana_inscripccion(self):
        self.ventana = InscripccionMainWindow()
        self.v.controlador = ControllerInscripccion(self.ventana)
        self.ventana.show()
        
        


