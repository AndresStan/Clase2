from PyQt6.QtCore import QLocale
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtGui import QDoubleValidator, QIntValidator

class ControllerInscripccion:

    def __init__(self, ventana):

        self.v = ventana #dentro de def __init__ utilizo ventana. 
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
         
        