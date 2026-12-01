package modelo;

public class Libro {

    private String titulo;
    private String autor;
    private Double ano;
    private String categoria;
    private Byte[] contenido;

    public Libro(String titulo, String autor, Double ano, String categoria, Byte[] contenido) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.categoria = categoria;
        this.contenido = contenido;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Double getAno() {
        return ano;
    }

    public void setAno(Double ano) {
        this.ano = ano;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Byte[] getContenido() {
        return contenido;
    }

    public void setContenido(Byte[] contenido) {
        this.contenido = contenido;
    }
}
