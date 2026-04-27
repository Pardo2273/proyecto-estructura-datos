package MODULO1;

public class Nodo {

    private Usuario Dato;
    private Nodo siguiente;

    public Nodo(Usuario Dato) {
        this.Dato = Dato;
    }

    public Usuario getDato() {
        return Dato;
    }

    public void setDato(Usuario Dato) {
        this.Dato = Dato;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
    
    @Override
    public String toString(){
        return ""+ Dato;
    }
//    @Override
//    public String toString(){
//        return "Nodo{" + "Dato: " + Dato + '}';
//    }
//    
}
