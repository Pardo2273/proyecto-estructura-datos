/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MODULO2.Evento;

import javax.swing.JOptionPane;

/**
 *
 * @author aguil
 */
public class ListaSimpleCircular {
    private Nodo cabeza;
    private Nodo ultimo;

    public void insertar(Evento p) {

        if (cabeza == null) {
            cabeza = new Nodo(p);
            ultimo = cabeza;
            //  ultimo.setSiguiente(cabeza);
        } else if (p.getId() < cabeza.getDato().getId()) {

            Nodo aux = new Nodo(p);
            aux.setSiguiente(cabeza);
            cabeza = aux;
            //  ultimo.setSiguiente(cabeza);
        } else if (ultimo.getDato().getId() <= p.getId()) {

            ultimo.setSiguiente(new Nodo(p));
            ultimo = ultimo.getSiguiente();
            //  ultimo.setSiguiente(cabeza);

        } else {
            Nodo aux = cabeza;
            while (aux.getSiguiente().getDato().getId() < p.getId()) {
                aux = aux.getSiguiente();
            }
            Nodo temp = new Nodo(p);
            temp.setSiguiente(aux.getSiguiente());
            aux.setSiguiente(temp);
            //  ultimo.setSiguiente(cabeza);
        }

        ultimo.setSiguiente(cabeza);

    }

    public void eliminar(int id) {
        Nodo aux = cabeza;
        boolean a = false;
        if (id == cabeza.getDato().getId()) {
            cabeza = aux.getSiguiente();

        } else {
            while (a != true && aux.getSiguiente() != cabeza) {
                if (aux.getSiguiente().getDato().getId() == id) {
                    a = true;
                } else {
                    aux = aux.getSiguiente();
                }
            }
            if (a == true) {
                aux.setSiguiente(aux.getSiguiente().getSiguiente());
            }

        }
        ultimo.setSiguiente(cabeza);
    }
    
    public void editar(int id) {
        
        insertar(new Evento(1,"1","1","1","1","1","1"));
        insertar(new Evento(2,"2","2","2","2","2","2"));
        insertar(new Evento(2,"3","3","3","3","3","3"));
        
        Nodo aux = cabeza;
        boolean a = false;
        if (id == cabeza.getDato().getId()) {
            a = true;
            System.out.println("Entro");

        } else {
            
            while (a != true && aux.getSiguiente() != cabeza) {
                System.out.println(aux.getSiguiente().getDato().getId());
                System.out.println("ID: " + id);
                if (aux.getSiguiente().getDato().getId() == id) {
                    a = true;
                } else {
                    aux = aux.getSiguiente();
                }
            }
            

        }
        
        if (a == true) {
            JOptionPane.showMessageDialog(null, "Evento encontrado");
            String nombre = JOptionPane.showInputDialog("Codigo de area", aux.getSiguiente().getDato().getNombre());
            String fecha = JOptionPane.showInputDialog("Codigo de area", aux.getSiguiente().getDato().getFecha());
            String lugar = JOptionPane.showInputDialog("Codigo de area", aux.getSiguiente().getDato().getCiudad());
            String ciudad = JOptionPane.showInputDialog("Codigo de area", aux.getSiguiente().getDato().getDireccion());
            String direccion = JOptionPane.showInputDialog("Codigo de area", aux.getSiguiente().getDato().getDireccion());
            String estado = JOptionPane.showInputDialog("Codigo de area", aux.getSiguiente().getDato().getEstado());
            
            aux.setDato(new Evento(id, nombre, fecha, lugar, ciudad, direccion, estado));
            JOptionPane.showMessageDialog(null, "Registro actualizado");
        }
    }

    @Override
    public String toString() {

        Nodo aux = cabeza;
        String s = "Lista: \n";
        if (aux != null) {
            s += aux + "\n";
            aux = aux.getSiguiente();

            while (aux != cabeza) {
                s += aux + "\n";
                aux = aux.getSiguiente();
            }
        } else {
            s += "vacia";
        }
        System.out.println(s);
        return "0";
    }
}