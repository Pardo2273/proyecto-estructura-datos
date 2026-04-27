/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MODULO3;

/**
 *
 * @author aguil
 */
public class Nodo_Arbol {
    
    private Venta venta;
    private Nodo_Arbol hijoIzquirdo;
    private Nodo_Arbol hijoDerecho;

    public Nodo_Arbol(Venta venta) {
        this.venta = venta;
    }

    public Venta getVenta() {
        return venta;
    }

    public void setVenta(Venta venta) {
        this.venta = venta;
    }

    public Nodo_Arbol getHijoIzquirdo() {
        return hijoIzquirdo;
    }

    public void setHijoIzquirdo(Nodo_Arbol hijoIzquirdo) {
        this.hijoIzquirdo = hijoIzquirdo;
    }

    public Nodo_Arbol getHijoDerecho() {
        return hijoDerecho;
    }

    public void setHijoDerecho(Nodo_Arbol hijoDerecho) {
        this.hijoDerecho = hijoDerecho;
    }

    @Override
    public String toString() {
        return "Nodo{" + "venta=" + venta + '}';
    }
    
    
    
}
