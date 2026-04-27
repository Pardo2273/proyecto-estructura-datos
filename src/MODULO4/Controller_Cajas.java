package MODULO4;

import proyecto_estructura_datos.*;
import MODULO3.*;
import javax.swing.JOptionPane;

public class Controller_Cajas implements Objetos{
    arbol a= new arbol();
    Nodo cabeza;
    Nodo_Arbol nuevo;
    int suma, cantidad;
    
     
     public int sumar(){
         nuevo = cv.CargarDatos();
         suma = 0;
         cantidad =0;
         
        if(nuevo != null){
            preOrdenR(nuevo);   
        }
        return suma;
         
     }
     
     
     public void preOrdenR(Nodo_Arbol n){
         if(n!=null){
           
            suma+=n.getVenta().getMonto();
            cantidad++;
            
            preOrdenR(n.getHijoIzquirdo());
            preOrdenR(n.getHijoDerecho());
        }
     }
     
     public void Insertar(){
         int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el id del registro"));
        String fecha = JOptionPane.showInputDialog("Ingrese la fecha del registro");
        
         a.inserta(new Caja(fecha, sumar(), cantidad, id));
     }
     
     public void Imprimir(){
         a.PreOrden();
     }

}
