package com.distribuida.principal;

import com.distribuida.beans.Autor; // Importamos la clase Autor que creaste

public class AutorPrincipal {

    public static void main (String[] args) {

        // 1. Crear un objeto Autor usando el constructor completo
        Autor autor = new Autor(
                1,
                "Gabriel",
                "García Márquez",
                "Carrera 3, Bogotá",
                "555-123456",
                "gabo@literatura.com"
        );

        // 2. Imprimir el objeto para verificar que los datos se asignaron correctamente
        // Esto llama automáticamente al método toString() de la clase Autor
        System.out.println("--- Prueba de la Clase Autor ---");
        System.out.println(autor.toString());

        // --- Prueba adicional con Getters y Setters ---
        // 3. Modificar un atributo usando un setter
        autor.setTelefono("555-987654");

        // 4. Imprimir un atributo específico usando un getter
        System.out.println("\nTeléfono actualizado: " + autor.getTelefono());

        // 5. Crear un segundo objeto usando el constructor vacío y setters
        Autor autor2 = new Autor();
        autor2.setIdAutor(2);
        autor2.setNombre("Mario");
        autor2.setApellido("Vargas Llosa");

        System.out.println("\nSegundo Autor Creado:");
        System.out.println(autor2.toString());
    }

}