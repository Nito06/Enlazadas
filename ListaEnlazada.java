package com.mycompany.enlazadas;

/**
 *
 * @author Nito
 */
public class ListaEnlazada {
 
     public static void main(String[] args) {
        
        System.out.println("Hello World!");

        // Crea una nueva lista de Strings
        LinkedList<String> lista = new LinkedList<String>();

        // Pruebas de agregar
        lista.agregar("Hola");
        lista.agregar("Saludos");
        lista.agregar("Adios");
        lista.agregar("ISW");

        System.out.println("----------");
        
        // Pruebas de buscar (asumiendo que el método existe)
        System.out.println("Buscando Hola: " + lista.buscar("Hola")); 
        System.out.println("Buscando ISW: " + lista.buscar("ISW")); 
         System.out.println("Buscando Adios: " + lista.buscar("Adios")); 

        // Pruebas de eliminar
        System.out.println("Eliminando Saludos");
        lista.eliminar("Saludos");

        // Uso del iterador manual (cursor)
        System.out.println("\nRecorriendo la lista manualmente:");
        lista.irInicio();
        
        // CUIDADO: La condición haySiguiente() es defectuosa
        while(lista.actual != null) { 
            // Usamos lista.actual != null para asegurarnos de imprimir el último nodo
            System.out.println("Elemento: " + lista.obtenerActual()); 
            lista.siguiente();
        }
    }
}
    

