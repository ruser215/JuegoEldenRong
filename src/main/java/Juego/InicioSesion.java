package Juego;

import Juego.Clases.Usuario;

import javax.security.auth.callback.Callback;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class InicioSesion {

    private JPanel Ventana;
    private JPasswordField IngresarClave;
    private JButton iniciarButton;
    private JPanel intento;
    private JTextField IngresarUsuario;
    private JTextField textoUsuario;


    //Variables a devolver
    private String Usuario;
    private String Contrasena;

    private Usuario Ayuda;

    //Variables de ayuda
    private String ImagenFondo = "/home/ruser/Escritorio/Programacion/Juego/src/main/java/Juego/Imagenes/Eldenringsinnombre.png";

    public InicioSesion(){
        //Crear el jframe
        JFrame Inicio = new JFrame("Inicio de Sesion");
        //Inicio va a contener a ventana
        Inicio.setContentPane(Ventana);
        //Se cerrará cuando se pulse la x
        Inicio.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //Inicio tendrá el siguiente tamaño
        Inicio.setSize(400,300);
        //Para que no se ambieel tamaño de la ventana
        Inicio.setResizable(false);
        //Dejar visiblela ventana
        Inicio.setVisible(true);
        //Ventana en el centro
        Inicio.setLocationRelativeTo(null);


        iniciarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Usuario = IngresarUsuario.getText();
                Contrasena = new String(IngresarClave.getPassword());
                Partida partida = new Partida();
                try(Connection con = DriverManager.getConnection(partida.getURL(), partida.getUser(), partida.getPassword())){
                    if(partida.BuscarUsuarioP(Usuario)){
                        String sql1 = "SELECT * " +
                                " FROM usuarios " +
                                " WHERE usuario = ? ;";
                        PreparedStatement pre = con.prepareStatement(sql1);
                        pre.setString(1,Usuario);
                        ResultSet rs = pre.executeQuery();
                        if(rs.next()){
                            Ayuda = new Usuario(rs.getInt("IDusuario"),rs.getString("Usuario"));
                        }
                        partida.setUsuario(Ayuda);
                        Inicio.dispose();
                        partida.MenuPersonajeS(true);
                    }else{
                        Usuario = "El Usuario no existe";
                        IngresarUsuario.setText(Usuario);
                    }
                }catch (SQLException error){
                    error.printStackTrace();
                }

            }
        });
    }




    //Metodos para sacar datos

    public Usuario getUsuario(){
        return Ayuda;
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(InicioSesion::new);
    }
}
