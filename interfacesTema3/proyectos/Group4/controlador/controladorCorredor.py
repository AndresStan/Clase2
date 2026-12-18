from PyQt6.QtCore import QLocale
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtGui import QDoubleValidator, QIntValidator

from modelo.Atletismodb import (
    obtener_clubes,
    insertar_clubes
)

class ControllerCorredor:

    def __init__(self, ventana):

        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
         
        
        self.v = ventana #dentro de def __init__ utilizo ventana. 
   
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
        self.contador = 0;        
        self.longitud =len(obtener_clubes())-1
        self.cargar_datos_db()
    
        
        self.v.pushButton.clicked.connect(self.primero)
        self.v.pushButton_2.clicked.connect(self.ant)
        self.v.pushButton_3.clicked.connect(self.sig)
        self.v.pushButton_4.clicked.connect(self.ult)
        
        self.v.pushButton_5.clicked.connect(self.nuevoRegistro)
        self.v.pushButton_6.clicked.connect(self.agregarRegistro)
        
        
        self.v.LineEditId.setDisabled(True)
        self.v.pushButton_6.setDisabled(True)
       
        
        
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
        resultado = obtener_clubes()
        self.v.LineEditId.setText(str(resultado[self.contador][0]))
        

    def nuevoRegistro(self):
        self.v.LineEditId.setText("")
        self.v.LineEditDorsal.setText("")
        self.v.comboBox.setCurrentIndex(-1)
        self.v.comboBox_2.setCurrentIndex(-1)
     
        self.v.pushButton_6.setDisabled(False)

    def agregarRegistro(self):

        insertar_inscripccion(
                        self.v.comboBox.currentIndex()+1,
                        self.v.comboBox_2.currentIndex()+1,
                        self.v.LineEditDorsal.text()
        )
        
        self.longitud =len(obtener_inscripccion())-1
        self.contador = self.longitud
        self.v.pushButton_6.setDisabled(True)
        self.cargar_datos_db()


