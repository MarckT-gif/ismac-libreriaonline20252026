package com.distribuida.beans;

public class Categoria {

    // --- 1. ATRIBUTOS PROPIOS (Datos de la tabla) ---
    private int idCategoria;
    private String categoria; // Nombre de la categoría (ej: "Ficción")
    private String descripcion;

    // --- 2. CONSTRUCTORES ---

    // Constructor vacío por defecto
    public Categoria() { }

    // Constructor con todos los parámetros
    public Categoria(int idCategoria, String categoria, String descripcion) {
        this.idCategoria = idCategoria;
        this.categoria = categoria;
        this.descripcion = descripcion;
    }

    // --- 3. GETTERS Y SETTERS ---

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // --- 4. MÉTODO toString() ---

    @Override
    public String toString() {
        return "Categoria{" +
                "idCategoria=" + idCategoria +
                ", categoria='" + categoria + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}