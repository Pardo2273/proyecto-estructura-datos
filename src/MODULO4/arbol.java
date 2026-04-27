package MODULO4;

public class arbol {

    Nodo raiz;

    public void inserta(Caja c) {
        if (raiz == null) {
            raiz = new Nodo(c);
        } else {
            insertarR(raiz, c);
        }
    }

    private void insertarR(Nodo n, Caja c) {
        if (c.getId() <= n.getDato().getId()) {
            if (n.getHijoIzquirdo() == null) {
                n.setHijoIzquirdo(new Nodo(c));
            } else {
                insertarR(n.getHijoIzquirdo(), c);
            }
        } else {
            if (n.getHijoDerecho() == null) {
                n.setHijoDerecho(new Nodo(c));
            } else {
                insertarR(n.getHijoDerecho(), c);
            }
        }
    }
    
    public void PreOrden(){
        if(raiz!=null){
            PreOrdenR(raiz);
        }else{
            System.out.println("Arbol vacio...");
        }
    }
    
    private void PreOrdenR(Nodo n){
        if(n != null){
            System.out.println(n);
            PreOrdenR(n.getHijoIzquirdo());
            PreOrdenR(n.getHijoDerecho());
        }
    }
}
