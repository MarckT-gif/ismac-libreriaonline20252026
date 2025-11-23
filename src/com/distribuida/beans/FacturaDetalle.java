package com.distribuida.beans;

public class FacturaDetalle {

    // --- 1. ATRIBUTOS PROPIOS (Datos de la tabla) ---
    private int idFacturaDetalle;
    private int cantidad;
    private double subtotal;

    // --- 2. INYECCIÓN DE DEPENDENCIAS (Foreign Keys del diagrama) ---
    // Relación N:1 -> Un detalle pertenece a una Factura
    private Factura factura;
    // Relación N:1 -> Un detalle hace referencia a un Libro
    private Libro libro;

    // --- 3. CONSTRUCTORES ---

    // Constructor vacío por defecto
    public FacturaDetalle() { }

    // Constructor con todos los parámetros
    public FacturaDetalle(int idFacturaDetalle, int cantidad, double subtotal, Factura factura, Libro libro) {
        this.idFacturaDetalle = idFacturaDetalle;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.factura = factura;
        this.libro = libro;
    }

    // --- 4. GETTERS Y SETTERS ---

    // Getters y Setters para atributos propios
    public int getIdFacturaDetalle() {
        return idFacturaDetalle;
    }

    public void setIdFacturaDetalle(int idFacturaDetalle) {
        this.idFacturaDetalle = idFacturaDetalle;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    // Getters y Setters para las dependencias (Métodos Inyectores)
    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    // --- 5. MÉTODO toString() ---

    @Override
    public String toString() {
        String tituloLibro = (libro != null) ? libro.getTitulo() : "N/A";
        int idFactura = (factura != null) ? factura.getIdFactura() : 0;

        return "FacturaDetalle{" +
                "idFacturaDetalle=" + idFacturaDetalle +
                ", idFactura=" + idFactura +
                ", cantidad=" + cantidad +
                ", subtotal=" + subtotal +
                ", libro='" + tituloLibro + '\'' + // Mostramos solo el título para brevedad
                '}';
    }

}
