from vista.ventanaClubes import Ui_MainWindowClubes
from PyQt6.QtCore import QSize, Qt
from PyQt6.QtWidgets import QButtonGroup, QStyleFactory , QStatusBar, QApplication, QMainWindow, QHBoxLayout, QWidget, QVBoxLayout, QPushButton, QRadioButton, QGroupBox, QGridLayout, QStackedLayout, QTabWidget, QLabel, QLineEdit, QTextEdit, QCheckBox, QToolBar, QDialog
class ClubesMainWindow(QMainWindow, Ui_MainWindowClubes):
    
    def __init__(self):
        super(ClubesMainWindow, self).__init__()
        self.setupUi(self)
        self.show()
        
# app = QApplication([])
# ventana = MainWindow()
# app.exec()