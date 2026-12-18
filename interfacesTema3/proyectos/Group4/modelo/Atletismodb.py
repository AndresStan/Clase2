from modelo.conexionAtletismo import conectar

def obtener_carreras():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT id, carrera, distancia, fecha, Importe FROM carreras"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado



def obtener_inscripccion():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT id, Corredor, Carrera, Dorsal FROM inscripciones"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado

def obtener_corredores():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT id, Corredor, club, descuento FROM corredores"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado

def obtener_clubes():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT id, club FROM Clubes"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado

def insertar_clubes(club):
    con = conectar()
    cursor = con.cursor()
    sql = "INSERT INTO clubes (club) VALUES (%s)"
    datos = (club)
    cursor.execute(sql, datos)
    # MUY IMPORTANTE, SI NO PONES ESTO NO SE GUARDA EN BBDD
    con.commit()


def insertar_carrera(carrera, distancia, fecha, importe):
    con = conectar()
    cursor = con.cursor()
    sql = "INSERT INTO carreras (carrera, distancia, fecha, importe) VALUES (%s,%s,%s,%s)"
    datos = (carrera, distancia, fecha, importe)
    cursor.execute(sql, datos)
    # MUY IMPORTANTE, SI NO PONES ESTO NO SE GUARDA EN BBDD
    con.commit()
    print("Registro guardado")
    
def insertar_inscripccion(Corredor, Carrera, Dorsal):
    con = conectar()
    cursor = con.cursor()
    sql = "INSERT INTO inscripciones (Corredor, Carrera, Dorsal) VALUES (%s,%s,%s)"
    datos = (Corredor, Carrera, Dorsal)
    cursor.execute(sql, datos)
    # MUY IMPORTANTE, SI NO PONES ESTO NO SE GUARDA EN BBDD
    con.commit()
    print("Registro guardado")