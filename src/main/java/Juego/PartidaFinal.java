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
import java.util.Random;

public class PartidaFinal {
    //Variables de colorres y fondos
    private static Color amarillo = new Color(234, 212, 125);
    private static Color FondoTextos = new Color(0, 0, 0, 121);
    private static Color FondoPanel = new Color(0,0,0, 140);
    private static Color Transparente = new Color(0,0,0,0);
    private static Border borde1 = BorderFactory.createLineBorder(new Color(234, 212, 125),1);
    private static Border bordetransparente = BorderFactory.createLineBorder(Transparente,1);

    private static Font verdana = new Font("Verdana", Font.BOLD, 30);

    //Variables ventana
    private static int ancho = 1080;
    private static int alto = 720;

    //Variables para jugar
    private static Usuario jugador = new Usuario();
    private static Usuario jugadoranterior = new Usuario(-1,"Usuarioprueba","Contrasenaprueba");
    private static Personaje personaje; // variable para el personaje seleccionado
    private static PartidaGuardada Partida; // variable para la partida del personaje seleccionado
    private static ArrayList<Personaje> personajes = new ArrayList<>();
    private static ArrayList<PartidaGuardada> partidas = new ArrayList<>();

    //variables de la partida guardada
    //variables de la partida
    private static boolean visto_Texto_Principio = false;        //Texto del inicio
    private static boolean visto_Texto_altar = false;            //texto del altar
    private static boolean visto_Texto_Hoguera = false;          //Texto de la hoguera
    private static boolean visto_puertas = false;                //texto de las puertas
    private static boolean bloqueo = false;                      //bloqueo de el altar y de la hoguera
    private static boolean quimera = false;                      //texto de la puerta de la quimera
    private static int cont = 0;                                 //Contador de las salas pasadas


    //Variables globales
    private static JFrame General =  new JFrame("Elden ring");
    private static JPanel Principal ;


    //Variables de sql
    private static String URLfinal = "jdbc:sqlite:/home/ruser/Escritorio/Programacion/Tema 8/BaseDatos/Eldenring.db";
    private static boolean limpiar = false;

    //Variables para Json
    private static String rutapersonajes = "src/main/resources/Base de datos/Personajes.json";
    private static String rutausuarioanterior = "src/main/resources/Base de datos/UsuarioAnterior.json";
    private static String rutapartidas = "src/main/resources/Base de datos/PartidasGuardadas.json";

    public static void main(String[] args) {
        CargarCrearEliminarPersonaje();
        General.repaint();
    }

    //Metodos para las ventanas
    private static void CrearVentana(String RutaImagen){
        if (!RutaImagen.equals("")) {
            Principal = new FondoPanel(RutaImagen);
            General.setContentPane(Principal);
            General.setSize(ancho, alto);
            General.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            General.setVisible(true);
            General.setLocationRelativeTo(null);
            General.setResizable(false);
            General.setLayout(null);
        }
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
        CrearVentana("src/main/resources/Imagenes/PortadaPrincipal.jpg");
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
        CrearVentana("src/main/resources/Imagenes/FondoRegistro.jpg");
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
        CrearVentana("src/main/resources/Imagenes/FonfoIniciosesion.jpg");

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
                CargarUsuarioAnterior();
                //Carga los datos para la siguiente ventana
                //Si el usuario anterior coincide con el usuario a registrar
                //carga desde el json para agilizar la descarga
                if(!ComprobarUsuarioAnterior(Usuario,Contrasena)) {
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
                                    jugador = new Usuario(rs.getInt("IDusuario"), rs.getString("Usuario"),rs.getString("Clave"));
                                    CargarPersonajesJugadorSQL();
                                    CargarPartidasJugadorSQL();
                                    GuardarUsuarioAnterior(jugador);
                                    GuardarPersonajesJSON();
                                    GuardarPartidasJson();
                                    //Carga la siguiente ventana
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
                    CargarPartidasJson();
                }
            }
        });
    }

    private static void CargarCrearEliminarPersonaje(){
        personajes.add(new Personaje(
                "Firuais",
                "firulais",
                10,
                10,
                10,
                10,
                new Escudo(10,"jose",10,19),
                new Arma(10,"asde",123,123,12)
        ));
        personajes.add(new Personaje(
                        "joset",
                        "joset",
                        10,
                        10,
                        10,
                        10,
                        new Escudo(10,"jose",10,19),
                        new Arma(10,"asde",123,123,12)
                )

        );
        personajes.add(new Personaje(
                "tululu",
                "talel",
                10,
                10,
                10,
                10,
                new Escudo(10,"jose",10,19),
                new Arma(10,"asde",123,123,12)
        ));

        int Npersonajes = 1; //personajes.size();
        LimpiarVentana(limpiar);

        CrearVentana("src/main/resources/Imagenes/PortadaSelecionPersonajes.jpeg");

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

        JButton crear0;


        if (Npersonajes==0){
            crear0 = new JButton(Reescalado(40,40,"src/main/resources/Imagenes/mas.png"));
            crear0.setBounds(20,20,360,100);
            crear0.setBackground(FondoTextos);
            crear0.setBorder(borde1);
            panel.add(crear0);

            crear0.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    CrearPersonaje();
                }
            });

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
            crear0 = new JButton(Reescalado(40,40,"src/main/resources/Imagenes/mas.png"));
            crear0.setBounds(20,260,360,100);
            crear0.setBackground(FondoTextos);
            crear0.setBorder(borde1);
            panel.add(crear0);

            crear0.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    CrearPersonaje();
                }
            });
        }else{
            //personaje 1
            JPanel pj1 = new JPanel();
            pj1.setBounds(20,20,360,100);
            pj1.setBorder(borde1);
            pj1.setBackground(FondoTextos);
            panel.add(pj1);

            //caracteristicas personaje
            JLabel Nombre11 = new JLabel(personajes.get(0).getNombre());
            Nombre11.setBounds(10,5,100,20);
            Nombre11.setForeground(amarillo);
            pj1.add(Nombre11);





            //Nuevo pj
            crear0 = new JButton(Reescalado(40,40,"src/main/resources/Imagenes/mas.png"));
            crear0.setBounds(20,140,360,100);
            crear0.setBackground(FondoTextos);
            crear0.setBorder(borde1);
            panel.add(crear0);

            crear0.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    CrearPersonaje();
                }
            });


        }







    }

    private static void CrearPersonaje(){
        LimpiarVentana(limpiar);
        CrearVentana("src/main/resources/Imagenes/FondoCreacionPersonajes.jpg");
        //variables
        String Clase = "Guerrero";
        String VidaMaxima = "1000";
        String Fuerza = "15";
        String Resistencia = "20";
        String Critico = "15";


        //Panel del centro
        JPanel centro = new JPanel();
        centro.setBounds(100,95,880,485);
        centro.setBorder(borde1);
        centro.setBackground(FondoPanel);
        centro.setLayout(null);
        General.add(centro);

        //Boton para volver atras
        JButton atras = new JButton(Reescalado(15,10,"src/main/resources/Imagenes/flecha.png"));
        atras.setBounds(20,440,40,20);
        atras.setBackground(amarillo);
        centro.add(atras);

        atras.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CargarCrearEliminarPersonaje();
            }
        });

        JLabel NombreLabel = new JLabel("Nombre: ");
        NombreLabel.setForeground(amarillo);
        NombreLabel.setBounds(130,24,150,30);
        NombreLabel.setFont(verdana);
        centro.add(NombreLabel);

        //parte para escribir el nombre
        JTextField NombrePanel = new JTextField();
        NombrePanel.setBounds(280, 25, 400,30);
        NombrePanel.setBorder(borde1);
        NombrePanel.setFont(verdana);
        NombrePanel.setBackground(FondoPanel);
        NombrePanel.setForeground(amarillo);
        NombrePanel.setHorizontalAlignment(JTextField.CENTER);
        centro.add(NombrePanel);

        //panel de la seleccion de la clase
        JPanel Clases = new JPanel();
        Clases.setBounds(200,80,650,380);
        Clases.setBorder(borde1);
        Clases.setBackground(Transparente);
        Clases.setLayout(null);
        centro.add(Clases);

        // Nombre seleccion
        JLabel SeleccionaClase = new JLabel("Selecciona Clase:");
        SeleccionaClase.setBounds(10,5,200,20);
        SeleccionaClase.setForeground(amarillo);
        Clases.add(SeleccionaClase);

        int largoimagen = 190;
        int altoimagen = 280;

        JLabel MarginadoImagen = new JLabel(Reescalado(100,270,"src/main/resources/Imagenes/Marginado.png"));
        MarginadoImagen.setBounds(470,90,100,270);
        Clases.add(MarginadoImagen);

        JLabel GuerreroImagen = new JLabel(Reescalado(150,altoimagen,"src/main/resources/Imagenes/Caballero.png"));
        GuerreroImagen.setBounds(50,80,150,altoimagen);
        Clases.add(GuerreroImagen);

        JLabel BandidoImagen = new JLabel(Reescalado(250,altoimagen,"src/main/resources/Imagenes/Bandido.png"));
        BandidoImagen.setBounds(200,80,250,altoimagen);
        Clases.add(BandidoImagen);


        //Boton para Crear Personaje
        JButton Crearpj = new JButton("Crear");
        Crearpj.setBounds(80,440,100,20);
        Crearpj.setBackground(amarillo);
        centro.add(Crearpj);



        //Clase
        Font fuente1 = new Font("Verdana", Font.BOLD, 15);
        JLabel Clasetexto = new JLabel("Clase: ");
        Clasetexto.setBounds(20, 100, 50, 20);
        Clasetexto.setForeground(amarillo);
        Clasetexto.setFont(fuente1);
        centro.add(Clasetexto);

        JLabel ClaseSeleccion = new JLabel(Clase);
        ClaseSeleccion.setBounds(70,100, 100, 20);
        ClaseSeleccion.setFont(fuente1);
        ClaseSeleccion.setForeground(amarillo);
        centro.add(ClaseSeleccion);

        //Vida maxima
        JLabel VidaMaximaTexto = new JLabel("Vida Max:  ");
        VidaMaximaTexto.setBounds(20, 130, 90, 20);
        VidaMaximaTexto.setForeground(amarillo);
        VidaMaximaTexto.setFont(fuente1);
        centro.add(VidaMaximaTexto);

        JLabel VidaMaximaNumero = new JLabel(VidaMaxima);
        VidaMaximaNumero.setBounds(100,130, 100, 20);
        VidaMaximaNumero.setFont(fuente1);
        VidaMaximaNumero.setForeground(amarillo);
        centro.add(VidaMaximaNumero);

        //Fuerza
        JLabel FuerzaTexto = new JLabel("Fuerza: ");
        FuerzaTexto.setBounds(20, 160, 90, 20);
        FuerzaTexto.setForeground(amarillo);
        FuerzaTexto.setFont(fuente1);
        centro.add(FuerzaTexto);

        JLabel FuerzaNumero = new JLabel(Fuerza);
        FuerzaNumero.setBounds(80,160, 100, 20);
        FuerzaNumero.setFont(fuente1);
        FuerzaNumero.setForeground(amarillo);
        centro.add(FuerzaNumero);

        //Resistencia
        JLabel ResistenciaTexto = new JLabel("Resistencia: ");
        ResistenciaTexto.setBounds(20, 190, 100, 20);
        ResistenciaTexto.setForeground(amarillo);
        ResistenciaTexto.setFont(fuente1);
        centro.add(ResistenciaTexto);

        JLabel ResistenciaNumero = new JLabel(Resistencia);
        ResistenciaNumero.setBounds(115,190, 100, 20);
        ResistenciaNumero.setFont(fuente1);
        ResistenciaNumero.setForeground(amarillo);
        centro.add(ResistenciaNumero);

        //Critico
        JLabel CriticoTexto = new JLabel("Critico: ");
        CriticoTexto.setBounds(20, 220, 90, 20);
        CriticoTexto.setForeground(amarillo);
        CriticoTexto.setFont(fuente1);
        centro.add(CriticoTexto);

        JLabel CriticoNumero = new JLabel(Critico);
        CriticoNumero.setBounds(80,220, 100, 20);
        CriticoNumero.setFont(fuente1);
        CriticoNumero.setForeground(amarillo);
        centro.add(CriticoNumero);

        //Botones Selecion de personajes
        JButton Guerreroboton = new JButton("Guerrero");
        Guerreroboton.setBounds(90,50,100,20);
        Guerreroboton.setBackground(amarillo);
        Clases.add(Guerreroboton);

        Guerreroboton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ClaseSeleccion.setText("Guerrero");
                VidaMaximaNumero.setText("1000");
                FuerzaNumero.setText("15");
                ResistenciaNumero.setText("20");
                CriticoNumero.setText("15");
                General.repaint();
            }
        });


        JButton Bandidoboton = new JButton("Bandido");
        Bandidoboton.setBounds(280,50,100,20);
        Bandidoboton.setBackground(amarillo);
        Clases.add(Bandidoboton);

        Bandidoboton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ClaseSeleccion.setText("Bandido");
                VidaMaximaNumero.setText("750");
                FuerzaNumero.setText("10");
                ResistenciaNumero.setText("10");
                CriticoNumero.setText("25");
                General.repaint();
            }
        });


        JButton Marginadoboton = new JButton("Marginado");
        Marginadoboton.setBounds(470,50,100,20);
        Marginadoboton.setBackground(amarillo);
        Clases.add(Marginadoboton);

        Marginadoboton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ClaseSeleccion.setText("Marginado");
                VidaMaximaNumero.setText("500");
                FuerzaNumero.setText("5");
                ResistenciaNumero.setText("5");
                CriticoNumero.setText("5");
                General.repaint();
            }
        });

        //Acion para el boton de crear pj
        Crearpj.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Personaje ayuda = new Personaje(
                        NombrePanel.getText(),
                        Clase,
                        Integer.parseInt(VidaMaxima),
                        Integer.parseInt(Fuerza),
                        Integer.parseInt(Resistencia),
                        Integer.parseInt(Critico),
                        EscudoAleatorio(1),
                        ArmaAleatoria(1)
                );
                SubirPersonajeSQL(ayuda);
                CargarPersonajesJugadorSQL();
                GuardarPersonajesJSON();
                CargarPartidasJugadorSQL();
                GuardarPartidasJson();
                CargarCrearEliminarPersonaje();
            }
        });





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

    //Cargar partidas del personaje
    private static void SelecionarPartida(){
        for(PartidaGuardada partida : partidas){
            if(partida.IDpersonaje() == personaje.getID()){
                Partida = partida;
            }
        }
        Cargarpartidaenlasvariables();
    }
    private static void Cargarpartidaenlasvariables(){
        if (Partida.vistoTextoPrincipio()==1){
            visto_Texto_Principio = true;
        }else {
            visto_Texto_Principio = false;
        }
        if(Partida.VistoTextoAltar()==1){
            visto_Texto_altar = true;
        }else{
            visto_Texto_altar = false;
        }
        if(Partida.VistoTextoHoguera()==1){
            visto_Texto_Hoguera =  true;
        }else{
            visto_Texto_Hoguera = false;
        }
        if(Partida.VistoPuertas()==1){
            visto_puertas = true;
        }else{
            visto_puertas = false;
        }
        if(Partida.Bloqueo()==1){
            bloqueo = true;
        }else {
            bloqueo = false;
        }
        if(Partida.Quimera()==1){
            quimera = true;
        }else {
            quimera = false;
        }
        cont = Partida.ContadorComabates();
    }













    // Metodos SQL //////////////////////////////////////////////////////////////////////////
    //Carga los personajes desde el servidor
    private static void CargarPersonajesJugadorSQL(){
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
    //Carga las partidas desde el servidor
    private static void CargarPartidasJugadorSQL(){
        try(Connection con = DriverManager.getConnection(URLfinal)){
            String sql = "SELECT * From partidasguardadas pg " +
                    "join personajes pj on pg.IDpersonaje = pj.IdPersonaje " +
                    "where IDusuario = ?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1,jugador.getID());
            ResultSet rs = pre.executeQuery();
            while (rs.next()){
                partidas.add(new PartidaGuardada(
                        rs.getInt("IDpersonaje"),
                        rs.getInt("ContadorCombates"),
                        rs.getInt("Visto_Texto_principio"),
                        rs.getInt("Visto_Texto_Altar"),
                        rs.getInt("Visto_Texto_Hoguera"),
                        rs.getInt("Bloqueo"),
                        rs.getInt("Quimera"),
                        rs.getInt("Visto_Puertas")
                        ));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    //----------------------------------------------------------------
    //Eliminar personaje
    private static void BorrarPersonajeSQL(int Npersonaje){
        try(Connection con = DriverManager.getConnection(URLfinal)){
            PreparedStatement pre = con.prepareStatement("DELETE FROM personajes WHERE IDpersonaje=?");
            pre.setInt(1,personajes.get(Npersonaje).getID());
            pre.executeUpdate();
            CargarPersonajesJugadorSQL();
            CargarPartidasJugadorSQL();
            CargarCrearEliminarPersonaje();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    //Subir personaje
    private static void SubirPersonajeSQL(Personaje p1){
        try(Connection con = DriverManager.getConnection(URLfinal)){
            String sql = "INSERT INTO personajes (IDusuario,Nombre,Clase,Vida,Fuerza,Resistencia,Critico,EspadaEquipada,EscudoEquipado) VALUES (?,?,?,?,?,?,?,?,?)";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1,jugador.getID());
            pre.setString(2,p1.getNombre());
            pre.setString(3,p1.getClase());
            pre.setInt(4,p1.getVida());
            pre.setInt(5,p1.getFuerza());
            pre.setInt(6,p1.getResistencia());
            pre.setInt(7,p1.getCritico());
            pre.setInt(8,p1.getArma().getIDarma());
            pre.setInt(9,p1.getEscudo().getIDescudo());
            pre.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    //Actualiz las armas del personaje en la base de datos
    private static void ActualizarPersonajeBaseDatos(Personaje p1) {
        try(Connection con = DriverManager.getConnection(URLfinal)){
            if(ExistePersonaje()){
                String sql = "UPDATE personajes SET Vida=?, Fuerza=?, Resistencia=?, Critico=? ,EspadaEquipada=?, EscudoEquipado=?, Experiencia=?, PuntosMejora=?, PuntosParaNivel=? WHERE IDpersonaje=?";
                PreparedStatement pre = con.prepareStatement(sql);
                pre.setInt(1,p1.getVida());
                pre.setInt(2,p1.getFuerza());
                pre.setInt(3,p1.getResistencia());
                pre.setInt(4,p1.getCritico());
                pre.setInt(5,p1.getArma().getIDarma());
                pre.setInt(6,p1.getEscudo().getIDescudo());
                pre.setInt(7,p1.PreguntarExperiencia());
                pre.setInt(8,p1.PreguntarPuntosdemejora());
                pre.setInt(9,p1.Preguntarpuntosparasubirnivel());
                pre.setInt(10,p1.getID());
                pre.executeUpdate();
            }else{
                System.out.println("No existe el personaje");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    //Metodo par comprobar si existe un personaje
    public static boolean ExistePersonaje(){
        boolean encontrado = false;
        try(Connection con = DriverManager.getConnection(URLfinal)){
            String sql = "SELECT * FROM personajes where IdPersonaje=? and IDusuario=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1,personaje.getID());
            pre.setInt(2,jugador.getID());
            ResultSet re = pre.executeQuery();
            if(re.next()){
                encontrado = true;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return encontrado;
    }


    //Fin metodos SQL /////////////////////////////////////////////////////////////////////


    //Metodos para JSON /////////////////////////////////////////////////////////////////
    //Escribir objeto
    private static void GuardarPersonajesJSON(){
        //Ayudas
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        //Conectar con el archivo
        try(FileWriter fw = new FileWriter(rutapersonajes)){
            String json = gson.toJson(personajes);
            fw.write(json);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    //Leer Json
    private static void LeerPersonajesJSON(){
        //Leer archivo
        try (FileReader fr = new FileReader(rutapersonajes)) {
            Gson gson = new Gson();
            Type LISTA = new TypeToken<ArrayList<Personaje>>() {
            }.getType();
            ArrayList<Personaje> json = gson.fromJson(fr, LISTA);
            personajes = json;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //----------------------------------------------------------------------------------------
    //Guardar el ultimo Json
    private static void GuardarUsuarioAnterior(Usuario usuario){
        //Ayudas
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        //Conectar con el archivo
        try(FileWriter fw = new FileWriter(rutausuarioanterior)){
            String json = gson.toJson(usuario);
            fw.write(json);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    //Cargar el usuario anterior Json
    private static void CargarUsuarioAnterior(){
        //Leer archivo
        try(FileReader fr = new FileReader(rutausuarioanterior)){
            Gson gson = new Gson();
            jugadoranterior = gson.fromJson(fr,Usuario.class);
        }catch (Exception e){
            //si el archivo no existe dará error pero no quiero que salga
        }
    }
    //comprobar que el ultimo usuario es el mismo
    private static boolean ComprobarUsuarioAnterior(String Nombre,String contrasena){
        boolean respuesta = false;
        if(jugadoranterior.getUsuario()!=null) {
            if (jugadoranterior.getUsuario().equals(Nombre)&&jugadoranterior.getContrasena().equals(contrasena)) {
                respuesta = true;
            }
        }
        return respuesta;
    }
    //-----------------------------------------------------------------------------------------
    //Guardar partidas
    private static void GuardarPartidasJson(){
        //Ayudas
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        //Conectar con el archivo
        try(FileWriter fw = new FileWriter(rutapartidas)){
            String json = gson.toJson(partidas);
            fw.write(json);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    //Cargar partidas
    private static void CargarPartidasJson(){
        //Leer archivo
        try (FileReader fr = new FileReader(rutapartidas)) {
            Gson gson = new Gson();
            Type LISTA = new TypeToken<ArrayList<Personaje>>() {
            }.getType();
            partidas = gson.fromJson(fr, LISTA);
        } catch (Exception e) {
            //Si el archivo de partidas no existe saltara erro pero no quiero mostar nada
        }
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

    //Arma aleatoria
    public static Arma ArmaAleatoria(int nivel){
        Arma arma = null;
        try(Connection con = DriverManager.getConnection(URLfinal)) {
            String sql = "SELECT count(*) FROM armas WHERE Nivel<=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1,nivel);
            ResultSet re = pre.executeQuery();
            int Nespadas=1;
            if(re.next()) {
                Nespadas = re.getInt("count(*)");
            }
            Random r = new Random();
            int aleatorio = r.nextInt(Nespadas)+1;
            String sql2 = "SELECT * FROM armas WHERE Nivel<=?";
            PreparedStatement pre2 = con.prepareStatement(sql2);
            pre2.setInt(1,nivel);
            ResultSet re2 = pre2.executeQuery();
            int contador = 0;
            while(re2.next()) {
                contador++;
                if(contador == aleatorio) {
                    arma = new Arma(
                            re2.getInt("IDArma"),
                            re2.getString("Nombre"),
                            re2.getInt("Fuerza"),
                            re2.getInt("Critico"),
                            re2.getInt("Experiencia")
                    );
                    break;
                }
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return arma;
    }

    //Escudo aleatorio
    public static Escudo EscudoAleatorio(int nivel){
        Escudo escudo = null;
        try(Connection con = DriverManager.getConnection(URLfinal);) {
            String sql = "SELECT count(*) FROM escudos WHERE Nivel<=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1,nivel);
            ResultSet re = pre.executeQuery();
            int Nescudos = 0;
            if(re.next()) {
                Nescudos = re.getInt("count(*)");
            }
            Random r = new Random();
            int aleatorio = r.nextInt(Nescudos)+1;
            String sql2 = "SELECT * FROM escudos WHERE Nivel<=?";
            PreparedStatement pre2 = con.prepareStatement(sql2);
            pre2.setInt(1,nivel);
            ResultSet re2 = pre2.executeQuery();
            int contador = 0;
            while(re2.next()){
                contador++;
                if(contador == aleatorio) {
                    escudo = new Escudo(
                            re2.getInt("IDescudo"),
                            re2.getString("Nombre"),
                            re2.getInt("Defensa"),
                            re2.getInt("Experiencia")
                    );
                    break;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return escudo;
    }




}
