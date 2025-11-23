package com.distribuida.principal;

import com.distribuida.beans.*; // Importamos todos los beans que necesitamos
import java.util.ArrayList;   // Necesario para crear la lista de detalles
import java.util.Date;        // Necesario para la fecha de la factura
import java.util.List;        // Necesario para el tipo de lista

public class FacturaDetallePrincipal {

    public static void main(String[] args) {

        // --- 1. PREPARACIÓN DE OBJETOS BASE (Las Dependencias más lejanas) ---

        // Cliente (Dependencia de Factura)
        Cliente cliente = new Cliente(1, "1723601470", "Juan", "Taipe", "Av. Tumbaco", "0989950500", "jtaipe@correo.com");

        // Autor y Categoría (Dependencias de Libro)
        Autor autorA = new Autor(1, "Gabriel", "García Márquez", "...", "...", "...");
        Categoria catFiccion = new Categoria(10, "Ficción", "Novelas");

        // Libros (Dependencias de FacturaDetalle)
        Libro libro1 = new Libro();
        libro1.setIdLibro(1);
        libro1.setTitulo("Cien años de soledad");
        libro1.setPrecio(15.50f);
        libro1.setAutor(autorA);
        libro1.setCategoria(catFiccion);

        Libro libro2 = new Libro();
        libro2.setIdLibro(2);
        libro2.setTitulo("El amor en los tiempos del cólera");
        libro2.setPrecio(12.00f);
        libro2.setAutor(autorA);
        libro2.setCategoria(catFiccion);

        // --- 2. CREACIÓN DE LA FACTURA PRINCIPAL ---

        Factura factura = getFactura(cliente, libro1, libro2);

        // --- 5. IMPRESIÓN Y VERIFICACIÓN ---

        System.out.println("--- PRUEBA DE LA FACTURA COMPLETA ---");
        System.out.println(factura.toString()); // Muestra la Factura y el Cliente

        System.out.println("\n--- DETALLES DE LA COMPRA (Verificación de la Lista) ---");
        for (FacturaDetalle detalle : factura.getDetalles()) {
            System.out.println(detalle.toString()); // Muestra cada detalle y el libro
        }
    }

    private static Factura getFactura(Cliente cliente, Libro libro1, Libro libro2) {
        Factura factura = new Factura();
        factura.setIdFactura(100);
        factura.setNumFactura("FAC-0002");
        factura.setFecha(new Date());
        factura.setCliente(cliente); // Inyección de Cliente

        // --- 3. CREACIÓN Y ASOCIACIÓN DE DETALLES (Líneas de la compra) ---

        // Detalle 1: 2 unidades de "Cien años de soledad"
        double subtotal1 = 2 * libro1.getPrecio();
        FacturaDetalle det1 = new FacturaDetalle(1, 2, subtotal1, factura, libro1);

        // Detalle 2: 1 unidad de "El amor en los tiempos del cólera"
        double subtotal2 = 1 * libro2.getPrecio();
        FacturaDetalle det2 = new FacturaDetalle(2, 1, subtotal2, factura, libro2);

        // Lista de detalles
        List<FacturaDetalle> listaDetalles = new ArrayList<>();
        listaDetalles.add(det1);
        listaDetalles.add(det2);

        // --- 4. INYECCIÓN FINAL Y CÁLCULO DE TOTALES ---

        // 4.1. Inyectar la lista de detalles en la Factura
        factura.setDetalles(listaDetalles); // Esto completa la relación UNO a MUCHOS

        // 4.2. Recalcular y asignar totales
        double neto = subtotal1 + subtotal2; // 31.00 + 12.00 = 43.00
        double iva = neto * 0.15; // Asumiendo 15% de IVA
        double total = neto + iva;

        factura.setTotalNeto(neto);
        factura.setIva(iva);
        factura.setTotal(total);
        return factura;
    }
}