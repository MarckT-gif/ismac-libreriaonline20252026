package com.distribuida.principal;

import com.distribuida.beans.Autor; // Importamos la clase Autor que creaste

public class AutorPrincipal {

    public static void main (String[] args) {


        Autor autor = new Autor(
                1,
                "Gabriel",
                "García Márquez",
                "Carrera 3, Bogotá",
                "555-123456",
                "gabo@literatura.com"
        );


        // método toString() de la clase Autor
        System.out.println("--- Prueba de la Clase Autor ---");
        System.out.println(autor.toString());

        //  Getters y Setters ---
        // atributo usando un setter
        autor.setTelefono("555-987654");

        // atributo usando un getter
        System.out.println("\nTeléfono actualizado: " + autor.getTelefono());


        Autor autor2 = new Autor();
        autor2.setIdAutor(2);
        autor2.setNombre("Mario");
        autor2.setApellido("Vargas Llosa");

        System.out.println("\nSegundo Autor Creado:");
        System.out.println(autor2.toString());
    }

}