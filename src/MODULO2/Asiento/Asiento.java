/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MODULO2.Asiento;

/**
 *
 * @author aguil
 */
public class Asiento {
    
    private int id;
    private String codigo_area;
    private int num_asiento;
    private int costo_venta;
    private String estado;

    public Asiento(int id, String codigo_area, int num_asiento, int costo_venta, String estado) {
        this.id = id;
        this.codigo_area = codigo_area;
        this.num_asiento = num_asiento;
        this.costo_venta = costo_venta;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo_area() {
        return codigo_area;
    }

    public void setCodigo_area(String codigo_area) {
        this.codigo_area = codigo_area;
    }

    public int getNum_asiento() {
        return num_asiento;
    }

    public void setNum_asiento(int num_asiento) {
        this.num_asiento = num_asiento;
    }

    public int getCosto_venta() {
        return costo_venta;
    }

    public void setCosto_venta(int costo_venta) {
        this.costo_venta = costo_venta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Asiento{" + "id=" + id + ", codigo_area=" + codigo_area + ", num_asiento=" + num_asiento + ", costo_venta=" + costo_venta + ", estado=" + estado + '}';
    }

    
    
}
