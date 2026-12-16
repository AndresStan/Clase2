
from modelo.Atletismodb import (
    obtener_carreras,
   insertar_carrera
)

from PyQt6.QtCore import QDate, QLocale
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtGui import QDoubleValidator, QIntValidator


from PyQt6.QtCore import QLocale
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtGui import QDoubleValidator, QIntValidator

class ControllerCarrera:

    def __init__(self, ventana):

        self.v = ventana #dentro de def __init__ utilizo ventana. 
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
            
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
        self.contador = 0;        
        self.longitud =len(obtener_carreras())-1
        self.cargar_datos_db()
        
        
        self.v.pushButton.clicked.connect(self.primero)
        self.v.pushButton_2.clicked.connect(self.ant)
        self.v.pushButton_3.clicked.connect(self.sig)
        self.v.pushButton_4.clicked.connect(self.ult)
        
        self.v.pushButton_5.clicked.connect(self.nuevoRegistro)
        self.v.pushButton_6.clicked.connect(self.agregarRegistro)
        
        
        # self.v.lineEdit_5.setDisabled(True)
        # self.v.lineEdit_6.setDisabled(True)
        self.v.pushButton_6.setDisabled(True)
        self.v.lineEdit.setDisabled(True)
        
        
    def primero(self):
            self.contador=0
            self.cargar_datos_db()    
    
    def ant(self):
            if self.contador>0:
                self.contador-=1
                self.cargar_datos_db()
            else:
                msg=QMessageBox()
                msg.setWindowTitle("Aviso")
                msg.setText("Ya no hay más registros")
                msg.exec()
    
    def sig(self):
            if self.contador<self.longitud:
                self.contador+=1
                self.cargar_datos_db()
            else:
                msg=QMessageBox()
                msg.setWindowTitle("Aviso")
                msg.setText("Ya no hay más registros")
                msg.exec()
    
    def ult(self):
            self.contador=self.longitud
            self.cargar_datos_db()        
        
    def cargar_datos_db(self):
        resultado = obtener_carreras()
        self.v.lineEdit.setText(str(resultado[self.contador][0]))
        self.v.lineEdit_2.setText((resultado[self.contador][1]))
        self.v.lineEdit_3.setText(str(resultado[self.contador][2]))
        self.v.dateEdit.setDate(resultado[self.contador][3])
        self.v.lineEdit_4.setText(str(resultado[self.contador][4]))

    
    def nuevoRegistro(self):
        self.v.lineEdit.setText("")
        self.v.lineEdit_2.setText("")
        self.v.lineEdit_3.setText("")
        self.v.lineEdit_4.setText("")
        self.v.dateEdit.setDate(QDate.currentDate())
        print(self.v.dateEdit.date().toString("dd/MM/yyyy"))
        self.v.pushButton_6.setDisabled(False)

    def agregarRegistro(self):
        
    
        insertar_carrera(
                        self.v.lineEdit.text(),
                        self.v.lineEdit_2.text(),
                        self.v.lineEdit_3.text(),
                        self.v.lineEdit_4.text(),
                        self.v.dateEdit.date()
                    )
        
        self.longitud =len(obtener_carreras())-1
        self.v.pushButton_6.setDisabled(True)
        self.cargar_datos_db()


