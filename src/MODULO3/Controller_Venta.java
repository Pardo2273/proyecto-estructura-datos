/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODULO3;

import javax.swing.JOptionPane;

/**
 *
 * @author Alejandro.Aguilar
 */
public class Controller_Venta {
    
    public Arbol arbol = new Arbol();
    
    public void insertar(){
        int idVenta = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID de la venta"));
        int idEvento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID del evento"));
        int idAsiento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID del asiento"));
        String fecha = JOptionPane.showInputDialog("Ingrese la fecha de la venta");
        String hora = JOptionPane.showInputDialog("Ingrese la hora de la compra");
        String nombre_usuario = JOptionPane.showInputDialog("Ingrese el nombre del usuario");
        int monto = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el monto a pagar"));
        
         
        arbol.inserta(new Venta(idVenta, idEvento, idAsiento, fecha, hora, nombre_usuario, monto, "Activado"));
        
        int index = JOptionPane.showConfirmDialog(null, "Desea agregar otro registro?");
        if(index == 0){
            insertar();
        }
    }
    
    public Nodo_Arbol CargarDatos(){
        Nodo_Arbol datos = arbol.CargarDatos();
        return datos;
    }
    
    public void Modificar(){
        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID de la venta"));
        
        arbol.modificar(id);
    }
    
    public void Desactivar(){
        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID de la venta"));
        arbol.desactivar(id);
    }
    
    
}
