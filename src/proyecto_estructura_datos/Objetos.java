/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package proyecto_estructura_datos;

import MODULO2.Asiento.Controller_Asiento;
import MODULO2.Evento.Controller_Evento;
import MODULO3.Controller_Venta;
import MODULO4.Controller_Cajas;

/**
 *
 * @author aguil
 */
public interface Objetos {

    static Controller_Asiento ca = new Controller_Asiento();

    static Controller_Evento ce = new Controller_Evento();

    static Controller_Venta cv = new Controller_Venta();
    static Controller_Cajas cc = new Controller_Cajas();
}
