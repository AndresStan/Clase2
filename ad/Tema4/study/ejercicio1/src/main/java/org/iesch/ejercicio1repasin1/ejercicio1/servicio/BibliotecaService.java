package org.iesch.ejercicio1repasin1.ejercicio1.servicio;


import org.iesch.ejercicio1repasin1.ejercicio1.modelo.Categoria;
import org.iesch.ejercicio1repasin1.ejercicio1.modelo.Libro;
import org.iesch.ejercicio1repasin1.ejercicio1.repositorio.CategoriaRepositorio;
import org.iesch.ejercicio1repasin1.ejercicio1.repositorio.LibroRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BibliotecaService {

    @Autowired
    CategoriaRepositorio categoriaRepositorio;

    @Autowired
    LibroRepositorio libroRepositorio;


    public void crearCategoria(String s) {



    }

    public void crearLibro(String titulo, String autor, long l) {
    }

    public Iterable<Categoria> listarCategorias() {
        return null;
    }

    public Iterable<Libro> listarLibros(Long aLong) {
        return null;
    }

    public void borrarLibro(long l) {
    }

    public void borrarCategoria(long l) {
    }

    public void cambiarCategoria(Long libro, long l) {
    }
}
