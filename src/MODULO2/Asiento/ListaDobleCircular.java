/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MODULO2.Asiento;

import javax.swing.JOptionPane;

/**
 *
 * @author aguil
 */
public class ListaDobleCircular {

    private Nodo cabeza;
    private Nodo ultimo;

    public Nodo getCabeza() {
        return cabeza;
    }
    
    public void insertar(Asiento p) {

        if (cabeza == null) {
            cabeza = new Nodo(p);
            ultimo = cabeza;
            ultimo.setSiguiente(cabeza);
            cabeza.setAtras(ultimo);

        } else if (p.getId() < cabeza.getDato().getId()) {

            Nodo aux = new Nodo(p);
            aux.setSiguiente(cabeza);
            cabeza.setAtras(aux);
            cabeza = aux;
            ultimo.setSiguiente(cabeza);
            cabeza.setAtras(ultimo);

        } else if (ultimo.getDato().getId() <= p.getId()) {
            Nodo aux = new Nodo(p);
            ultimo.setSiguiente(aux);
            aux.setAtras(ultimo);
            ultimo = ultimo.getSiguiente();//ultimo = aux;
            ultimo.setSiguiente(cabeza);
            cabeza.setAtras(ultimo);

        } else {
            Nodo aux = cabeza;
            while (aux.getSiguiente().getDato().getId() < p.getId()) {
                aux = aux.getSiguiente();
            }
            Nodo temp = new Nodo(p);
            temp.setSiguiente(aux.getSiguiente());
            temp.setAtras(aux);
            aux.setSiguiente(temp);
            temp.getSiguiente().setAtras(temp);
        }

    }

    public void eliminar(int id) {
        Nodo aux = cabeza;
        boolean a = false;
        if (id == cabeza.getDato().getId()) {
            cabeza = aux.getSiguiente();
            ultimo.setSiguiente(cabeza);
        } else {
            while (aux.getSiguiente() != null && a != true) {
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
    }
    
    public void editar(int id) {
        
        Nodo aux = cabeza;
        boolean a = false;
        
        while (aux.getSiguiente() != null && a != true) {
            if (aux.getDato().getId() == id) {
                a = true;
            } else {
                aux = aux.getSiguiente();
            }
        }
        if (a == true) {
            JOptionPane.showMessageDialog(null, "Registro encontrado");
            String codigo = JOptionPane.showInputDialog("Codigo de area", aux.getDato().getCodigo_area());
            int numasiento = Integer.parseInt(JOptionPane.showInputDialog("Numero de asiento", aux.getDato().getCodigo_area()));
            int precio = Integer.parseInt(JOptionPane.showInputDialog("Precio", aux.getDato().getCodigo_area()));
            String estado = JOptionPane.showInputDialog("Estado", aux.getDato().getEstado());
            
            aux.setDato(new Asiento(id, codigo, numasiento, precio, estado));
            JOptionPane.showMessageDialog(null, "Registro actualizado");
        }
    }

    @Override
    public String toString() {
        
        Nodo aux = cabeza;
        do{
            System.out.println(aux);
            System.out.println(aux.getDato().getId());
            aux = aux.getSiguiente();
        }while(aux != cabeza);
        return "0";
    }

    
}
