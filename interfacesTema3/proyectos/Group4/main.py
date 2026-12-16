from PyQt6.QtWidgets import QApplication
from PyQt6.QtCore import QLocale
from controlador.controladorPadre import ControllerPadre
from vista.ventanaPadreCR import PadreMainWindow
from controlador.controladorPadre import ControllerPadre



app = QApplication([])
QLocale.setDefault(QLocale(QLocale.Language.Spanish, QLocale.Country.Spain))
ventana = PadreMainWindow()
controlador = ControllerPadre(ventana)
ventana.show()
app.exec()