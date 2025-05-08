package Juego.Clases;

public class Usuario {
    private int ID;
    private String Usuario;

    public Usuario(int ID, String Usuario) {
        this.ID = ID;
        this.Usuario = Usuario;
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
}
