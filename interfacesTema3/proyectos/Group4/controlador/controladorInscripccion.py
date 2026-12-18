from PyQt6.QtCore import QLocale
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtGui import QDoubleValidator, QIntValidator

from modelo.Atletismodb import (
    obtener_carreras,
    obtener_inscripccion,
    insertar_inscripccion,
    obtener_corredores
)

class ControllerInscripccion:

    def __init__(self, ventana):

        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
         
        
        self.v = ventana #dentro de def __init__ utilizo ventana. 
   
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
        self.contador = 0;        
        self.longitud =len(obtener_inscripccion())-1
        self.cargar_datos_db()
        self.cargar_corredores()
        self.cargar_carreras()
        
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
        
    def cargar_corredores(self):
       resultado2 = obtener_corredores()
       for corredor in resultado2:
          # Andres del futuro esto es asi porque para un addAll de un comboBox primero pones addAll("String visible, numeroIndex") y no al reves
          self.v.comboBox.addItem(corredor[1], corredor[0])
            
    def cargar_carreras(self):
        resultado3 = obtener_carreras()
        for carrera in resultado3:
            # Andres del futuro esto es asi porque para un addAll de un comboBox primero pones addAll("String visible, numeroIndex") y no al reves
            self.v.comboBox_2.addItem(carrera[1], carrera[0])
                    
            
    def cargar_datos_db(self):
        resultado = obtener_inscripccion()
        self.v.LineEditId.setText(str(resultado[self.contador][0]))
        self.v.LineEditDorsal.setText(str(resultado[self.contador][3]))
        self.v.comboBox.setCurrentIndex(resultado[self.contador][1]-1)
        self.v.comboBox_2.setCurrentIndex(resultado[self.contador][2]-1)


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


