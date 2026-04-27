/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MODULO2.Evento;

/**
 *
 * @author aguil
 */
public class Nodo {
    private Evento dato;
    private Nodo siguiente;

    public Nodo(Evento dato) {
        this.dato = dato;
    }

    public Evento getDato() {
        return dato;
    }

    public void setDato(Evento dato) {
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
}