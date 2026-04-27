package MODULO4;

public class Caja {

    private int ingreso;
    private String fecha;
    private int monto;
    private int id;

    

    public Caja(String fecha, int monto, int ingreso, int id) {
        this.ingreso = ingreso;
        this.fecha = fecha;
        this.monto = monto;
        this.id=id;

    }

    public int getIngreso() {
        return ingreso;
    }

    public void setIngreso(int ingreso) {
        this.ingreso = ingreso;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getMonto() {
        return monto;
    }

    public void setMonto(int monto) {
        this.monto = monto;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Caja{" + "ingreso=" + ingreso + ", fecha=" + fecha + ", monto=" + monto + ", id=" + id + '}';
    }
    

}
