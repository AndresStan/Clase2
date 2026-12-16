# -*- coding: utf-8 -*-

################################################################################
## Form generated from reading UI file 'EjercicioPack4Padre.ui'
##
## Created by: Qt User Interface Compiler version 6.12.0
##
## WARNING! All changes made in this file will be lost when recompiling UI file!
################################################################################

from PySide6.QtCore import (QCoreApplication, QDate, QDateTime, QLocale,
    QMetaObject, QObject, QPoint, QRect,
    QSize, QTime, QUrl, Qt)
from PySide6.QtGui import (QBrush, QColor, QConicalGradient, QCursor,
    QFont, QFontDatabase, QGradient, QIcon,
    QImage, QKeySequence, QLinearGradient, QPainter,
    QPalette, QPixmap, QRadialGradient, QTransform)
from PySide6.QtWidgets import (QApplication, QHBoxLayout, QMainWindow, QMenuBar,
    QPushButton, QSizePolicy, QStatusBar, QVBoxLayout,
    QWidget)

class Ui_MainWindow(object):
    def setupUi(self, MainWindow):
        if not MainWindow.objectName():
            MainWindow.setObjectName(u"MainWindow")
        MainWindow.resize(366, 132)
        self.centralwidget = QWidget(MainWindow)
        self.centralwidget.setObjectName(u"centralwidget")
        self.verticalLayout = QVBoxLayout(self.centralwidget)
        self.verticalLayout.setObjectName(u"verticalLayout")
        self.horizontalLayout = QHBoxLayout()
        self.horizontalLayout.setObjectName(u"horizontalLayout")
        self.BotonCarreras = QPushButton(self.centralwidget)
        self.BotonCarreras.setObjectName(u"BotonCarreras")

        self.horizontalLayout.addWidget(self.BotonCarreras)

        self.BotonClubes = QPushButton(self.centralwidget)
        self.BotonClubes.setObjectName(u"BotonClubes")

        self.horizontalLayout.addWidget(self.BotonClubes)

        self.BotonCorredores = QPushButton(self.centralwidget)
        self.BotonCorredores.setObjectName(u"BotonCorredores")

        self.horizontalLayout.addWidget(self.BotonCorredores)

        self.BotonInscripciones = QPushButton(self.centralwidget)
        self.BotonInscripciones.setObjectName(u"BotonInscripciones")

        self.horizontalLayout.addWidget(self.BotonInscripciones)


        self.verticalLayout.addLayout(self.horizontalLayout)

        self.BotonSalir = QPushButton(self.centralwidget)
        self.BotonSalir.setObjectName(u"BotonSalir")

        self.verticalLayout.addWidget(self.BotonSalir)

        MainWindow.setCentralWidget(self.centralwidget)
        self.menubar = QMenuBar(MainWindow)
        self.menubar.setObjectName(u"menubar")
        self.menubar.setGeometry(QRect(0, 0, 366, 33))
        MainWindow.setMenuBar(self.menubar)
        self.statusbar = QStatusBar(MainWindow)
        self.statusbar.setObjectName(u"statusbar")
        MainWindow.setStatusBar(self.statusbar)

        self.retranslateUi(MainWindow)

        QMetaObject.connectSlotsByName(MainWindow)
    # setupUi

    def retranslateUi(self, MainWindow):
        MainWindow.setWindowTitle(QCoreApplication.translate("MainWindow", u"MainWindow", None))
        self.BotonCarreras.setText(QCoreApplication.translate("MainWindow", u"Carreras", None))
        self.BotonClubes.setText(QCoreApplication.translate("MainWindow", u"Clubes", None))
        self.BotonCorredores.setText(QCoreApplication.translate("MainWindow", u"Corredores", None))
        self.BotonInscripciones.setText(QCoreApplication.translate("MainWindow", u"Inscripciones", None))
        self.BotonSalir.setText(QCoreApplication.translate("MainWindow", u"Salir", None))
    # retranslateUi

