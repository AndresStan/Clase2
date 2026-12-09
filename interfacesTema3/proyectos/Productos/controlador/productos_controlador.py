
from modelo.productosdb import (
    obtener_categorias,
    obtener_marcas,
    obtener_productos
)
from PyQt6.QtCore import QLocale
from PyQt6.QtWidgets import QMessageBox

class Controller:

    def __init__(self, ventana):

        self.v = ventana #dentro de def __init__ utilizo ventana. 
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
        self.contador = 0;        
        
        self.longitud =len(obtener_productos())-1
        self.cargarMarcas()
        self.cargarCategorias()
        self.cargar_datos_db()
        
        self.v.pushButton.clicked.connect(self.primero)
        self.v.pushButton_2.clicked.connect(self.ant)
        self.v.pushButton_3.clicked.connect(self.sig)
        self.v.pushButton_4.clicked.connect(self.ult)
        
        
    def primero(self):
            self.contador=0
            self.cargar_datos_db()    
    
    def ant(self):
            if self.contador>0:
                self.contador-=1
                self.mostrar_registros()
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
        resultado = obtener_productos()
        self.v.lineEdit.setText(str(resultado[self.contador][0]))
        self.v.lineEdit_2.setText(str(resultado[self.contador][1]))
        self.v.lineEdit_3.setText(QLocale().toString((resultado[self.contador][2]),'f',2))
        self.v.lineEdit_4.setText(QLocale().toString((resultado[self.contador][3])))
        
        #campos calculados
        importe = (resultado[0][2])*resultado[self.contador][3]
        self.v.lineEdit_5.setText(QLocale().toString((importe),'f', 2))
        self.v.lineEdit_6.setText(QLocale().toString((importe*1.21),'f',2))
        
        
        self.v.checkBox.setChecked(resultado[self.contador][6])
        self.v.checkBox_2.setChecked(resultado[self.contador][7])
        
        self.v.comboBox.setCurrentIndex(resultado[self.contador][4]-1)
        self.v.comboBox_2.setCurrentIndex(resultado[self.contador][5]-1)
        
        
        self.v.radioButton.setChecked(resultado[self.contador][8])
        self.v.radioButton_2.setChecked(resultado[self.contador][8])
        
    def cargarMarcas(self):
        resultado = obtener_marcas()
        for marca in resultado:
            # Andres del futuro esto es asi porque para un addAll de un comboBox primero pones addAll("String visible, numeroIndex") y no al reves
            self.v.comboBox.addItem(marca[1], marca[0])
    
    def cargarCategorias(self):
            resultado = obtener_categorias()
            print(resultado)
            for categoria in resultado:
                # Andres del futuro esto es asi porque para un addAll de un comboBox primero pones addAll("String visible, numeroIndex") y no al reves
                self.v.comboBox_2.addItem(categoria[1], categoria[0])        
        
        
        
        
        

