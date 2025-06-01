package Juego.Clases;

import Juego.Partida;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class InicioSesion {

    private JPanel Ventana;


    //Variables a devolver
    private String Usuario;
    private String Contrasena;

    private Usuario Ayuda;

    //Variables de ayuda
    private String ImagenFondo = "/home/ruser/Escritorio/Programacion/Juego/src/main/java/Juego/Imagenes/Eldenringsinnombre.png";

    public InicioSesion() {
        //Crear el jframe
        JFrame Inicio = new JFrame("Inicio de Sesion");
        //Inicio va a contener a ventana
        Ventana = new FondoPanel("src/main/resources/Imagenes/Games-Elden-Ring-2.jpg");
        Inicio.setContentPane(Ventana);
        //Se cerrará cuando se pulse la x
        Inicio.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //Inicio tendrá el siguiente tamaño
        Inicio.setSize(600, 500);
        //Para que no se ambieel tamaño de la ventana
        Inicio.setResizable(false);
        //Cancela el layout
        Inicio.setLayout(null);
        //Dejar visiblela ventana
        Inicio.setVisible(true);
        //Ventana en el centro
        Inicio.setLocationRelativeTo(null);

        JPanel centro = new JPanel();
        centro.setBounds(200,150,200,190);
        centro.setBackground(new Color(0,0,0, 189));
        centro.setLayout(null);

        Ventana.add(centro);

        //parte para agrear cosas
        JLabel UsuarioTexto = new JLabel("Usuario");
        UsuarioTexto.setBounds(20,30, 50, 10);
        UsuarioTexto.setForeground(new Color(234, 212, 125));
        centro.add(UsuarioTexto);

        JTextField IngresarUsuario = new JTextField();
        IngresarUsuario.setBounds(20,50,160,20);
        IngresarUsuario.setBackground(new Color(0, 0, 0, 0));
        IngresarUsuario.setOpaque(false);
        IngresarUsuario.setLayout(null);
        IngresarUsuario.setMargin(new Insets(0,10,0,0));
        //Cambiar borde
        Border borde1 = BorderFactory.createLineBorder(new Color(234, 212, 125),1);
        IngresarUsuario.setBorder(borde1);
        IngresarUsuario.setForeground(new Color(234, 212, 125));
        IngresarUsuario.setMargin(new Insets(0,60,0,0));
        centro.add(IngresarUsuario);

        JLabel ClaveTexto = new JLabel("Contraseña");
        ClaveTexto.setBounds(20,80,70,10);
        ClaveTexto.setForeground(new Color(234, 212, 125));
        centro.add(ClaveTexto);


        JPasswordField Ingresarclave = new JPasswordField();
        Ingresarclave.setBounds(20,100,160,20);
        Ingresarclave.setBackground(new Color(0, 0, 0, 234));
        Ingresarclave.setOpaque(false);
        Ingresarclave.setBorder(borde1);
        Ingresarclave.setForeground(new Color(234, 212, 125, 255));
        Ingresarclave.setMargin(new Insets(0,60,0,0));
        centro.add(Ingresarclave);

        JButton enviar = new JButton("Entrar");
        enviar.setBounds(80,140,100,20);
        enviar.setBackground(new Color(234, 212, 125, 255));
        centro.add(enviar);



        enviar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Usuario = IngresarUsuario.getText();
                Contrasena = new String(Ingresarclave.getPassword());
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
                            if(Contrasena.equals(rs.getString("Clave"))){
                                Ayuda = new Usuario(rs.getInt("IDusuario"),rs.getString("Usuario"));
                                partida.setUsuario(Ayuda);
                                Inicio.dispose();
                                partida.MenuPersonajeS(true);
                            }else{
                                Usuario = " Contraseña no valida";
                                IngresarUsuario.setText(Usuario);
                            }
                        }
                    }else{
                        Usuario = " El Usuario no existe";
                        IngresarUsuario.setText(Usuario);
                    }
                }catch (SQLException error){
                    error.printStackTrace();
                }

            }
        });
    }

    public Usuario getUsuario(){
        return Ayuda;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InicioSesion::new);
    }
}
