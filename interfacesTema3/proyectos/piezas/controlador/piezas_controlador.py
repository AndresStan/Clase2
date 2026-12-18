from modelo.piezasdb import (
    actualizar_registro,
    obtener_piezas,
    obtener_tipos,
    insertar_registro,
    eliminar_registro
)
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtCore import QLocale
from PyQt6.QtGui import QDoubleValidator, QIntValidator
class Controller:

    def __init__(self, ventana):

        self.v = ventana #dentro de def __init__ utilizo ventana. 
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
        self.indice = 0

        # Conectar botones
        ventana.boton1.clicked.connect(self.primero)
        ventana.boton2.clicked.connect(self.ant)
        ventana.boton3.clicked.connect(self.sig)
        ventana.boton4.clicked.connect(self.ult)
        ventana.botonN.clicked.connect(self.nuevo_registro)
        ventana.botonG.clicked.connect(self.guardarRegistros)
        ventana.botonActu.clicked.connect(self.func_actualizar_registro)
        ventana.botonEliminar.clicked.connect(self.eliminar_registro)
        
        self.v.campo3.setValidator(QDoubleValidator(0.01, 99.99, 2)) #Valor minimo, maximo, numero de decimales
        self.v.campo4.setValidator(QIntValidator(1,9999))
        
        

        self.cargar_combobox()
        self.cargar_datos_db()

    def cargar_combobox(self):

        tipos = obtener_tipos()

        for tipo in tipos:
            self.v.campo5.addItem(tipo[1], tipo[0])

    def cargar_datos_db(self):
        self.resultado = obtener_piezas()

        if self.resultado:
            self.indice = 0
            self.mostrar_registros()

    def primero(self):
        self.indice=0
        self.mostrar_registros()

    def ant(self):
        
        if self.indice>0:
            self.indice-=1
            self.mostrar_registros()
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Ya no hay más registros")
            msg.exec()

    def sig(self):
        self.indice+=1
        if self.indice<len(self.resultado):
            self.mostrar_registros()
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Ya no hay más registros")
            msg.exec()

    def ult(self):
        self.indice=(len(self.resultado)-1)
        self.mostrar_registros()


    def mostrar_registros(self):
        print(self.resultado[self.indice][2])
        self.v.campo1.setText(str(self.resultado[self.indice][0]))
        self.v.campo2.setText(self.resultado[self.indice][1])
        self.v.campo3.setText(QLocale().toString((self.resultado[self.indice][2]),'f',2))
        self.v.campo4.setText(str(self.resultado[self.indice][3]))
        self.v.campo5.setCurrentIndex(self.resultado[self.indice][4]-1)
        self.v.botonG.setDisabled(True)
        
    def func_actualizar_registro(self):
    
        if self.v.campo3.hasAcceptableInput():
            precio_mysql=float(self.v.campo3.text().replace(".", "").replace(",","."))        
        else:
            msg = QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Precio invalido")
            msg.exec()
            return
            
            
        if self.v.campo4.hasAcceptableInput():
                cantidad_mysql=int(self.v.campo4.text().replace(".",""))        
        else:
                msg = QMessageBox()
                msg.setWindowTitle("Aviso")
                msg.setText("Cantidad invalida")
                msg.exec()
                return
            
        if (self.v.campo5.currentIndex()+1 == 0):
                msg = QMessageBox()
                msg.setWindowTitle("Aviso")
                msg.setText("Tipo invalido")
                msg.exec()
                return
                
        actualizar_registro(self.v.campo2.text(), precio_mysql, cantidad_mysql, self.v.campo5.currentIndex()+1, self.v.campo1.text(),)
        self.cargar_datos_db()
        self.mostrar_registros()
        self.v.botonG.setDisabled(True)
        
        
    def eliminar_registro(self):
        
        dlg=QMessageBox(self.v)
        dlg.setWindowTitle("Confirmación")
        dlg.setText("¿Esta seguro que quiere eliminar este regitro?")
        dlg.setStandardButtons(QMessageBox.StandardButton.Yes | QMessageBox.StandardButton.No)
        
        if dlg.exec() == QMessageBox.StandardButton.Yes:
             eliminar_registro(self.v.campo1.text())
        
        
  
        self.cargar_datos_db()
        self.mostrar_registros()               
                  
       
    
    def nuevo_registro(self):
        self.v.botonG.setDisabled(False)
        self.v.campo1.setText(str(len(self.resultado)+1)) # Sin el +1 porque queremos ver el siguiente
        self.v.campo2.setText("")
        self.v.campo3.setText("")
        self.v.campo4.setText("")
        self.v.campo5.setCurrentIndex(-1)
        self.v.botonG.setDisabled(False)
        
    def guardarRegistros(self):
       
        if self.v.campo3.hasAcceptableInput():
            precio_mysql=float(self.v.campo3.text().replace(".", "").replace(",","."))        
        else:
            msg = QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Precio invalido")
            msg.exec()
            return
        
        if self.v.campo4.hasAcceptableInput():
            cantidad_mysql=int(self.v.campo4.text().replace(".",""))        
        else:
            msg = QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Cantidad invalida")
            msg.exec()
            return
        
        if (self.v.campo5.currentIndex()+1 == 0):
            msg = QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Tipo invalido")
            msg.exec()
            return
        
        insertar_registro(self.v.campo2.text(), precio_mysql, cantidad_mysql, self.v.campo5.currentIndex()+1)
        self.cargar_datos_db()
        self.mostrar_registros()
        self.v.botonG.setDisabled(True)
        