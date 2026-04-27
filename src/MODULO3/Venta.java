/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MODULO3;

/**
 *
 * @author aguil
 */
public class Venta {
    private int idVento;
    private int idEvento;
    private int idAsiento;
    private String fecha;
    private String hora;
    private String nombre_usuario;
    private int monto;
    private String estatus;

    public Venta(int idVento, int idEvento, int idAsiento, String fecha, String hora, String nombre_usuario, int monto, String estatus) {
        this.idVento = idVento;
        this.idEvento = idEvento;
        this.idAsiento = idAsiento;
        this.fecha = fecha;
        this.hora = hora;
        this.nombre_usuario = nombre_usuario;
        this.monto = monto;
        this.estatus = estatus;
    }

    public int getMonto() {
        return monto;
    }

    public void setMonto(int monto) {
        this.monto = monto;
    }

    public int getIdVento() {
        return idVento;
    }

    public void setIdVento(int idVento) {
        this.idVento = idVento;
    }

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public int getIdAsiento() {
        return idAsiento;
    }

    public void setIdAsiento(int idAsiento) {
        this.idAsiento = idAsiento;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getNombre_usuario() {
        return nombre_usuario;
    }

    public void setNombre_usuario(String nombre_usuario) {
        this.nombre_usuario = nombre_usuario;
    }

    @Override
    public String toString() {
        return "Venta{" + "idVento=" + idVento + ", idEvento=" + idEvento + ", idAsiento=" + idAsiento + ", fecha=" + fecha + ", hora=" + hora + ", nombre_usuario=" + nombre_usuario + ", monto=" + monto + '}';
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }
}
