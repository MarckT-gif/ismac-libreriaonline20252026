package com.distribuida.beans;

public class FacturaDetalle {

    // atributos propios
    private int idFacturaDetalle;
    private int cantidad;
    private double subtotal;

    // INYECCIÓN DE DEPENDENCIAS  ---

    private Factura factura;

    private Libro libro;

    //  CONSTRUCTORES ---

    public FacturaDetalle() { }

    public FacturaDetalle(int idFacturaDetalle, int cantidad, double subtotal, Factura factura, Libro libro) {
        this.idFacturaDetalle = idFacturaDetalle;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.factura = factura;
        this.libro = libro;
    }

    // --- GETTERS Y SETTERS ---

    // Getters y Setters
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

    // --- MÉTODO toString() ---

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
