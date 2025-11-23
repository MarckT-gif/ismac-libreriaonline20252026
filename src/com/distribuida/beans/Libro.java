package com.distribuida.beans;

import java.util.Date; // Necesario para el atributo fecha_publicacion

public class Libro {

    // --- 1. ATRIBUTOS PROPIOS (Datos de la tabla) ---
    private int idLibro;
    private String titulo;
    private String editorial;
    private int numPaginas;
    private String edicion;
    private String idioma;
    private Date fechaPublicacion;
    private String descripcion;
    private String tpoPasta; // tpo_pasta en tu diagrama
    private String ISBN;
    private int numEjemplares;
    private String portada;
    private String presentacion;
    private float precio; // Utilizo float/double para precio, como en tu diagrama

    // --- 2. INYECCIÓN DE DEPENDENCIAS (Foreign Keys del diagrama) ---
    // Relación N:1 -> Un Libro tiene una Categoria
    private Categoria categoria;
    // Relación N:1 -> Un Libro tiene un Autor
    private Autor autor;

    // --- 3. CONSTRUCTORES ---

    // Constructor vacío por defecto
    public Libro() { }

    // Constructor con todos los parámetros (incluyendo dependencias)
    public Libro(int idLibro, String titulo, String editorial, int numPaginas, String edicion, String idioma, Date fechaPublicacion, String descripcion, String tpoPasta, String ISBN, int numEjemplares, String portada, String presentacion, float precio, Categoria categoria, Autor autor) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.editorial = editorial;
        this.numPaginas = numPaginas;
        this.edicion = edicion;
        this.idioma = idioma;
        this.fechaPublicacion = fechaPublicacion;
        this.descripcion = descripcion;
        this.tpoPasta = tpoPasta;
        this.ISBN = ISBN;
        this.numEjemplares = numEjemplares;
        this.portada = portada;
        this.presentacion = presentacion;
        this.precio = precio;
        this.categoria = categoria;
        this.autor = autor;
    }

    // --- 4. GETTERS Y SETTERS ---

    // Getters y Setters para atributos propios (Solo se incluyen los principales para brevedad, pero se necesitan todos)

    public int getIdLibro() { return idLibro; }
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    // ... (El resto de getters y setters para los atributos propios deben ir aquí)

    public float getPrecio() { return precio; }
    public void setPrecio(float precio) { this.precio = precio; }

    // Getters y Setters para las dependencias (Inyección)

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }


    // --- 5. MÉTODO toString() ---

    @Override
    public String toString() {
        String nombreAutor = (autor != null) ? autor.getNombre() + " " + autor.getApellido() : "N/A";
        String nombreCategoria = (categoria != null) ? categoria.getCategoria() : "N/A";

        return "Libro{" +
                "idLibro=" + idLibro +
                ", titulo='" + titulo + '\'' +
                ", precio=" + precio +
                ", autor='" + nombreAutor + '\'' +
                ", categoria='" + nombreCategoria + '\'' +
                ", ISBN='" + ISBN + '\'' +
                '}';
    }
}