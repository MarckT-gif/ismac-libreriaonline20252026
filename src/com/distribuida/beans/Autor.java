package com.distribuida.beans;

public class Autor {

    // --- 1. ATRIBUTOS PROPIOS (Datos de la tabla) ---
    private int idAutor;
    private String nombre;
    private String apellido;
    private String direccion;
    private String telefono;
    private String correo;

    // --- 2. CONSTRUCTORES ---

    // Constructor vacío por defecto
    public Autor() { }

    // Constructor con todos los parámetros
    public Autor(int idAutor, String nombre, String apellido, String direccion, String telefono, String correo) {
        this.idAutor = idAutor;
        this.nombre = nombre;
        this.apellido = apellido;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }

    // --- 3. GETTERS Y SETTERS ---

    public int getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(int idAutor) {
        this.idAutor = idAutor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // --- 4. MÉTODO toString() ---

    @Override
    public String toString() {
        return "Autor{" +
                "idAutor=" + idAutor +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", correo='" + correo + '\'' +
                '}';
    }
}