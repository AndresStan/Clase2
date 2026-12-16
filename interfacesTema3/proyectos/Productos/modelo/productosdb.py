from modelo.conexion import conectar

def obtener_categorias():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT id, categoria FROM categorias"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado

def obtener_marcas():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT Id, Marca FROM marcas"
    cursor = con.cursor()
    cursor.execute(sql)
    resultado = cursor.fetchall()
    return resultado

def obtener_productos():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT pr.Id, pr.producto, pr.precio, pr.ventas, c.id as idmarca, m.id, pr.wifi, pr.bluetooth, pr.estado FROM PRODUCTOS pr JOIN marcas m on pr.categoria = m.id JOIN categorias c ON pr.categoria = c.id"
    cursor = con.cursor()
    cursor.execute(sql)
    resultado = cursor.fetchall()
    return resultado

def insertar_registro(producto, precio, ventas, marca, categoria, wifi, bluetooth, estado):
    con = conectar()
    cursor = con.cursor()
    sql = "INSERT INTO productos (producto, precio, ventas, marca, categoria, wifi, bluetooth, estado) VALUES (%s,%s,%s,%s,%s,%s,%s,%s)"
    datos = (producto, precio, ventas, marca, categoria, wifi, bluetooth, estado)
    cursor.execute(sql, datos)
    # MUY IMPORTANTE, SI NO PONES ESTO NO SE GUARDA EN BBDD
    con.commit()
    print("Registro guardado")