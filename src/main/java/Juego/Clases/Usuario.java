package Juego.Clases;

public class Usuario {
    private int ID;
    private String Usuario;
    private String contrasena;

    public Usuario(int ID, String Usuario,String contrasena) {
        this.ID = ID;
        this.Usuario = Usuario;
        this.contrasena = contrasena;
    }

    public Usuario() {
    }

    public int getID() {
        return ID;
    }

    public String getUsuario() {
        return Usuario;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public void setUsuario(String usuario) {
        Usuario = usuario;
    }

    public String getContrasena(){
        return contrasena;
    }

}
