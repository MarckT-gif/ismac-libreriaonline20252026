package com.distribuida.principal;

import com.distribuida.beans.Categoria; // Importamos la clase Categoria

public class CategoriaPrincipal {

    public static void main (String[] args) {


        Categoria categoria1 = new Categoria(
                1,
                "Ficción",
                "Historias de fantasía, ciencia ficción, aventura o drama que no son hechos reales."
        );

       // método toString()
        System.out.println("--- Prueba de la Clase Categoria 1 (Constructor Completo) ---");
        System.out.println(categoria1.toString());

        // --- Prueba adicional: Constructor vacío y Setters ---


        Categoria categoria2 = new Categoria();

        // Asignar valores usando los setters
        categoria2.setIdCategoria(2);
        categoria2.setCategoria("No Ficción");
        categoria2.setDescripcion("Libros basados en hechos reales, como historia, biografías y ciencia.");


        System.out.println("\n--- Prueba de la Clase Categoria 2 (Constructor Vacío y Setters) ---");
        System.out.println(categoria2.toString());

        //  Usar un getter para obtener un atributo específico
        System.out.println("\nNombre de la categoría 2 usando Getter: " + categoria2.getCategoria());
    }

}