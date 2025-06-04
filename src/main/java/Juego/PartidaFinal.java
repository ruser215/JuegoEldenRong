package Juego;

import Juego.Clases.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.sql.*;
import java.util.ArrayList;

public class PartidaFinal {
    //Variables de colorres y fondos
    private static Color amarillo = new Color(234, 212, 125);
    private static Color FondoTextos = new Color(0, 0, 0, 121);
    private static Color FondoPanel = new Color(0,0,0, 140);
    private static Border borde1 = BorderFactory.createLineBorder(new Color(234, 212, 125),1);

    //Variables ventana
    private static int ancho = 1080;
    private static int alto = 720;

    //Variables para jugar
    private static Usuario jugador = new Usuario();
    private static ArrayList<Personaje> personajes = new ArrayList<>();


    //Variables globales
    private static JFrame General =  new JFrame("Elden ring");
    private static JPanel Principal ;


    //Variables de sql
    private static String URLfinal = "jdbc:sqlite:/home/ruser/Escritorio/Programacion/Tema 8/BaseDatos/Eldenring.db";
    private static boolean limpiar = false;

    //Variables para Json
    private static String ruta = "src/main/resources/Base de datos/Personajes.json";

    public static void main(String[] args) {
        InicioPrograma();
        General.repaint();
    }
    //Metodos para las ventanas
    private static void CrearVentana(String RutaImagen){
        Principal = new FondoPanel(RutaImagen);
        General.setContentPane(Principal);
        General.setSize(ancho,alto);
        General.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        General.setVisible(true);
        General.setLocationRelativeTo(null);
        General.setResizable(false);
        General.setLayout(null);
    }
    private static void LimpiarVentana(boolean limpiar){
        if(limpiar){
            General.getContentPane().removeAll();
            Principal.removeAll();
        }
    }
    private static ImageIcon Reescalado(int largo, int alto, String Imagen){
        ImageIcon flecha = new ImageIcon(Imagen);
        Image reescaladoflecha = flecha.getImage().getScaledInstance(largo,alto,Image.SCALE_SMOOTH);
        ImageIcon flechareescalada = new ImageIcon(reescaladoflecha);
        return flechareescalada;
    }

    //Ventanas
    private static void InicioPrograma(){
        CrearVentana("src/main/resources/Imagenes/o9eghmv4hwt81.jpg");
        JButton iniciar = new JButton("Iniciar Sesión");
        iniciar.setBounds(750,400,150,30);
        iniciar.setBackground(amarillo);
        General.add(iniciar);

        JButton Resgistrar = new JButton("Registrarse");
        Resgistrar.setBackground(amarillo);
        Resgistrar.setBounds(750,450,150,30);
        General.add(Resgistrar);

        iniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Iniciarsesion();
            }
        });

        Resgistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Registrar();
            }
        });

    }

    private static void Registrar(){
        LimpiarVentana(limpiar);
        CrearVentana("src/main/resources/Imagenes/Elden-Ring-Nightreign.jpg");
        //Cuadro donde va el formulario
        JPanel centro = new JPanel();
        centro.setBorder(borde1);
        centro.setBounds(650,150,260,390);
        centro.setBorder(borde1);
        centro.setBackground(FondoPanel);
        centro.setLayout(null);
        General.add(centro);

        JLabel TextoUsuario = new JLabel("Usuario:");
        TextoUsuario.setBounds(30,20,100,20);
        TextoUsuario.setForeground(amarillo);
        centro.add(TextoUsuario);

        JTextField PanelUsuario = new JTextField();
        PanelUsuario.setBounds(30,40,200,20);
        PanelUsuario.setBorder(borde1);
        PanelUsuario.setBackground(FondoTextos);
        PanelUsuario.setForeground(amarillo);
        centro.add(PanelUsuario);

        JLabel Nombretexto = new JLabel("Nombre:");
        Nombretexto.setBounds(30,70,100,20);
        Nombretexto.setForeground(amarillo);
        centro.add(Nombretexto);

        JTextField Nombrepanel = new JTextField();
        Nombrepanel.setBounds(30,90,200,20);
        Nombrepanel.setBackground(FondoTextos);
        Nombrepanel.setBorder(borde1);
        Nombrepanel.setForeground(amarillo);
        centro.add(Nombrepanel);

        JLabel Apellido1Texto = new JLabel("Primer apellido:");
        Apellido1Texto.setBounds(30,120,200,20);
        Apellido1Texto.setForeground(amarillo);
        centro.add(Apellido1Texto);

        JTextField Apellido1Panel = new JTextField();
        Apellido1Panel.setBounds(30,140,200,20);
        Apellido1Panel.setBorder(borde1);
        Apellido1Panel.setBackground(FondoTextos);
        Apellido1Panel.setForeground(amarillo);
        centro.add(Apellido1Panel);

        JLabel Apellido2Texto = new JLabel("Segundo Apellido:");
        Apellido2Texto.setBounds(30,170,200,20);
        Apellido2Texto.setForeground(amarillo);
        centro.add(Apellido2Texto);

        JTextField Apellido2Panel = new JTextField();
        Apellido2Panel.setBounds(30,190,200,20);
        Apellido2Panel.setBorder(borde1);
        Apellido2Panel.setForeground(amarillo);
        Apellido2Panel.setBackground(FondoTextos);
        centro.add(Apellido2Panel);

        JLabel ContrasenaTexto = new JLabel("Contraseña:");
        ContrasenaTexto.setBounds(30,220,200,20);
        ContrasenaTexto.setForeground(amarillo);
        centro.add(ContrasenaTexto);

        JPasswordField ContrasenaPanel = new JPasswordField();
        ContrasenaPanel.setBounds(30,240,200,20);
        ContrasenaPanel.setBorder(borde1);
        ContrasenaPanel.setBackground(FondoTextos);
        ContrasenaPanel.setForeground(amarillo);
        centro.add(ContrasenaPanel);

        JLabel ConfirTexto = new JLabel("Confirma la Contraseña:");
        ConfirTexto.setBounds(30,270,200,20);
        ConfirTexto.setForeground(amarillo);
        centro.add(ConfirTexto);

        JPasswordField ConfirmaPanel = new JPasswordField();
        ConfirmaPanel.setBounds(30,290,200,20);
        ConfirmaPanel.setForeground(amarillo);
        ConfirmaPanel.setBackground(FondoTextos);
        ConfirmaPanel.setBorder(borde1);
        centro.add(ConfirmaPanel);

        JButton atras = new JButton(Reescalado(15,10,"src/main/resources/Imagenes/flecha.png"));
        atras.setBounds(30,340,40,20);
        atras.setBackground(amarillo);
        centro.add(atras);

        JButton Registrar = new JButton("Registrarme");
        Registrar.setBounds(80,340,150,20);
        Registrar.setBackground(amarillo);
        centro.add(Registrar);

        atras.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InicioPrograma();
            }
        });

        Registrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String Usuario = PanelUsuario.getText();
                String Nombre = Nombrepanel.getText();
                String Apellido1 = Apellido1Panel.getText();
                String Apellido2 = Apellido2Panel.getText();
                String Contrasena1 = new String(ContrasenaPanel.getPassword());
                String Contrasena2 = new String(ConfirmaPanel.getPassword());

                if(Contrasena1.equals(Contrasena2)){
                    boolean correcto = true;
                    if(Usuario.trim().equals("")){
                        PanelUsuario.setText("(Obligatorio)");
                        correcto = false;
                    }
                    if(Nombre.trim().equals("")){
                        Nombrepanel.setText("(Obligatorio)");
                        correcto = false;
                    }
                    if(Apellido1.trim().equals("")){
                        Apellido1Panel.setText("(Obligatorio)");
                        correcto = false;
                    }
                    try(Connection con = DriverManager.getConnection(URLfinal)){
                        String sql = "SELECT * " +
                                " FROM usuarios " +
                                " WHERE Usuario = ? ;";
                        PreparedStatement pre = con.prepareStatement(sql);
                        pre.setString(1,Usuario);
                        ResultSet rs = pre.executeQuery();
                        if(rs.next()){
                            correcto = false;
                            PanelUsuario.setText(" Usuario ya registrado");
                        }
                    }catch (SQLException b){
                        b.printStackTrace();
                    }
                    if(correcto){
                        try(Connection con = DriverManager.getConnection(URLfinal)){
                            String sql = "INSERT INTO usuarios (Usuario,Nombre,Apellido1,Apellido2,Clave) " +
                                    " VALUES (?,?,?,?,?) ;";
                            PreparedStatement pre = con.prepareStatement(sql);
                            pre.setString(1,Usuario);
                            pre.setString(2,Nombre);
                            pre.setString(3,Apellido1);
                            pre.setString(4,Apellido2);
                            pre.setString(5,Contrasena1);
                            pre.executeUpdate();
                            LimpiarVentana(limpiar);
                            InicioPrograma();
                        }catch (SQLException g){
                            g.printStackTrace();
                        }
                    }
                }else{
                    PanelUsuario.setText("Error en Contraseñas");
                    Nombrepanel.setText("");
                    Apellido1Panel.setText("");
                    Apellido2Panel.setText("");
                }

            }
        });
    }

    private static void Iniciarsesion(){
        LimpiarVentana(limpiar);
        CrearVentana("src/main/resources/Imagenes/Games-Elden-Ring-2.jpg");

        JPanel centro = new JPanel();
        centro.setBounds(450,200,200,190);
        centro.setBackground(FondoPanel);
        centro.setLayout(null);

        Principal.add(centro);

        //parte para agrear cosas
        JLabel UsuarioTexto = new JLabel("Usuario");
        UsuarioTexto.setBounds(20,30, 50, 10);
        UsuarioTexto.setForeground(amarillo);
        centro.add(UsuarioTexto);

        JTextField IngresarUsuario = new JTextField();
        IngresarUsuario.setBounds(20,50,160,20);
        IngresarUsuario.setBackground(FondoTextos);
        IngresarUsuario.setOpaque(false);
        IngresarUsuario.setLayout(null);
        IngresarUsuario.setMargin(new Insets(0,10,0,0));
        //Cambiar borde
        IngresarUsuario.setBorder(borde1);
        IngresarUsuario.setForeground(amarillo);
        IngresarUsuario.setMargin(new Insets(0,60,0,0));
        centro.add(IngresarUsuario);

        JLabel ClaveTexto = new JLabel("Contraseña");
        ClaveTexto.setBounds(20,80,70,10);
        ClaveTexto.setForeground(amarillo);
        centro.add(ClaveTexto);


        JPasswordField Ingresarclave = new JPasswordField();
        Ingresarclave.setBounds(20,100,160,20);
        Ingresarclave.setBackground(FondoTextos);
        Ingresarclave.setOpaque(false);
        Ingresarclave.setBorder(borde1);
        Ingresarclave.setForeground(amarillo);
        Ingresarclave.setMargin(new Insets(0,60,0,0));
        centro.add(Ingresarclave);

        JButton enviar = new JButton("Entrar");
        enviar.setBounds(80,140,100,20);
        enviar.setBackground(amarillo);
        centro.add(enviar);

        JButton atras = new JButton(Reescalado(15,10,"src/main/resources/Imagenes/flecha.png"));
        atras.setBounds(20,140,30,20);
        atras.setBackground(amarillo);
        centro.add(atras);

        atras.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InicioPrograma();
            }
        });

        enviar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String Usuario = IngresarUsuario.getText();
                String Contrasena = new String(Ingresarclave.getPassword());

                //Carga los datos para la siguiente ventana
                //Si el usuario anterior coincide con el usuario a registrar
                //carga desde el json para agilizar la descarga
                if(!ComprobarUsuarioAnterior(Usuario)) {
                    try (Connection con = DriverManager.getConnection(URLfinal)) {
                        if (BuscarUsuario(Usuario)) {
                            String sql1 = "SELECT * " +
                                    " FROM usuarios " +
                                    " WHERE usuario = ? ;";
                            PreparedStatement pre = con.prepareStatement(sql1);
                            pre.setString(1, Usuario);
                            ResultSet rs = pre.executeQuery();
                            if (rs.next()) {
                                if (Contrasena.equals(rs.getString("Clave"))) {
                                    jugador = new Usuario(rs.getInt("IDusuario"), rs.getString("Usuario"));
                                    LeerPersonajesJugadorSQL();
                                    GuardarPersonajesJSON(personajes);
                                    CargarCrearEliminarPersonaje();
                                } else {
                                    Usuario = " Contraseña no valida";
                                    IngresarUsuario.setText(Usuario);
                                }
                            }
                        } else {
                            Usuario = " El Usuario no existe";
                            IngresarUsuario.setText(Usuario);
                        }
                    } catch (SQLException error) {
                        error.printStackTrace();
                    }
                }else{
                    LeerPersonajesJSON();
                    CargarCrearEliminarPersonaje();
                }
            }
        });
    }

    private static void CargarCrearEliminarPersonaje(){
        int Npersonajes = 1; //personajes.size();
        LimpiarVentana(limpiar);

        CrearVentana("src/main/resources/Imagenes/6835978237dae.jpeg");

        //Usuario
        JLabel Usuario = new JLabel(jugador.getUsuario());
        Usuario.setBounds(30,30,200,30);
        Usuario.setFont(new Font("Verdana", Font.BOLD, 30));
        Usuario.setForeground(amarillo);
        General.add(Usuario);

        //Panel de personajes
        JPanel panel = new JPanel();
        panel.setBounds(600,100,400,450);
        panel.setBorder(borde1);
        panel.setBackground(FondoPanel);
        panel.setLayout(null);
        General.add(panel);

        JButton salir = new JButton(Reescalado(50,20,"src/main/resources/Imagenes/flecha.png"));
        salir.setBounds(20,390,70,30);
        salir.setBackground(amarillo);
        panel.add(salir);

        salir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InicioPrograma();
            }
        });

        if (Npersonajes==0){
            JButton crear0 = new JButton(Reescalado(40,40,"src/main/resources/Imagenes/mas.png"));
            crear0.setBounds(20,20,360,100);
            crear0.setBackground(FondoTextos);
            crear0.setBorder(borde1);
            panel.add(crear0);

        }else if (Npersonajes==3){
            //personaje 1
            JPanel pj1 = new JPanel();
            pj1.setBounds(20,20,360,100);
            pj1.setBorder(borde1);
            pj1.setBackground(FondoTextos);
            panel.add(pj1);


            //Personaje 2
            JPanel pj2 = new JPanel();
            pj2.setBounds(20,140,360,100);
            pj2.setBackground(FondoTextos);
            pj2.setBorder(borde1);
            panel.add(pj2);

            //Personaje 3
            JPanel pj3 = new JPanel();
            pj3.setBounds(20,260,360,100);
            pj3.setBorder(borde1);
            pj3.setBackground(FondoTextos);
            panel.add(pj3);


        }else if (Npersonajes==2){
            //personaje 1
            JPanel pj1 = new JPanel();
            pj1.setBounds(20,20,360,100);
            pj1.setBorder(borde1);
            pj1.setBackground(FondoTextos);
            panel.add(pj1);


            //Personaje 2
            JPanel pj2 = new JPanel();
            pj2.setBounds(20,140,360,100);
            pj2.setBackground(FondoTextos);
            pj2.setBorder(borde1);
            panel.add(pj2);

            //Nuevo pj
            JButton crear0 = new JButton(Reescalado(40,40,"src/main/resources/Imagenes/mas.png"));
            crear0.setBounds(20,260,360,100);
            crear0.setBackground(FondoTextos);
            crear0.setBorder(borde1);
            panel.add(crear0);
        }else{
            //personaje 1
            JPanel pj1 = new JPanel();
            pj1.setBounds(20,20,360,100);
            pj1.setBorder(borde1);
            pj1.setBackground(FondoTextos);
            panel.add(pj1);

            //Nuevo pj
            JButton crear0 = new JButton(Reescalado(40,40,"src/main/resources/Imagenes/mas.png"));
            crear0.setBounds(20,140,360,100);
            crear0.setBackground(FondoTextos);
            crear0.setBorder(borde1);
            panel.add(crear0);
        }
    }

    // // // // // // // // //
    // Metodos Adicionales //
    // // // // // // // //

    //Numero de personajes
    private static int Npersonajes(){
        int Npj = 0;
        try(Connection con = DriverManager.getConnection(URLfinal)){
            String sql = "SELECT COUNT(*) FROM personajes where IDusuario=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1,jugador.getID());
            ResultSet re = pre.executeQuery();
            if(re.next()){
                Npj = re.getInt("COUNT(*)");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return Npj;
    }

    //extrae del servidor los personajes ////////////////////////////////////////////////
    private static void LeerPersonajesJugadorSQL(){
        ArrayList<Personaje> respuesta = new ArrayList<Personaje>();
            try(Connection con = DriverManager.getConnection(URLfinal)){
                String sql = "SELECT * " +
                        "FROM personajes " +
                        "WHERE IDusuario=? ;";
                PreparedStatement pre = con.prepareStatement(sql);
                pre.setInt(1,jugador.getID());
                ResultSet rs = pre.executeQuery();
                int ayuda = 0;
                while (rs.next()){
                    respuesta.add(new Personaje(
                            rs.getString("Nombre"),
                            rs.getString("Clase"),
                            rs.getInt("Vida"),
                            rs.getInt("Fuerza"),
                            rs.getInt("Resistencia"),
                            rs.getInt("Critico"),
                            BuscarEscudo(rs.getInt("EscudoEquipado")),
                            BuscarArma(rs.getInt("EspadaEquipada")),
                            rs.getInt("IdPersonaje")
                    ));
                    respuesta.get(ayuda).CargarExperiencia(
                            rs.getInt("Experiencia"),
                            rs.getInt("PuntosMejora"),
                            rs.getInt("PuntosParaNivel")
                    );
                    ayuda++;
                }
            }catch (SQLException e){
                e.printStackTrace();
            }
        personajes = respuesta;
    }

    //Metodos para JSON /////////////////////////////////////////////////////////////////
    //Escribir objeto
    private static void GuardarPersonajesJSON(ArrayList<Personaje> pjs){
        //Ayudas
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        //Conectar con el archivo
        try(FileWriter fw = new FileWriter(ruta)){
            String json = gson.toJson(pjs);
            fw.write(json);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    //Leer Json
    private static void LeerPersonajesJSON(){
        //Leer archivo
        try (FileReader fr = new FileReader(ruta)) {
            Gson gson = new Gson();
            Type LISTA = new TypeToken<ArrayList<Personaje>>() {
            }.getType();
            ArrayList<Personaje> json = gson.fromJson(fr, LISTA);
            personajes = json;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //comprobar que el ultimo usuario es el mismo
    private static boolean ComprobarUsuarioAnterior(String Nombre){
        boolean respuesta = false;
        if(jugador.getUsuario()!=null) {
            if (jugador.getUsuario().equals(Nombre)) {
                respuesta = true;
            }
        }
        return respuesta;
    }
    //Fin metodos JSon //////////////////////////////////////////////////////////////////


   //Metodo para buscar un arma y escudo // ///////////////////
    private static Arma BuscarArma(int IDarma) {
       Arma arma = null;
       try(Connection con = DriverManager.getConnection(URLfinal);){
           String sql = "SELECT * FROM armas WHERE IDarma=?";
           PreparedStatement pre = con.prepareStatement(sql);
           pre.setInt(1,IDarma);
           ResultSet re = pre.executeQuery();
           if(re.next()) {
               arma = new Arma(
                       re.getInt("IDarma"),
                       re.getString("Nombre"),
                       re.getInt("Fuerza"),
                       re.getInt("Critico"),
                       re.getInt("Experiencia")
               );
           }
       }catch (SQLException e){
           e.printStackTrace();
       }
       return arma;
   }         //
    private static Escudo BuscarEscudo(int IDescudo){
        Escudo escudo = null;
        try(Connection con = DriverManager.getConnection(URLfinal);){
            String sql = "SELECT * FROM escudos WHERE IDescudo=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1,IDescudo);
            ResultSet re = pre.executeQuery();
            if(re.next()) {
                escudo = new Escudo(
                        re.getInt("IDescudo"),
                        re.getString("Nombre"),
                        re.getInt("Defensa"),
                        re.getInt("Experiencia")
                );
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return escudo;
    }    //
   //Finde metodos de buscar armas  y escudo especificas // ///

    //Metodo para buscar usuario
    private static boolean BuscarUsuario(String Usuario){
        boolean encontrado = false;
        try(Connection con = DriverManager.getConnection(URLfinal)){
            PreparedStatement pre = con.prepareStatement("SELECT * FROM usuarios WHERE Usuario=?");
            pre.setString(1,Usuario);
            ResultSet re = pre.executeQuery();
            if(re.next()){
                encontrado = true;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return encontrado;
    }








}
