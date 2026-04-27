package MODULO1;



public class Usuario {

    private String Nombre;
    private String Apellido1;
    private String Apellido2;
    private String Nickname; //es como el alias del usuario
    private String Contrasena;
    private String estado; //debe ser inactivo o activo
    private int id;

    public Usuario(String Nombre, String Apellido1, String Apellido2, String Nickname,String Contrasena, String estado, int id){
        this.Nombre= Nombre;
        this.Apellido1= Apellido1;
        this.Apellido2= Apellido2;
        this.Nickname= Nickname;
        this.Contrasena= Contrasena;
        this.estado= estado;
        this.id=id;
    }
    public Usuario() {
        this.Nombre = "";
        this.Apellido1 = "";
        this.Apellido2 = "";
        this.Nickname = "";
        this.Contrasena = "";
        this.estado = estado;
        this.id=0;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getApellido1() {
        return Apellido1;
    }

    public void setApellido1(String Apellido1) {
        this.Apellido1 = Apellido1;
    }

    public String getApellido2() {
        return Apellido2;
    }

    public void setApellido2(String Apellido2) {
        this.Apellido2 = Apellido2;
    }

    public String getNickname() {
        return Nickname;
    }

    public void setNickname(String Nickname) {
        this.Nickname = Nickname;
    }

    public String getContrasena() {
        return Contrasena;
    }

    public void setContrasena(String Contrasena) {
        this.Contrasena = Contrasena;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    @Override
    public String toString(){
        return "ID: " + id + "\n" + "Nombre: " + Nombre+" " + Apellido1+" " + Apellido2 + "\n" + "Nickname: " + Nickname+ "\n" + "Contrasena: " + Contrasena + "\n" +"Estado: " + estado + "\n";
    }
    

    
    
}
