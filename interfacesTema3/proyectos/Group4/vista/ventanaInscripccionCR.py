from vista.ventanaInscripccion import Ui_MainWindowInscripccion
from PyQt6.QtCore import QSize, Qt
from PyQt6.QtWidgets import QButtonGroup, QStyleFactory , QStatusBar, QApplication, QMainWindow, QHBoxLayout, QWidget, QVBoxLayout, QPushButton, QRadioButton, QGroupBox, QGridLayout, QStackedLayout, QTabWidget, QLabel, QLineEdit, QTextEdit, QCheckBox, QToolBar, QDialog
class InscripccionMainWindow(QMainWindow, Ui_MainWindowInscripccion):
    
    def __init__(self):
        super(InscripccionMainWindow, self).__init__()
        self.setupUi(self)
        self.show()
        
# app = QApplication([])
# ventana = MainWindow()
# app.exec()