package MODULO4;

public class Nodo {
   private Caja dato;
    private Nodo hijoIzquirdo;
    private Nodo hijoDerecho;

    public Nodo(Caja dato) {
        this.dato = dato;
    }

    public Nodo(Caja dato, Nodo hijoIzquirdo, Nodo hijoDerecho) {
        this.dato = dato;
        this.hijoIzquirdo = hijoIzquirdo;
        this.hijoDerecho = hijoDerecho;
    }

    public Caja getDato() {
        return dato;
    }

    public void setDato(Caja dato) {
        this.dato = dato;
    }

    public Nodo getHijoIzquirdo() {
        return hijoIzquirdo;
    }

    public void setHijoIzquirdo(Nodo hijoIzquirdo) {
        this.hijoIzquirdo = hijoIzquirdo;
    }

    public Nodo getHijoDerecho() {
        return hijoDerecho;
    }

    public void setHijoDerecho(Nodo hijoDerecho) {
        this.hijoDerecho = hijoDerecho;
    }

    @Override
    public String toString() {
        return "Nodo{" + "dato=" + dato + '}';
    }

   
}
