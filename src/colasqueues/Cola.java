/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colasqueues;

/**
 *
 * @author juana
 */
public class Cola {
    private int tamanio;
    private Nodo frente;
    private Nodo fin;

    public Cola() {
        tamanio = 0;
        frente = null;
        fin = null;
    }

    public boolean estaVacia() {
        if (frente == null && fin == null) {
            return true;
        } else {
            return false;
        }
    }

    public int getTamanio() {
        return tamanio;
    }

    public void encolar(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
            tamanio++;
        } else {
            fin.setSig(nuevo);
            fin = nuevo;
            tamanio++;
        }
    }

    public int desencolar() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola esta vacia");
        }
        int dato = frente.getDato();
        if (frente == fin) {
            frente = null;
            fin = null;
        } else {
            frente = frente.getSig();
        }
        tamanio--;
        return dato;
    }

    public int verFrente() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola esta vacia");
        }
        return frente.getDato();
    }
    public boolean Buscar(int x) {
        if (estaVacia()) {
            return false;
        }
        Nodo aux = frente;
        while (aux != null) {
            if (aux.getDato() == x) {
                return true;
            }
            aux = aux.getSig();
        }
        return false;
    }
    public String toString() {
        String res = "";
        Nodo aux = frente;
        while (aux != null) {
            res = res + "[" + aux.getDato() + "]-";
            aux = aux.getSig();
        }
        res = res + "null";
        return res;
    }
}
