package com.distribuida.principal;

import com.distribuida.beans.Autor;      // Importamos la dependencia 1
import com.distribuida.beans.Categoria;  // Importamos la dependencia 2
import com.distribuida.beans.Libro;      // Importamos la clase a probar
import java.util.Date;                   // Necesario para la fecha de publicación

public class LibroPrincipal {

    public static void main(String[] args) {

        // --- 1. CREACIÓN DE LAS DEPENDENCIAS ---
        // Primero debemos crear los objetos que se van a inyectar (Autor y Categoria).

        // Crear objeto Autor
        Autor autor = new Autor(
                1,
                "Gabriel",
                "García Márquez",
                "Carrera 3, Bogotá",
                "555-123456",
                "gabo@literatura.com"
        );

        // Crear objeto Categoria
        Categoria categoria = new Categoria(
                10,
                "Novela Mágica",
                "Narrativa que mezcla lo real con lo fantástico."
        );

        // --- 2. CREACIÓN DEL OBJETO PRINCIPAL (LIBRO) ---

        Libro libro = new Libro();

        // Asignar atributos propios del Libro usando Setters
        libro.setIdLibro(101);
        libro.setTitulo("Cien años de soledad");
        libro.setEditorial("Editorial Sur");
        libro.setPrecio(15.50f);
        libro.setNumPaginas(496);
        libro.setISBN("978-0307455291");
        libro.setFechaPublicacion(new Date());

        // --- 3. INYECCIÓN DE DEPENDENCIAS ---
        // Aquí conectamos el objeto Libro con el Autor y la Categoria que creamos.

        libro.setAutor(autor);         // Inyectamos el objeto Autor
        libro.setCategoria(categoria); // Inyectamos el objeto Categoria

        // --- 4. IMPRESIÓN Y VERIFICACIÓN ---

        System.out.println("--- Prueba de la Clase Libro y la Inyección de Dependencias ---");
        // Al imprimir el libro, su método toString() llamará al toString() de Autor y Categoria
        System.out.println(libro.toString());

        // Prueba específica de Getters para verificar la conexión
        System.out.println("\nDetalles de la inyección:");
        System.out.println("Autor del libro: " + libro.getAutor().getNombre() + " " + libro.getAutor().getApellido());
        System.out.println("Categoría: " + libro.getCategoria().getCategoria());
    }

}