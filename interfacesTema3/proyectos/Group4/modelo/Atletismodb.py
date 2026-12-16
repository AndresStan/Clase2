from modelo.conexionAtletismo import conectar

def obtener_carreras():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT id, carrera, distancia, fecha, Importe FROM carreras"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado

# def obtener_marcas():
#     con = conectar()
#     cursor = con.cursor()
#     sql="SELECT Id, Marca FROM marcas"
#     cursor = con.cursor()
#     cursor.execute(sql)
#     resultado = cursor.fetchall()
#     return resultado

# def obtener_productos():
#     con = conectar()
#     cursor = con.cursor()
#     sql="SELECT pr.Id, pr.producto, pr.precio, pr.ventas, c.id as idmarca, m.id, pr.wifi, pr.bluetooth, pr.estado FROM PRODUCTOS pr JOIN marcas m on pr.categoria = m.id JOIN categorias c ON pr.categoria = c.id"
#     cursor = con.cursor()
#     cursor.execute(sql)
#     resultado = cursor.fetchall()
#     return resultado

def insertar_carrera(id, carrera, distancia, fecha, importe):
    con = conectar()
    cursor = con.cursor()
    sql = "INSERT INTO carreras (id, carrera, distancia, fecha, importe) VALUES (%s,%s,%s,%s,%s)"
    datos = (id, carrera, distancia, fecha, importe)
    cursor.execute(sql, datos)
    # MUY IMPORTANTE, SI NO PONES ESTO NO SE GUARDA EN BBDD
    con.commit()
    print("Registro guardado")