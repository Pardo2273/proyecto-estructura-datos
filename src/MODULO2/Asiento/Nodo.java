/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MODULO2.Asiento;

/**
 *
 * @author aguil
 */
public class Nodo {
    private Asiento dato;
    private Nodo siguiente;
    private Nodo atras;
    
    public Nodo(Asiento dato) {
        this.dato = dato;
    }

    public Asiento getDato() {
        return dato;
    }

    public void setDato(Asiento dato) {
        this.dato = dato;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }

    @Override
    public String toString() {
        return "Nodo{" + "dato=" + dato + '}';
    }

    public Nodo getAtras() {
        return atras;
    }

    public void setAtras(Nodo atras) {
        this.atras = atras;
    }
    
}
