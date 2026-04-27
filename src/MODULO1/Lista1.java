package MODULO1;

import javax.swing.JOptionPane;

public class Lista1 {
    //lista enlazada simple

    private Nodo cabeza;

    public void insertar(Usuario u) {

        if (cabeza == null) {
            
            cabeza = new Nodo(u);
        } else if (u.getId() < cabeza.getDato().getId()) {

            Nodo aux = new Nodo(u);

            aux.setSiguiente(cabeza);
            cabeza = aux;
        } else if (cabeza.getSiguiente() == null) {
            cabeza.setSiguiente(new Nodo(u));
        } else {
            Nodo aux = cabeza;
            while (aux.getSiguiente() != null && aux.getDato().getId() < u.getId()) {
                aux = aux.getSiguiente();
            }
            Nodo temp = new Nodo(u);
            temp.setSiguiente(aux.getSiguiente());
            aux.setSiguiente(temp);
        }

    }
    
    public void InactivarUsuario(int id){
        Nodo aux= cabeza;
        if(cabeza.getDato().getId() == id){
            cabeza.getDato().setEstado("Inactivo");
        }else{
            if(cabeza!=null){
                while(aux != null && aux.getDato().getId() < id){
                    aux = aux.getSiguiente();
                }
                if(aux != null && aux.getDato().getId() == id){
                    aux.getDato().setEstado("Inactivo");
                }
            }
        }
    }
   
    @Override
    public String toString() {

        Nodo aux = cabeza;
        String s = "Usuarios: \n\n";
        while (aux != null) {
            s += aux + "\n";
            aux = aux.getSiguiente();
        }
        return s;
    }
}
