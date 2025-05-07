package Juego.Clases;

public class Usuario {
    private int ID;
    private String Usuario;

    public Usuario(int ID, String Usuario) {
        this.ID = ID;
        this.Usuario = Usuario;
    }

    public int getID() {
        return ID;
    }

    public String getUsuario() {
        return Usuario;
    }
}
