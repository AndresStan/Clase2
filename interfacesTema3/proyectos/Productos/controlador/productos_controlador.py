
from modelo.productosdb import (
    obtener_categorias,
    obtener_marcas,
    obtener_productos,
    insertar_registro
)
from PyQt6.QtCore import QLocale
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtGui import QDoubleValidator, QIntValidator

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
        self.v.pushButton_5.clicked.connect(self.nuevoRegistro)
        self.v.pushButton_6.clicked.connect(self.agregarRegistro)
        self.v.lineEdit_5.setDisabled(True)
        self.v.lineEdit_6.setDisabled(True)
        self.v.pushButton_6.setDisabled(True)
        self.v.lineEdit.setDisabled(True)
        
        self.v.lineEdit_3.setValidator(QDoubleValidator(0.01, 99999.99, 2)) #Valor minimo, maximo, numero de decimales
        self.v.lineEdit_4.setValidator(QIntValidator(1,9999))
        
        
        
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
    
    def nuevoRegistro(self):
        self.v.lineEdit.setText("")
        self.v.lineEdit_2.setText("")
        self.v.lineEdit_3.setText("")
        self.v.lineEdit_4.setText("")
        self.v.lineEdit_5.setText("")
        self.v.lineEdit_6.setText("")
        self.v.comboBox.setCurrentIndex(-1)
        self.v.comboBox_2.setCurrentIndex(-1)
        self.v.checkBox.setChecked(False)      
        self.v.checkBox_2.setChecked(False)    
         
        # Para los radio buttons radiobuttons andres futuro 
        self.v.radioButton.setAutoExclusive(False)
        self.v.radioButton.setChecked(False)
        self.v.radioButton_2.setChecked(False)
        self.v.radioButton.setAutoExclusive(True)
        
        self.v.pushButton_6.setDisabled(False)
        
    def agregarRegistro(self):
        
        if self.v.checkBox.isChecked():
            wifi = 1
        else:
            wifi = 0
            
        if self.v.checkBox_2.isChecked():
            bluetooth = 1
        else:
            bluetooth = 0
                    
        
        estado = 99
        
        if self.v.radioButton.isChecked():
            estado = 0
            
        if self.v.radioButton_2.isChecked():
            estado = 1    
        
        
        if self.v.lineEdit_3.hasAcceptableInput():
            precio_mysql=float(self.v.lineEdit_3.text().replace(".", "").replace(",","."))        
        else:
            msg = QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Precio invalido")
            msg.exec()
            return
        
        if self.v.lineEdit_4.hasAcceptableInput():
            ventas =int(self.v.lineEdit_4.text().replace(".",""))        
        else:
            msg = QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Cantidad de ventas invalida")
            msg.exec()
            return
        
        if (self.v.comboBox.currentIndex()+1 == 0):
            msg = QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Marca invalido")
            msg.exec()
            return
        
        if (self.v.comboBox_2.currentIndex()+1 == 0):
            msg = QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Categoria invalida")
            msg.exec()
            return
        
        if (estado == 99):
            msg = QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Estado invalido, porfavor marca un estado")
            msg.exec()
            return
        
        
        
        if (self.v.lineEdit_2.text() == "") or (self.v.lineEdit_2.text() == " "):
                    msg = QMessageBox()
                    msg.setWindowTitle("Aviso")
                    msg.setText("Porfavor inserta un nombre de producto")
                    msg.exec()
                    return
        
        insertar_registro(
                    self.v.lineEdit_2.text(),
                    precio_mysql,
                    ventas,
                    self.v.comboBox.currentIndex()+1,
                    self.v.comboBox_2.currentIndex()+1,
                    wifi,
                    bluetooth,
                    estado
                   )
        
        self.longitud =len(obtener_productos())-1
        self.v.pushButton_6.setDisabled(True)
        self.cargar_datos_db()


