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
public class Controller_Asiento {
    
    public ListaDobleCircular lista = new ListaDobleCircular();
    
    public void agregar(){
        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el id del asiento"));
        String codigo = JOptionPane.showInputDialog("Ingrese el codigo de area");
        int numasiento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero del asiento"));
        int precio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el costo de venta"));
        String estado = JOptionPane.showInputDialog("Ingrese el estado");
        
        Asiento a = new Asiento(id, codigo, numasiento, precio, estado);
        
        
        lista.insertar(a);
        
        int index = JOptionPane.showConfirmDialog(null, "Desea agregar otro registro?");
        if(index == 0){
            agregar();
        }
    }
    
    public void imprimir(){
        lista.toString();
    }
    
    
    public void eliminar(){
        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el id del evento"));
        lista.eliminar(id);
        
        int index = JOptionPane.showConfirmDialog(null, "Desea eliminar otro registro?");
        if(index == 0){
            eliminar();
        }
    }
    
    public void editar(){
        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el id del evento"));
        lista.editar(id);
        
        int index = JOptionPane.showConfirmDialog(null, "Desea editar otro registro?");
        if(index == 0){
            editar();
        }
    }
}
