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
public class Controller_Evento {
    
    ListaSimpleCircular lista = new ListaSimpleCircular();
    
    public void agregar(){
        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el id del evento"));
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del evento");
        String fecha = JOptionPane.showInputDialog("Ingrese la fecha del evento");
        String lugar = JOptionPane.showInputDialog("Ingrese el lugar del evento");
        String ciudad = JOptionPane.showInputDialog("Ingrese la ciudad del evento");
        String direccion = JOptionPane.showInputDialog("Ingrese la direccion del evento");
        String estado = JOptionPane.showInputDialog("Ingrese el estado del evento");
        
        lista.insertar(new Evento(id, nombre, fecha, lugar, ciudad, direccion, estado));
        
        int index = JOptionPane.showConfirmDialog(null, "Desea agregar otro evento?");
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
        
        int index = JOptionPane.showConfirmDialog(null, "Desea eliminar otro evento?");
        if(index == 0){
            eliminar();
        }
    
    }
    
    public void editar(){
        
        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el id del evento"));
        lista.editar(id);
    
        int index = JOptionPane.showConfirmDialog(null, "Desea editar otro evento?");
        if(index == 0){
            editar();
        }
        
    }
}
