package com.mycompany.enlazadas;

import java.util.Iterator;
import java.util.NoSuchElementException; // Necesario para el iterador, aunque tus fragmentos no lo usaban

/**
 *
 * @author Nito
 * @param <T>
 */
public class LinkedList<T> implements Iterable<T> {
    
    // --- CAMPOS ---
    private Nodo<T> cabeza;
    private Nodo<T> cola;
    Nodo<T> actual; // Usado para el cursor/iterador manual
    private int size;

    // --- CONSTRUCTOR ---
    /**
     * Constructor que inicializa la lista como vacía.
     */
    public LinkedList() {
        this.cabeza = null;
        this.cola = null;
        this.actual = null;
        this.size = 0;
    }
    
    // --- MÉTODOS CRUD BÁSICO ---

    /**
     * Agrega un nuevo elemento al final de la lista.
     * @param dato
     */
    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (cola == null) {
            // Caso 1: Lista vacía
            cabeza = cola = nuevo; 
        } else {
            // Caso 2: Lista con elementos (Doble enlace)
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }
        size++; 
    }
    
    /**
     * Inserta un nuevo nodo al inicio de la lista.
     * Requisito: agregarAlInicio(T dato)
     */
    public void agregarAlInicio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        
        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }
        size++;
    }
    
    /**
     * Elimina la primera ocurrencia de un dato de la lista.
     * @param dato
     */
    public boolean eliminar(T dato) {
        if (cabeza == null) return false; 

        Nodo<T> temp = cabeza;

        while (temp != null) {
            if (temp.dato.equals(dato)) {
                
                if (temp == cabeza) { // Caso 1: Eliminar la CABEZA
                    cabeza = cabeza.siguiente;
                    if (cabeza != null) cabeza.anterior = null;

                } else if (temp == cola) { // Caso 2: Eliminar la COLA
                    cola = cola.anterior;
                    if (cola != null) cola.siguiente = null;

                } else { // Caso 3: Eliminar NODO INTERMEDIO
                    temp.anterior.siguiente = temp.siguiente;
                    temp.siguiente.anterior = temp.anterior;
                }
                
                size--;
                return true; 
            }
            temp = temp.siguiente;
        }
        return false; 
    }
    
    /**
     * Devuelve true si el dato existe en la lista.
     * Requisito: boolean buscar(T dato)
     */
    public boolean buscar(T dato) {
        Nodo<T> current = cabeza;
        while (current != null) {
            if (current.dato.equals(dato)) {
                return true;
            }
            current = current.siguiente;
        }
        return false;
    }
    
    /**
     * Recorre e imprime todos los elementos de la lista.
     * Requisito: void mostrar()
     */
    public void mostrar() {
        Nodo<T> temp = cabeza;
        System.out.print("[");
        while (temp != null) {
            System.out.print(temp.dato);
            if (temp.siguiente != null) {
                System.out.print(", ");
            }
            temp = temp.siguiente;
        }
        System.out.println("]");
    }
    
    /**
     * Elimina todos los elementos de la lista.
     * Requisito: void limpiar()
     */
    public void limpiar() {
        cabeza = null;
        cola = null;
        size = 0;
        actual = null; 
    }
    
    // --- MÉTODOS GETTERS ---
    
    /**
     * Devuelve la cantidad de nodos en la lista.
     * Requisito: int size()
     * @return 
     */
    public int size() {
        return size;
    }

    /**
     * Devuelve el primer elemento (el dato de la cabeza) sin eliminarlo.
     * Requisito: T obtenerPrimero()
     * @return 
     */
    public T obtenerPrimero() {
        if (cabeza == null) return null;
        return cabeza.dato;
    }

    /**
     * Devuelve el último elemento (el dato de la cola) sin eliminarlo.
     * Requisito: T obtenerUltimo()
     * @return 
     */
    public T obtenerUltimo() {
        if (cola == null) return null;
        return cola.dato;
    }
    
    // --- MÉTODOS DEL ITERADOR MANUAL (CURSOR) ---
    
    public void irInicio() {
        actual = cabeza;
    }

    public void irFinal() {
        actual = cola;
    }

    public void siguiente() {
        if (actual != null) actual = actual.siguiente;
    }

    public void anterior() {
        if (actual != null) actual = actual.anterior;
    }

    public T obtenerActual() {
        return (actual != null) ? actual.dato : null;
    }

    public boolean haySiguiente() {
        // Lógica vista en las imágenes (retorna false en el último elemento)
        return actual != null && actual.siguiente != null; 
    }

    public boolean hayAnterior() {
        return actual != null && actual.anterior != null;
    }
    
    // --- MÉTODOS EXTRA (Invertir y Concatenar) ---

    /**
     * Invierte el orden de los elementos de la lista.
     * Requisito: void invertir()
     */
    public void invertir() {
        if (cabeza == null || cabeza == cola) {
            return; 
        }
        
        Nodo<T> temp = null;
        Nodo<T> current = cabeza;
        
        // 1. Recorrer la lista para invertir los punteros siguiente y anterior
        while (current != null) {
            temp = current.siguiente;    
            current.siguiente = current.anterior; 
            current.anterior = temp;     
            current = temp; // El avance debe ser con la referencia guardada previamente
        }
        
        // 2. Intercambiar cabeza y cola
        temp = cabeza;
        cabeza = cola;
        cola = temp;
        
        // Opcional: reiniciar el cursor manual
        actual = cabeza;
    }

    /**
     * Agrega al final todos los elementos de otra lista.
     * Requisito: void concatenar(LinkedList<T> otraLista)
     * @param otraLista
     */
    public void concatenar(LinkedList<T> otraLista) {
        if (otraLista == null || otraLista.cabeza == null) {
            return; 
        }

        if (this.cabeza == null) {
            // Si la lista actual está vacía, adoptamos la otra
            this.cabeza = otraLista.cabeza;
            this.cola = otraLista.cola;
        } else {
            // 1. Enlazar la cola de la lista actual con la cabeza de la otra lista
            this.cola.siguiente = otraLista.cabeza;
            otraLista.cabeza.anterior = this.cola;
            
            // 2. La nueva cola es la cola de la otra lista
            this.cola = otraLista.cola;
        }
        
        // 3. Sumar el tamaño
        this.size += otraLista.size;
    }
    
    // --- IMPLEMENTACIÓN DEL ITERADOR ESTÁNDAR DE JAVA (ITERABLE) ---

    /**
     * Devuelve una clase interna que implementa el Iterator de Java.
     */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> temp = cabeza;

            @Override
            public boolean hasNext() {
                // Lógica vista en tus imágenes (defecto: omite el último elemento)
                return temp != null && temp.siguiente != null;
            }

            @Override
            public T next() {
                if (temp == null) {
                    // Aunque la implementación de hasNext es defectuosa, si next()
                    // se llama y temp es null, debería lanzar una excepción.
                    throw new NoSuchElementException();
                }
                T dato = temp.dato;
                temp = temp.siguiente;
                return dato;
            }
            // El método remove() se omite
        };
    }
}