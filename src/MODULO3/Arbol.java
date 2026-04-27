/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODULO3;

import static MODULO3.JFrame_Venta.jTable1;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Alejandro.Aguilar
 */
public class Arbol {
    Nodo_Arbol raiz;
    
    public void inserta(Venta v){
        if(raiz == null){
            raiz = new Nodo_Arbol(v);
        }else{
            insertarR(raiz, v);
        }
    }
    
    private void insertarR(Nodo_Arbol n, Venta x){
        if(x.getIdVento()<= n.getVenta().getIdVento()){
            if(n.getHijoIzquirdo()==null){
                n.setHijoIzquirdo(new Nodo_Arbol(x));
            }else{
                insertarR(n.getHijoIzquirdo(), x);
            }
        }else{
            if(n.getHijoDerecho() == null){
                n.setHijoDerecho(new Nodo_Arbol(x));
            }else{
                insertarR(n.getHijoDerecho(), x);
            }
        }
    }
    
    public Nodo_Arbol CargarDatos(){
        return raiz;
    }
    
    public void modificar(int id){
        if(raiz != null){
            modificarR(raiz, id);
        }else{
           JOptionPane.showMessageDialog(null, "Sin datos por mostrar");
        }
    }
    
    public void modificarR(Nodo_Arbol n, int id){
        
        if(n.getVenta().getIdVento() == id){
            JOptionPane.showMessageDialog(null, "Venta encontrada");
            int idEvento = Integer.parseInt(JOptionPane.showInputDialog("Codigo de area", n.getVenta().getIdEvento()));
            int idAsiento = Integer.parseInt(JOptionPane.showInputDialog("Codigo de area", n.getVenta().getIdAsiento()));
            String fecha = JOptionPane.showInputDialog("Ingrese la fecha de la venta", n.getVenta().getFecha());
            String hora = JOptionPane.showInputDialog("Ingrese la hora de la compra", n.getVenta().getHora());
            String nombre_usuario = JOptionPane.showInputDialog("Ingrese el nombre del usuario", n.getVenta().getNombre_usuario());
            int monto = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el monto a pagar", n.getVenta().getMonto()));
            
            n.setVenta(new Venta(id, idEvento, idAsiento, fecha, hora, nombre_usuario, monto, n.getVenta().getEstatus()));
            
            JOptionPane.showMessageDialog(null, "Venta modificada");
            
        }else{
            if(n.getHijoDerecho()!= null){
                modificarR(n.getHijoDerecho(), id);
            }
        }
        
    }
    
    public void desactivar(int id){
        if(raiz != null){
            desactivarR(raiz, id);
        }else{
           JOptionPane.showMessageDialog(null, "Sin datos por mostrar");
        }
    }
    
    public void desactivarR(Nodo_Arbol n, int id){
        
        if(n.getVenta().getIdVento() == id){
            
            if(n.getVenta().getEstatus().equals("Activado")){
                n.getVenta().setEstatus("Desactivado");
                JOptionPane.showMessageDialog(null, "Se desactivo la venta #"+id);
            }else{
                n.getVenta().setEstatus("Activado");
                JOptionPane.showMessageDialog(null, "Se activo la venta #"+id);
            }
            
            
            
        }else{
            if(n.getHijoDerecho()!= null){
                desactivarR(n.getHijoDerecho(), id);
            }
        }
        
    }
}
