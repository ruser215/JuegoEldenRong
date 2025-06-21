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
    private static Color blanco = new Color(255, 255, 255);
    private static Color amarillo = new Color(234, 212, 125);
    private static Color FondoTextos = new Color(0, 0, 0, 121);
    private static Color FondoPanel = new Color(0, 0, 0, 140);
    private static Color Transparente = new Color(0, 0, 0, 0);

    private static Color RojoVida = new Color(230, 12, 12);
    private static Color VerdeVida = new Color(39, 227, 12);
    private static Color AmarilloVida = new Color(226, 234, 5);
    private static Color Negro = new Color(0, 0, 0);

    private static Border borde1 = BorderFactory.createLineBorder(new Color(234, 212, 125), 1);

    private static Border bordetransparente(int tamaño) {
        return BorderFactory.createLineBorder(Transparente, tamaño);
    }

    private static Font verdana(int tamaño) {
        return new Font("Verdana", Font.BOLD, tamaño);
    }

    ;
    //Variables ventana
    private static int ancho = 1080;
    private static int alto = 720;

    //Variables para jugar
    private static Usuario userayuda = new Usuario(-1, "Usuarioprueba", "Contrasenaprueba");
    private static Personaje pjayuda = new Personaje("Jose", "Guerrero", 1500, 100, 40, 20, new Escudo(10, "Escudo", 10, 100), new Arma(29, "Perry", 100, 30, 150), 40);
    private static Usuario jugador = new Usuario();
    private static Enemigo enemigo1;
    private static Usuario jugadoranterior = userayuda;
    private static Personaje personaje; //Variable para personaje registrado
    private static PartidaGuardada Partida; // variable para la partida del personaje seleccionado
    private static ArrayList<Personaje> personajes = new ArrayList<>();
    private static ArrayList<PartidaGuardada> partidas = new ArrayList<>();

    //variables de la partida guardada
    //variables de la partida
    private static boolean visto_Texto_Principio = false;        //Texto del inicio
    private static boolean visto_Texto_altar = false;            //texto del altar
    private static boolean visto_Texto_Hoguera = false;          //Texto de la hoguera
    private static boolean visto_puertas = false;                //texto de las puertas
    private static boolean hoguera = false;                      //bloquea el uso de la hoguera
    private static boolean altar = false;                        //bloquea el uso del altar
    private static boolean quimera = false;                      //texto de la puerta de la quimera
    private static int cont = 0;                                 //Contador de las salas pasadas


    //Variables globales
    private static JFrame General = new JFrame("Elden ring");
    private static JPanel Principal;


    //Variables de sql
    private static String URLfinal = "jdbc:sqlite:/home/ruser/Escritorio/Programacion/Tema 8/BaseDatos/Eldenring.db";
    private static boolean limpiar = false;

    //Variables para Json
    private static String rutapersonajes = "src/main/resources/Base de datos/Personajes.json";
    private static String rutausuarioanterior = "src/main/resources/Base de datos/UsuarioAnterior.json";
    private static String rutapartidas = "src/main/resources/Base de datos/PartidasGuardadas.json";

    public static void main(String[] args) {
        HabitacionPrincipal();
        General.repaint();
    }

    //Metodos para las ventanas
    private static void CrearVentana(String RutaImagen) {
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

    private static void LimpiarVentana(boolean limpiar) {
        if (limpiar) {
            General.getContentPane().removeAll();
            Principal.removeAll();
        }
    }

    private static ImageIcon Reescalado(int largo, int alto, String Imagen) {
        ImageIcon flecha = new ImageIcon(Imagen);
        Image reescaladoflecha = flecha.getImage().getScaledInstance(largo, alto, Image.SCALE_SMOOTH);
        ImageIcon flechareescalada = new ImageIcon(reescaladoflecha);
        return flechareescalada;
    }

    //Ventanas
    private static void InicioPrograma() {
        CrearVentana("src/main/resources/Imagenes/PortadaPrincipal.jpg");
        JButton iniciar = new JButton("Iniciar Sesión");
        iniciar.setBounds(750, 400, 150, 30);
        iniciar.setBackground(amarillo);
        General.add(iniciar);

        JButton Resgistrar = new JButton("Registrarse");
        Resgistrar.setBackground(amarillo);
        Resgistrar.setBounds(750, 450, 150, 30);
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

    private static void Registrar() {
        LimpiarVentana(limpiar);
        CrearVentana("src/main/resources/Imagenes/FondoRegistro.jpg");
        //Cuadro donde va el formulario
        JPanel centro = new JPanel();
        centro.setBorder(borde1);
        centro.setBounds(650, 150, 260, 390);
        centro.setBorder(borde1);
        centro.setBackground(FondoPanel);
        centro.setLayout(null);
        General.add(centro);

        JLabel TextoUsuario = new JLabel("Usuario:");
        TextoUsuario.setBounds(30, 20, 100, 20);
        TextoUsuario.setForeground(amarillo);
        centro.add(TextoUsuario);

        JTextField PanelUsuario = new JTextField();
        PanelUsuario.setBounds(30, 40, 200, 20);
        PanelUsuario.setBorder(borde1);
        PanelUsuario.setBackground(FondoTextos);
        PanelUsuario.setForeground(amarillo);
        centro.add(PanelUsuario);

        JLabel Nombretexto = new JLabel("Nombre:");
        Nombretexto.setBounds(30, 70, 100, 20);
        Nombretexto.setForeground(amarillo);
        centro.add(Nombretexto);

        JTextField Nombrepanel = new JTextField();
        Nombrepanel.setBounds(30, 90, 200, 20);
        Nombrepanel.setBackground(FondoTextos);
        Nombrepanel.setBorder(borde1);
        Nombrepanel.setForeground(amarillo);
        centro.add(Nombrepanel);

        JLabel Apellido1Texto = new JLabel("Primer apellido:");
        Apellido1Texto.setBounds(30, 120, 200, 20);
        Apellido1Texto.setForeground(amarillo);
        centro.add(Apellido1Texto);

        JTextField Apellido1Panel = new JTextField();
        Apellido1Panel.setBounds(30, 140, 200, 20);
        Apellido1Panel.setBorder(borde1);
        Apellido1Panel.setBackground(FondoTextos);
        Apellido1Panel.setForeground(amarillo);
        centro.add(Apellido1Panel);

        JLabel Apellido2Texto = new JLabel("Segundo Apellido:");
        Apellido2Texto.setBounds(30, 170, 200, 20);
        Apellido2Texto.setForeground(amarillo);
        centro.add(Apellido2Texto);

        JTextField Apellido2Panel = new JTextField();
        Apellido2Panel.setBounds(30, 190, 200, 20);
        Apellido2Panel.setBorder(borde1);
        Apellido2Panel.setForeground(amarillo);
        Apellido2Panel.setBackground(FondoTextos);
        centro.add(Apellido2Panel);

        JLabel ContrasenaTexto = new JLabel("Contraseña:");
        ContrasenaTexto.setBounds(30, 220, 200, 20);
        ContrasenaTexto.setForeground(amarillo);
        centro.add(ContrasenaTexto);

        JPasswordField ContrasenaPanel = new JPasswordField();
        ContrasenaPanel.setBounds(30, 240, 200, 20);
        ContrasenaPanel.setBorder(borde1);
        ContrasenaPanel.setBackground(FondoTextos);
        ContrasenaPanel.setForeground(amarillo);
        centro.add(ContrasenaPanel);

        JLabel ConfirTexto = new JLabel("Confirma la Contraseña:");
        ConfirTexto.setBounds(30, 270, 200, 20);
        ConfirTexto.setForeground(amarillo);
        centro.add(ConfirTexto);

        JPasswordField ConfirmaPanel = new JPasswordField();
        ConfirmaPanel.setBounds(30, 290, 200, 20);
        ConfirmaPanel.setForeground(amarillo);
        ConfirmaPanel.setBackground(FondoTextos);
        ConfirmaPanel.setBorder(borde1);
        centro.add(ConfirmaPanel);

        JButton atras = new JButton(Reescalado(15, 10, "src/main/resources/Imagenes/flecha.png"));
        atras.setBounds(30, 340, 40, 20);
        atras.setBackground(amarillo);
        centro.add(atras);

        JButton Registrar = new JButton("Registrarme");
        Registrar.setBounds(80, 340, 150, 20);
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

                if (Contrasena1.equals(Contrasena2)) {
                    boolean correcto = true;
                    if (Usuario.trim().equals("")) {
                        PanelUsuario.setText("(Obligatorio)");
                        correcto = false;
                    }
                    if (Nombre.trim().equals("")) {
                        Nombrepanel.setText("(Obligatorio)");
                        correcto = false;
                    }
                    if (Apellido1.trim().equals("")) {
                        Apellido1Panel.setText("(Obligatorio)");
                        correcto = false;
                    }
                    try (Connection con = DriverManager.getConnection(URLfinal)) {
                        String sql = "SELECT * " +
                                " FROM usuarios " +
                                " WHERE Usuario = ? ;";
                        PreparedStatement pre = con.prepareStatement(sql);
                        pre.setString(1, Usuario);
                        ResultSet rs = pre.executeQuery();
                        if (rs.next()) {
                            correcto = false;
                            PanelUsuario.setText(" Usuario ya registrado");
                        }
                    } catch (SQLException b) {
                        b.printStackTrace();
                    }
                    if (correcto) {
                        try (Connection con = DriverManager.getConnection(URLfinal)) {
                            String sql = "INSERT INTO usuarios (Usuario,Nombre,Apellido1,Apellido2,Clave) " +
                                    " VALUES (?,?,?,?,?) ;";
                            PreparedStatement pre = con.prepareStatement(sql);
                            pre.setString(1, Usuario);
                            pre.setString(2, Nombre);
                            pre.setString(3, Apellido1);
                            pre.setString(4, Apellido2);
                            pre.setString(5, Contrasena1);
                            pre.executeUpdate();
                            LimpiarVentana(limpiar);
                            InicioPrograma();
                        } catch (SQLException g) {
                            g.printStackTrace();
                        }
                    }
                } else {
                    PanelUsuario.setText("Error en Contraseñas");
                    Nombrepanel.setText("");
                    Apellido1Panel.setText("");
                    Apellido2Panel.setText("");
                }

            }
        });
    }

    private static void Iniciarsesion() {
        LimpiarVentana(limpiar);
        CrearVentana("src/main/resources/Imagenes/FonfoIniciosesion.jpg");

        JPanel centro = new JPanel();
        centro.setBounds(450, 200, 200, 190);
        centro.setBackground(FondoPanel);
        centro.setLayout(null);

        Principal.add(centro);

        //parte para agrear cosas
        JLabel UsuarioTexto = new JLabel("Usuario");
        UsuarioTexto.setBounds(20, 30, 50, 10);
        UsuarioTexto.setForeground(amarillo);
        centro.add(UsuarioTexto);

        JTextField IngresarUsuario = new JTextField();
        IngresarUsuario.setBounds(20, 50, 160, 20);
        IngresarUsuario.setBackground(FondoTextos);
        IngresarUsuario.setOpaque(false);
        IngresarUsuario.setLayout(null);
        IngresarUsuario.setMargin(new Insets(0, 10, 0, 0));
        //Cambiar borde
        IngresarUsuario.setBorder(borde1);
        IngresarUsuario.setForeground(amarillo);
        IngresarUsuario.setMargin(new Insets(0, 60, 0, 0));
        centro.add(IngresarUsuario);

        JLabel ClaveTexto = new JLabel("Contraseña");
        ClaveTexto.setBounds(20, 80, 70, 10);
        ClaveTexto.setForeground(amarillo);
        centro.add(ClaveTexto);


        JPasswordField Ingresarclave = new JPasswordField();
        Ingresarclave.setBounds(20, 100, 160, 20);
        Ingresarclave.setBackground(FondoTextos);
        Ingresarclave.setOpaque(false);
        Ingresarclave.setBorder(borde1);
        Ingresarclave.setForeground(amarillo);
        Ingresarclave.setMargin(new Insets(0, 60, 0, 0));
        centro.add(Ingresarclave);

        JButton enviar = new JButton("Entrar");
        enviar.setBounds(80, 140, 100, 20);
        enviar.setBackground(amarillo);
        centro.add(enviar);

        JButton atras = new JButton(Reescalado(15, 10, "src/main/resources/Imagenes/flecha.png"));
        atras.setBounds(20, 140, 30, 20);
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
                if (!ComprobarUsuarioAnterior(Usuario, Contrasena)) {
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
                                    jugador = new Usuario(rs.getInt("IDusuario"), rs.getString("Usuario"), rs.getString("Clave"));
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
                } else {
                    LeerPersonajesJSON();
                    CargarPartidasJson();
                    CargarCrearEliminarPersonaje();
                }
            }
        });
    }

    private static void CargarCrearEliminarPersonaje() {
        int Npersonajes = personajes.size();
        LimpiarVentana(limpiar);

        CrearVentana("src/main/resources/Imagenes/PortadaSelecionPersonajes.jpeg");

        //Usuario
        JLabel Usuario = new JLabel(jugador.getUsuario());
        Usuario.setBounds(30, 30, 200, 30);
        Usuario.setFont(new Font("Verdana", Font.BOLD, 30));
        Usuario.setForeground(amarillo);
        General.add(Usuario);

        //Panel de personajes
        JPanel panel = new JPanel();
        panel.setBounds(600, 100, 400, 450);
        panel.setBorder(borde1);
        panel.setBackground(FondoPanel);
        panel.setLayout(null);
        General.add(panel);

        JButton salir = new JButton(Reescalado(50, 20, "src/main/resources/Imagenes/flecha.png"));
        salir.setBounds(20, 390, 70, 30);
        salir.setBackground(amarillo);
        panel.add(salir);

        salir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InicioPrograma();
            }
        });

        JButton crear0;


        if (Npersonajes == 0) {
            crear0 = new JButton("+");
            crear0.setFont(verdana(100));
            crear0.setForeground(amarillo);
            crear0.setBounds(20, 20, 360, 100);
            crear0.setBackground(FondoTextos);
            crear0.setBorder(borde1);
            panel.add(crear0);

            crear0.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    CrearPersonaje();
                }
            });

        } else if (Npersonajes == 3) {
            //personaje 1
            JPanel pj1 = new JPanel();
            pj1.setBounds(20, 20, 360, 100);
            pj1.setBorder(borde1);
            pj1.setBackground(FondoTextos);
            panel.add(pj1);

            //caracteristicas personaje
            PartidaGuardada ayuda31 = PartidaEspecifica(personajes.get(0));
            JLabel Nombre31 = new JLabel(personajes.get(0).getNombre());
            Nombre31.setBounds(60, 10, 200, 25);
            Nombre31.setFont(verdana(20));
            Nombre31.setForeground(amarillo);
            pj1.add(Nombre31);


            JLabel ClaseTexto31 = new JLabel("Clase:");
            ClaseTexto31.setBounds(40, 40, 200, 20);
            ClaseTexto31.setFont(verdana(15));
            ClaseTexto31.setForeground(amarillo);
            pj1.add(ClaseTexto31);

            JLabel ClaseNumero31 = new JLabel(personajes.get(0).getClase());
            ClaseNumero31.setBounds(90, 40, 200, 20);
            ClaseNumero31.setFont(verdana(15));
            ClaseNumero31.setForeground(amarillo);
            pj1.add(ClaseNumero31);

            JLabel PuertasTexto31 = new JLabel("Puertas pasadas:");
            PuertasTexto31.setBounds(25, 65, 200, 20);
            PuertasTexto31.setFont(verdana(15));
            PuertasTexto31.setForeground(amarillo);
            pj1.add(PuertasTexto31);

            JLabel PuertasNumero31 = new JLabel(String.valueOf(ayuda31.ContadorComabates()));
            PuertasNumero31.setBounds(155, 65, 200, 20);
            PuertasNumero31.setFont(verdana(15));
            PuertasNumero31.setForeground(amarillo);
            pj1.add(PuertasNumero31);

            //Botones

            JButton Cargar31 = new JButton("Cargar");
            Cargar31.setBounds(230, 20, 110, 20);
            Cargar31.setBackground(amarillo);
            Cargar31.setFont(verdana(20));
            pj1.add(Cargar31);

            JButton Eliminar31 = new JButton("Eliminar");
            Eliminar31.setBounds(230, 60, 110, 20);
            Eliminar31.setBackground(amarillo);
            Eliminar31.setFont(verdana(18));
            pj1.add(Eliminar31);

            Eliminar31.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    BorrarPersonajeSQL(0);
                    CargarPersonajesJugadorSQL();
                    GuardarPersonajesJSON();
                    CargarPartidasJugadorSQL();
                    GuardarPartidasJson();
                    CargarCrearEliminarPersonaje();
                }
            });

            Cargar31.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Cargarpartidaenlasvariables(PartidaEspecifica(personajes.get(0)));
                    personaje = personajes.get(0);
                    HabitacionPrincipal();
                }
            });


            //Personaje 2
            JPanel pj2 = new JPanel();
            pj2.setBounds(20, 140, 360, 100);
            pj2.setBackground(FondoTextos);
            pj2.setBorder(borde1);
            panel.add(pj2);

            //caracteristicas personaje
            JLabel Nombre32 = new JLabel(personajes.get(1).getNombre());
            Nombre32.setBounds(60, 10, 200, 25);
            Nombre32.setFont(verdana(20));
            Nombre32.setForeground(amarillo);
            pj2.add(Nombre32);


            JLabel ClaseTexto21 = new JLabel("Clase:");
            ClaseTexto21.setBounds(40, 40, 200, 20);
            ClaseTexto21.setFont(verdana(15));
            ClaseTexto21.setForeground(amarillo);
            pj2.add(ClaseTexto21);

            JLabel ClaseNumero32 = new JLabel(personajes.get(1).getClase());
            ClaseNumero32.setBounds(90, 40, 200, 20);
            ClaseNumero32.setFont(verdana(15));
            ClaseNumero32.setForeground(amarillo);
            pj2.add(ClaseNumero32);

            JLabel PuertasTexto32 = new JLabel("Puertas pasadas:");
            PuertasTexto32.setBounds(25, 65, 200, 20);
            PuertasTexto32.setFont(verdana(15));
            PuertasTexto32.setForeground(amarillo);
            pj2.add(PuertasTexto32);

            PartidaGuardada ayuda32 = PartidaEspecifica(personajes.get(1));
            JLabel PuertasNumero32 = new JLabel(String.valueOf(ayuda32.ContadorComabates()));
            PuertasNumero32.setBounds(155, 65, 200, 20);
            PuertasNumero32.setFont(verdana(15));
            PuertasNumero32.setForeground(amarillo);
            pj2.add(PuertasNumero32);

            //Botones

            JButton Cargar32 = new JButton("Cargar");
            Cargar32.setBounds(230, 20, 110, 20);
            Cargar32.setBackground(amarillo);
            Cargar32.setFont(verdana(20));
            pj2.add(Cargar32);

            JButton Eliminar32 = new JButton("Eliminar");
            Eliminar32.setBounds(230, 60, 110, 20);
            Eliminar32.setBackground(amarillo);
            Eliminar32.setFont(verdana(18));
            pj2.add(Eliminar32);

            Eliminar32.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    BorrarPersonajeSQL(1);
                    CargarPersonajesJugadorSQL();
                    GuardarPersonajesJSON();
                    CargarPartidasJugadorSQL();
                    GuardarPartidasJson();
                    CargarCrearEliminarPersonaje();
                }
            });

            Cargar32.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Cargarpartidaenlasvariables(PartidaEspecifica(personajes.get(1)));
                    personaje = personajes.get(1);
                    HabitacionPrincipal();
                }
            });


            //Personaje 3
            JPanel pj3 = new JPanel();
            pj3.setBounds(20, 260, 360, 100);
            pj3.setBorder(borde1);
            pj3.setBackground(FondoTextos);
            panel.add(pj3);

            //caracteristicas personaje
            JLabel Nombre33 = new JLabel(personajes.get(2).getNombre());
            Nombre33.setBounds(60, 10, 200, 25);
            Nombre33.setFont(verdana(20));
            Nombre33.setForeground(amarillo);
            pj3.add(Nombre33);


            JLabel ClaseTexto33 = new JLabel("Clase:");
            ClaseTexto33.setBounds(40, 40, 200, 20);
            ClaseTexto33.setFont(verdana(15));
            ClaseTexto33.setForeground(amarillo);
            pj3.add(ClaseTexto33);

            JLabel ClaseNumero33 = new JLabel(personajes.get(2).getClase());
            ClaseNumero33.setBounds(90, 40, 200, 20);
            ClaseNumero33.setFont(verdana(15));
            ClaseNumero33.setForeground(amarillo);
            pj3.add(ClaseNumero33);

            JLabel PuertasTexto33 = new JLabel("Puertas pasadas:");
            PuertasTexto33.setBounds(25, 65, 200, 20);
            PuertasTexto33.setFont(verdana(15));
            PuertasTexto33.setForeground(amarillo);
            pj3.add(PuertasTexto33);

            PartidaGuardada ayuda33 = PartidaEspecifica(personajes.get(2));
            JLabel PuertasNumero33 = new JLabel(String.valueOf(ayuda33.ContadorComabates()));
            PuertasNumero33.setBounds(155, 65, 200, 20);
            PuertasNumero33.setFont(verdana(15));
            PuertasNumero33.setForeground(amarillo);
            pj3.add(PuertasNumero33);

            //Botones

            JButton Cargar33 = new JButton("Cargar");
            Cargar33.setBounds(230, 20, 110, 20);
            Cargar33.setBackground(amarillo);
            Cargar33.setFont(verdana(20));
            pj3.add(Cargar33);

            JButton Eliminar33 = new JButton("Eliminar");
            Eliminar33.setBounds(230, 60, 110, 20);
            Eliminar33.setBackground(amarillo);
            Eliminar33.setFont(verdana(18));
            pj3.add(Eliminar33);

            Eliminar33.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    BorrarPersonajeSQL(2);
                    CargarPersonajesJugadorSQL();
                    GuardarPersonajesJSON();
                    CargarPartidasJugadorSQL();
                    GuardarPartidasJson();
                    CargarCrearEliminarPersonaje();
                }
            });

            Cargar33.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Cargarpartidaenlasvariables(PartidaEspecifica(personajes.get(2)));
                    personaje=personajes.get(2);
                    HabitacionPrincipal();
                }
            });


        } else if (Npersonajes == 2) {
            //personaje 1
            JPanel pj1 = new JPanel();
            pj1.setBounds(20, 20, 360, 100);
            pj1.setBorder(borde1);
            pj1.setBackground(FondoTextos);
            panel.add(pj1);

            //caracteristicas personaje
            JLabel Nombre21 = new JLabel(personajes.get(0).getNombre());
            Nombre21.setBounds(60, 10, 200, 25);
            Nombre21.setFont(verdana(20));
            Nombre21.setForeground(amarillo);
            pj1.add(Nombre21);


            JLabel ClaseTexto21 = new JLabel("Clase:");
            ClaseTexto21.setBounds(40, 40, 200, 20);
            ClaseTexto21.setFont(verdana(15));
            ClaseTexto21.setForeground(amarillo);
            pj1.add(ClaseTexto21);

            JLabel ClaseNumero21 = new JLabel(personajes.get(0).getClase());
            ClaseNumero21.setBounds(90, 40, 200, 20);
            ClaseNumero21.setFont(verdana(15));
            ClaseNumero21.setForeground(amarillo);
            pj1.add(ClaseNumero21);

            JLabel PuertasTexto21 = new JLabel("Puertas pasadas:");
            PuertasTexto21.setBounds(25, 65, 200, 20);
            PuertasTexto21.setFont(verdana(15));
            PuertasTexto21.setForeground(amarillo);
            pj1.add(PuertasTexto21);

            PartidaGuardada ayuda21 = PartidaEspecifica(personajes.get(0));
            JLabel PuertasNumero21 = new JLabel(String.valueOf(ayuda21.ContadorComabates()));
            PuertasNumero21.setBounds(155, 65, 200, 20);
            PuertasNumero21.setFont(verdana(15));
            PuertasNumero21.setForeground(amarillo);
            pj1.add(PuertasNumero21);

            //Botones

            JButton Cargar21 = new JButton("Cargar");
            Cargar21.setBounds(230, 20, 110, 20);
            Cargar21.setBackground(amarillo);
            Cargar21.setFont(verdana(20));
            pj1.add(Cargar21);

            JButton Eliminar21 = new JButton("Eliminar");
            Eliminar21.setBounds(230, 60, 110, 20);
            Eliminar21.setBackground(amarillo);
            Eliminar21.setFont(verdana(18));
            pj1.add(Eliminar21);

            Eliminar21.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    BorrarPersonajeSQL(0);
                    CargarPersonajesJugadorSQL();
                    GuardarPersonajesJSON();
                    CargarPartidasJugadorSQL();
                    GuardarPartidasJson();
                    CargarCrearEliminarPersonaje();
                }
            });

            Cargar21.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Cargarpartidaenlasvariables(PartidaEspecifica(personajes.get(0)));
                    personaje=personajes.get(0);
                    HabitacionPrincipal();
                }
            });


            //Personaje 2
            JPanel pj2 = new JPanel();
            pj2.setBounds(20, 140, 360, 100);
            pj2.setBackground(FondoTextos);
            pj2.setBorder(borde1);
            panel.add(pj2);

            //caracteristicas personaje
            JLabel Nombre22 = new JLabel(personajes.get(1).getNombre());
            Nombre22.setBounds(60, 10, 200, 25);
            Nombre22.setFont(verdana(20));
            Nombre22.setForeground(amarillo);
            pj2.add(Nombre22);

            JLabel ClaseTexto22 = new JLabel("Clase:");
            ClaseTexto22.setBounds(40, 40, 200, 20);
            ClaseTexto22.setFont(verdana(15));
            ClaseTexto22.setForeground(amarillo);
            pj2.add(ClaseTexto22);

            JLabel ClaseNumero22 = new JLabel(personajes.get(1).getClase());
            ClaseNumero22.setBounds(90, 40, 200, 20);
            ClaseNumero22.setFont(verdana(15));
            ClaseNumero22.setForeground(amarillo);
            pj2.add(ClaseNumero22);

            JLabel PuertasTexto22 = new JLabel("Puertas pasadas:");
            PuertasTexto22.setBounds(25, 65, 200, 20);
            PuertasTexto22.setFont(verdana(15));
            PuertasTexto22.setForeground(amarillo);
            pj2.add(PuertasTexto22);

            PartidaGuardada ayuda22 = PartidaEspecifica(personajes.get(1));
            JLabel PuertasNumero22 = new JLabel(String.valueOf(ayuda22.ContadorComabates()));
            PuertasNumero22.setBounds(155, 65, 200, 20);
            PuertasNumero22.setFont(verdana(15));
            PuertasNumero22.setForeground(amarillo);
            pj2.add(PuertasNumero22);

            //Botones

            JButton Cargar22 = new JButton("Cargar");
            Cargar22.setBounds(230, 20, 110, 20);
            Cargar22.setBackground(amarillo);
            Cargar22.setFont(verdana(20));
            pj2.add(Cargar22);

            JButton Eliminar22 = new JButton("Eliminar");
            Eliminar22.setBounds(230, 60, 110, 20);
            Eliminar22.setBackground(amarillo);
            Eliminar22.setFont(verdana(18));
            pj2.add(Eliminar22);

            Eliminar22.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    BorrarPersonajeSQL(1);
                    CargarPersonajesJugadorSQL();
                    GuardarPersonajesJSON();
                    CargarPartidasJugadorSQL();
                    GuardarPartidasJson();
                    CargarCrearEliminarPersonaje();
                }
            });

            Cargar22.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Cargarpartidaenlasvariables(PartidaEspecifica(personajes.get(1)));
                    personaje=personajes.get(1);
                    HabitacionPrincipal();
                }
            });


            //Nuevo pj
            crear0 = new JButton("+");
            crear0.setFont(verdana(100));
            crear0.setForeground(amarillo);
            crear0.setBounds(20, 260, 360, 100);
            crear0.setBackground(FondoTextos);
            crear0.setBorder(borde1);
            panel.add(crear0);

            crear0.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    CrearPersonaje();
                }
            });
        } else {
            //personaje 1
            JPanel pj1 = new JPanel();
            pj1.setBounds(20, 20, 360, 100);
            pj1.setBorder(borde1);
            pj1.setBackground(FondoTextos);
            panel.add(pj1);

            //caracteristicas personaje
            JLabel Nombre11 = new JLabel(personajes.get(0).getNombre());
            Nombre11.setBounds(60, 10, 200, 25);
            Nombre11.setFont(verdana(20));
            Nombre11.setForeground(amarillo);
            pj1.add(Nombre11);

            JLabel ClaseTexto11 = new JLabel("Clase:");
            ClaseTexto11.setBounds(40, 40, 200, 20);
            ClaseTexto11.setFont(verdana(15));
            ClaseTexto11.setForeground(amarillo);
            pj1.add(ClaseTexto11);

            JLabel ClaseNumero11 = new JLabel(personajes.get(0).getClase());
            ClaseNumero11.setBounds(90, 40, 200, 20);
            ClaseNumero11.setFont(verdana(15));
            ClaseNumero11.setForeground(amarillo);
            pj1.add(ClaseNumero11);

            JLabel PuertasTexto11 = new JLabel("Puertas pasadas:");
            PuertasTexto11.setBounds(25, 65, 200, 20);
            PuertasTexto11.setFont(verdana(15));
            PuertasTexto11.setForeground(amarillo);
            pj1.add(PuertasTexto11);

            PartidaGuardada ayuda11 = PartidaEspecifica(personajes.get(0));
            JLabel PuertasNumero11 = new JLabel(String.valueOf(ayuda11.ContadorComabates()));
            PuertasNumero11.setBounds(155, 65, 200, 20);
            PuertasNumero11.setFont(verdana(15));
            PuertasNumero11.setForeground(amarillo);
            pj1.add(PuertasNumero11);

            //Botones

            JButton Cargar11 = new JButton("Cargar");
            Cargar11.setBounds(230, 20, 110, 20);
            Cargar11.setBackground(amarillo);
            Cargar11.setFont(verdana(20));
            pj1.add(Cargar11);

            JButton Eliminar11 = new JButton("Eliminar");
            Eliminar11.setBounds(230, 60, 110, 20);
            Eliminar11.setBackground(amarillo);
            Eliminar11.setFont(verdana(18));
            pj1.add(Eliminar11);

            Eliminar11.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    BorrarPersonajeSQL(0);
                    CargarPersonajesJugadorSQL();
                    GuardarPersonajesJSON();
                    CargarPartidasJugadorSQL();
                    GuardarPartidasJson();
                    CargarCrearEliminarPersonaje();
                }
            });

            Cargar11.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Cargarpartidaenlasvariables(PartidaEspecifica(personajes.get(0)));
                    personaje=personajes.get(0);
                    HabitacionPrincipal();
                }
            });

            //Nuevo pj
            crear0 = new JButton("+");
            crear0.setFont(verdana(100));
            crear0.setForeground(amarillo);
            crear0.setBounds(20, 140, 360, 100);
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

    private static void CrearPersonaje() {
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
        centro.setBounds(100, 95, 880, 485);
        centro.setBorder(borde1);
        centro.setBackground(FondoPanel);
        centro.setLayout(null);
        General.add(centro);

        //Boton para volver atras
        JButton atras = new JButton(Reescalado(15, 10, "src/main/resources/Imagenes/flecha.png"));
        atras.setBounds(20, 440, 40, 20);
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
        NombreLabel.setBounds(130, 24, 150, 30);
        NombreLabel.setFont(verdana(30));
        centro.add(NombreLabel);

        //parte para escribir el nombre
        JTextField NombrePanel = new JTextField();
        NombrePanel.setBounds(280, 25, 400, 40);
        NombrePanel.setBorder(borde1);
        NombrePanel.setFont(verdana(30));
        NombrePanel.setBackground(FondoPanel);
        NombrePanel.setForeground(amarillo);
        NombrePanel.setHorizontalAlignment(JTextField.CENTER);
        centro.add(NombrePanel);

        //panel de la seleccion de la clase
        JPanel Clases = new JPanel();
        Clases.setBounds(200, 80, 650, 380);
        Clases.setBorder(borde1);
        Clases.setBackground(Transparente);
        Clases.setLayout(null);
        centro.add(Clases);

        // Nombre seleccion
        JLabel SeleccionaClase = new JLabel("Selecciona Clase:");
        SeleccionaClase.setBounds(10, 5, 200, 20);
        SeleccionaClase.setForeground(amarillo);
        Clases.add(SeleccionaClase);

        int largoimagen = 190;
        int altoimagen = 280;

        JLabel MarginadoImagen = new JLabel(Reescalado(100, 270, "src/main/resources/Imagenes/Marginado.png"));
        MarginadoImagen.setBounds(470, 90, 100, 270);
        Clases.add(MarginadoImagen);

        JLabel GuerreroImagen = new JLabel(Reescalado(150, altoimagen, "src/main/resources/Imagenes/Caballero.png"));
        GuerreroImagen.setBounds(50, 80, 150, altoimagen);
        Clases.add(GuerreroImagen);

        JLabel BandidoImagen = new JLabel(Reescalado(250, altoimagen, "src/main/resources/Imagenes/Bandido.png"));
        BandidoImagen.setBounds(200, 80, 250, altoimagen);
        Clases.add(BandidoImagen);


        //Boton para Crear Personaje
        JButton Crearpj = new JButton("Crear");
        Crearpj.setBounds(80, 440, 100, 20);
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
        ClaseSeleccion.setBounds(70, 100, 100, 20);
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
        VidaMaximaNumero.setBounds(100, 130, 100, 20);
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
        FuerzaNumero.setBounds(80, 160, 100, 20);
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
        ResistenciaNumero.setBounds(115, 190, 100, 20);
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
        CriticoNumero.setBounds(80, 220, 100, 20);
        CriticoNumero.setFont(fuente1);
        CriticoNumero.setForeground(amarillo);
        centro.add(CriticoNumero);

        //Botones Selecion de personajes
        JButton Guerreroboton = new JButton("Guerrero");
        Guerreroboton.setBounds(90, 50, 100, 20);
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
        Bandidoboton.setBounds(280, 50, 100, 20);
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
        Marginadoboton.setBounds(470, 50, 100, 20);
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
                        ClaseSeleccion.getText(),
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

    private static void HabitacionPrincipal() {
        LimpiarVentana(limpiar);

        if (hoguera == true && altar == false) {
            CrearVentana("src/main/resources/Imagenes/MazmorraPrincipalHogueraApagada.png");
        }
        if (hoguera == false && altar == false) {
            CrearVentana("src/main/resources/Imagenes/MazmorraPrincipal.png");

        }


        JLabel Hogueratexto = new JLabel("Hoguera");
        Hogueratexto.setBounds(140, 370, 200, 25);
        Hogueratexto.setFont(verdana(15));
        Hogueratexto.setForeground(blanco);
        Principal.add(Hogueratexto);

        JLabel altartexto = new JLabel("Altar");
        altartexto.setBounds(830, 40, 200, 25);
        altartexto.setFont(verdana(15));
        altartexto.setForeground(blanco);
        Principal.add(altartexto);

        JLabel Puertastexto = new JLabel("Puertas");
        Puertastexto.setBounds(380, 260, 200, 25);
        Puertastexto.setFont(verdana(15));
        Puertastexto.setForeground(blanco);
        Principal.add(Puertastexto);

        JButton Hogueraboton = new JButton();
        Hogueraboton.setBounds(80, 370, 195, 280);
        Hogueraboton.setOpaque(false);
        Hogueraboton.setContentAreaFilled(false);
        Hogueraboton.setBackground(Transparente);
        Hogueraboton.setBorder(bordetransparente(0));
        Principal.add(Hogueraboton);

        JButton Altarboton = new JButton();
        Altarboton.setBounds(680, 40, 330, 600);
        Altarboton.setOpaque(false);
        Altarboton.setContentAreaFilled(false);
        Altarboton.setBackground(Transparente);
        Altarboton.setBorder(bordetransparente(0));
        Principal.add(Altarboton);

        JButton Puertasboton = new JButton();
        Puertasboton.setBounds(350, 260, 115, 140);
        Puertasboton.setOpaque(false);
        Puertasboton.setContentAreaFilled(false);
        Puertasboton.setBackground(Transparente);
        Puertasboton.setBorder(bordetransparente(0));
        Principal.add(Puertasboton);

        JButton salir = new JButton();
        salir.setBounds(10, 10, 40, 30);
        salir.setIcon(Reescalado(30, 20, "src/main/resources/Imagenes/flecha.png"));
        salir.setBackground(amarillo);
        Principal.add(salir);


        Hogueraboton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (hoguera == false) {
                    Hoguera();
                    Principal.repaint();
                } else {
                    Principal.repaint();
                }
            }
        });

        Altarboton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Altar();
            }
        });




        salir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ActualizarPersonajeBaseDatos(personaje);
                GuardarPartidasJugadorSQL();
                CargarPartidasJugadorSQL();
                CargarPersonajesJugadorSQL();
                GuardarPartidasJson();
                GuardarPersonajesJSON();
                CargarCrearEliminarPersonaje();
            }
        });

        Puertasboton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Puertas();
            }
        });

    }

    private static void Hoguera() {
        LimpiarVentana(limpiar);
        if (hoguera == true && altar == false) {
            CrearVentana("src/main/resources/Imagenes/MazmorraPrincipalHogueraApagada.png");
        }
        if (hoguera == false && altar == false) {
            CrearVentana("src/main/resources/Imagenes/MazmorraPrincipal.png");

        }

        JPanel fondo = new JPanel();
        fondo.setBounds(100, 80, 870, 480);
        fondo.setBackground(FondoPanel);
        fondo.setBorder(borde1);
        fondo.setLayout(null);
        Principal.add(fondo);

        JLabel VidaActualtexto = new JLabel("PH: ");
        VidaActualtexto.setBounds(100, 80, 100, 30);
        VidaActualtexto.setForeground(amarillo);
        VidaActualtexto.setFont(verdana(30));
        fondo.add(VidaActualtexto);

        JLabel VidaActualNumero = new JLabel(String.valueOf(personaje.getVidaAct()));
        VidaActualNumero.setBounds(160, 80, 100, 30);
        VidaActualNumero.setForeground(amarillo);
        VidaActualNumero.setFont(verdana(30));
        fondo.add(VidaActualNumero);


        int porcentajevida = personaje.PorcentajeVida();
        JProgressBar BarraVida = new JProgressBar();
        BarraVida.setBounds(100, 130, 680, 40);
        BarraVida.setValue(porcentajevida);
        if (porcentajevida > 75) {
            BarraVida.setForeground(VerdeVida);
        } else if (porcentajevida <= 25) {
            BarraVida.setForeground(RojoVida);
        } else {
            BarraVida.setForeground(AmarilloVida);
        }
        BarraVida.setBackground(FondoTextos);
        BarraVida.setBorder(borde1);
        fondo.add(BarraVida);


        JLabel PocionesTexto = new JLabel("Pociones:");
        PocionesTexto.setBounds(100, 200, 200, 30);
        PocionesTexto.setFont(verdana(30));
        PocionesTexto.setForeground(amarillo);
        fondo.add(PocionesTexto);

        JLabel PocionesNumero = new JLabel(String.valueOf(personaje.Npotis()));
        PocionesNumero.setBounds(250, 200, 200, 30);
        PocionesNumero.setFont(verdana(30));
        PocionesNumero.setForeground(amarillo);
        fondo.add(PocionesNumero);

        JButton Descansar = new JButton("Descansar");
        Descansar.setBounds(300, 300, 300, 60);
        Descansar.setFont(verdana(40));
        Descansar.setBackground(amarillo);
        Descansar.setForeground(Negro);
        fondo.add(Descansar);

        JButton atras = new JButton();
        atras.setBounds(40, 400, 60, 40);
        atras.setIcon(Reescalado(50, 30, "src/main/resources/Imagenes/flecha.png"));
        atras.setBackground(amarillo);
        fondo.add(atras);

        atras.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                HabitacionPrincipal();
            }
        });

        Descansar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (hoguera == false) {
                    personaje.Descansar();
                    hoguera = true;
                    HabitacionPrincipal();
                } else {
                    Principal.repaint();
                }
            }
        });


    }

    private static void Altar(){
        LimpiarVentana(limpiar);
        if (hoguera == true && altar == false) {
            CrearVentana("src/main/resources/Imagenes/MazmorraPrincipalHogueraApagada.png");
        }
        if (hoguera == false && altar == false) {
            CrearVentana("src/main/resources/Imagenes/MazmorraPrincipal.png");
        }

        JPanel fondo = new JPanel();
        fondo.setBounds(300, 80, 500, 400);
        fondo.setBackground(FondoPanel);
        fondo.setBorder(borde1);
        fondo.setLayout(null);
        Principal.add(fondo);

        JLabel puntosMejoraTexto = new JLabel("Puntos de mejora:");
        puntosMejoraTexto.setBounds(90,60,300,30);
        puntosMejoraTexto.setFont(verdana(30));
        puntosMejoraTexto.setForeground(amarillo);
        fondo.add(puntosMejoraTexto);

        JLabel puntosMejoraNumero = new JLabel(String.valueOf(personaje.Npuntosmejora()));
        puntosMejoraNumero.setBounds(380,60,50,30);
        puntosMejoraNumero.setFont(verdana(30));
        puntosMejoraNumero.setForeground(amarillo);
        fondo.add(puntosMejoraNumero);

        JLabel vidaMaxTexto = new JLabel("Vida Maxima: ");
        vidaMaxTexto.setBounds(180,120,300,20);
        vidaMaxTexto.setFont(verdana(20));
        vidaMaxTexto.setForeground(amarillo);
        fondo.add(vidaMaxTexto);

        JLabel vidaMaxNumero = new JLabel(String.valueOf(personaje.getVidaMax()));
        vidaMaxNumero.setBounds(325,120,300,20);
        vidaMaxNumero.setFont(verdana(20));
        vidaMaxNumero.setForeground(amarillo);
        fondo.add(vidaMaxNumero);

        JButton vidaMaxBoton = new JButton("+");
        vidaMaxBoton.setBounds(130,120,20,20);
        vidaMaxBoton.setBackground(FondoPanel);
        vidaMaxBoton.setBorder(borde1);
        vidaMaxBoton.setForeground(amarillo);
        vidaMaxBoton.setFont(verdana(30));
        vidaMaxBoton.setOpaque(true);
        fondo.add(vidaMaxBoton);

        JLabel fuerzaTexto = new JLabel("Fuerza: ");
        fuerzaTexto.setBounds(180,160,300,20);
        fuerzaTexto.setFont(verdana(20));
        fuerzaTexto.setForeground(amarillo);
        fondo.add(fuerzaTexto);

        JLabel fuerzaNumero = new JLabel(String.valueOf(personaje.getFuerza()));
        fuerzaNumero.setBounds(260,160,300,20);
        fuerzaNumero.setFont(verdana(20));
        fuerzaNumero.setForeground(amarillo);
        fondo.add(fuerzaNumero);

        JButton fuerzaBoton = new JButton("+");
        fuerzaBoton.setBounds(130,160,20,20);
        fuerzaBoton.setBackground(FondoPanel);
        fuerzaBoton.setBorder(borde1);
        fuerzaBoton.setForeground(amarillo);
        fuerzaBoton.setFont(verdana(30));
        fuerzaBoton.setOpaque(true);
        fondo.add(fuerzaBoton);

        JLabel resistenciaTexto = new JLabel("Resistencia: ");
        resistenciaTexto.setBounds(180,200,300,20);
        resistenciaTexto.setFont(verdana(20));
        resistenciaTexto.setForeground(amarillo);
        fondo.add(resistenciaTexto);

        JLabel resistenciaNumero = new JLabel(String.valueOf(personaje.getResistencia()));
        resistenciaNumero.setBounds(310,200,300,20);
        resistenciaNumero.setFont(verdana(20));
        resistenciaNumero.setForeground(amarillo);
        fondo.add(resistenciaNumero);

        JButton resistenciaBoton = new JButton("+");
        resistenciaBoton.setBounds(130,200,20,20);
        resistenciaBoton.setBackground(FondoPanel);
        resistenciaBoton.setBorder(borde1);
        resistenciaBoton.setForeground(amarillo);
        resistenciaBoton.setFont(verdana(30));
        resistenciaBoton.setOpaque(true);
        fondo.add(resistenciaBoton);

        JLabel criticoTexto = new JLabel("Critico: ");
        criticoTexto.setBounds(180,240,300,20);
        criticoTexto.setFont(verdana(20));
        criticoTexto.setForeground(amarillo);
        fondo.add(criticoTexto);

        JLabel criticoNumero = new JLabel(String.valueOf(personaje.getCritico()));
        criticoNumero.setBounds(260,240,300,20);
        criticoNumero.setFont(verdana(20));
        criticoNumero.setForeground(amarillo);
        fondo.add(criticoNumero);

        JButton criticoBoton = new JButton("+");
        criticoBoton.setBounds(130,240,20,20);
        criticoBoton.setBackground(FondoPanel);
        criticoBoton.setBorder(borde1);
        criticoBoton.setForeground(amarillo);
        criticoBoton.setFont(verdana(30));
        criticoBoton.setOpaque(true);
        fondo.add(criticoBoton);

        JButton atras = new JButton();
        atras.setBounds(20,350,40,30);
        atras.setBackground(amarillo);
        atras.setIcon(Reescalado(40,30,"src/main/resources/Imagenes/flecha.png"));
        fondo.add(atras);

        vidaMaxBoton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                personaje.SubirVidamaxima();
                Altar();
            }
        });

        fuerzaBoton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                personaje.SubirFuerza();
                Altar();
            }
        });

        resistenciaBoton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                personaje.SubirResistencia();
                Altar();
            }
        });

        criticoBoton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                personaje.SubirCritico();
                Altar();
            }
        });

        atras.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                HabitacionPrincipal();
            }
        });









    }

    private static void Puertas(){
        CrearVentana("src/main/resources/Imagenes/3puertas.png");

        if(visto_puertas){
            JButton puertaGallina = new JButton();
            puertaGallina.setBounds(70, 170, 220, 390);
            puertaGallina.setBackground(Transparente);
            puertaGallina.setBorder(bordetransparente(0));
            puertaGallina.setOpaque(false);
            puertaGallina.setContentAreaFilled(false);
            Principal.add(puertaGallina);

            JButton puertaLeon = new JButton();
            puertaLeon.setBounds(405, 170, 235, 390);
            puertaLeon.setBackground(Transparente);
            puertaLeon.setBorder(bordetransparente(0));
            puertaLeon.setContentAreaFilled(false);
            puertaLeon.setOpaque(false);
            Principal.add(puertaLeon);

            JButton puertaDragon = new JButton();
            puertaDragon.setBounds(745, 170, 220, 390);
            puertaDragon.setBackground(Transparente);
            puertaDragon.setBorder(bordetransparente(0));
            puertaDragon.setOpaque(false);
            puertaDragon.setContentAreaFilled(false);
            Principal.add(puertaDragon);

            JButton volver = new JButton("Volver");
            volver.setBounds(440, 600, 150, 30);
            volver.setBackground(FondoPanel);
            volver.setBorder(borde1);
            volver.setForeground(amarillo);
            volver.setFont(verdana(30));
            volver.setOpaque(true);
            volver.setContentAreaFilled(false);
            Principal.add(volver);

            volver.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    HabitacionPrincipal();
                }
            });

            puertaGallina.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {

                }
            });

            puertaLeon.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {

                }
            });

            puertaDragon.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {

                }
            });


        }else {
            String Texto =
                    "Detrás de estas puertas se encuentran los desafios que tienes que afrontar," +
                            "cada puerta es un nivel de desafio, si selecionas la puertamas facil, será sencillo ganar, " +
                            "pero también conseguirás menos recompensas, selecciona con cabeza.";
            JTextArea Puertas = new JTextArea(Texto);
            Puertas.setBounds(100, 100, 880, 100);
            Puertas.setForeground(amarillo);
            Puertas.setBackground(FondoTextos);
            Puertas.setFont(verdana(20));
            Puertas.setBorder(borde1);
            Puertas.setMargin(new Insets(10,20,10,10));
            Puertas.setLineWrap(true);
            Puertas.setEditable(false);
            Puertas.setWrapStyleWord(true);
            Principal.add(Puertas);

            JButton siguiente = new JButton("siguiente");
            siguiente.setBounds(880, 205, 100, 20);
            siguiente.setBackground(amarillo);
            Principal.add(siguiente);

            siguiente.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    visto_puertas = true;
                    Puertas();
                }
            });


        }

    }


    // // // // // // // // //
    // Metodos Adicionales //
    // // // // // // // //

    //Numero de personajes
    private static int Npersonajes() {
        int Npj = 0;
        try (Connection con = DriverManager.getConnection(URLfinal)) {
            String sql = "SELECT COUNT(*) FROM personajes where IDusuario=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1, jugador.getID());
            ResultSet re = pre.executeQuery();
            if (re.next()) {
                Npj = re.getInt("COUNT(*)");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Npj;
    }

    private static void Cargarpartidaenlasvariables(PartidaGuardada partida) {
        if (partida.vistoTextoPrincipio() == 1) {
            visto_Texto_Principio = true;
        } else {
            visto_Texto_Principio = false;
        }
        if (partida.VistoTextoAltar() == 1) {
            visto_Texto_altar = true;
        } else {
            visto_Texto_altar = false;
        }
        if (partida.VistoTextoHoguera() == 1) {
            visto_Texto_Hoguera = true;
        } else {
            visto_Texto_Hoguera = false;
        }
        if (partida.VistoPuertas() == 1) {
            visto_puertas = true;
        } else {
            visto_puertas = false;
        }
        if (partida.Hoguera() == 1) {
            hoguera = true;
        } else {
            hoguera = false;
        }
        if (partida.Quimera() == 1) {
            quimera = true;
        } else {
            quimera = false;
        }
        if (partida.Altar() == 1) {
            altar = true;
        } else {
            altar = false;
        }
        cont = partida.ContadorComabates();
    }

    private static PartidaGuardada PartidaEspecifica(Personaje ayuda) {
        PartidaGuardada aux = null;
        for (PartidaGuardada partida : partidas) {
            if (partida.IDpersonaje() == ayuda.getID()) {
                aux = partida;
            }
        }
        return aux;
    }


    // Metodos SQL //////////////////////////////////////////////////////////////////////////
    //Carga los personajes desde el servidor
    private static void CargarPersonajesJugadorSQL() {
        ArrayList<Personaje> respuesta = new ArrayList<Personaje>();
        try (Connection con = DriverManager.getConnection(URLfinal)) {
            String sql = "SELECT * " +
                    "FROM personajes " +
                    "WHERE IDusuario=? ;";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1, jugador.getID());
            ResultSet rs = pre.executeQuery();
            int ayuda = 0;
            while (rs.next()) {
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
        } catch (SQLException e) {
            e.printStackTrace();
        }
        personajes = respuesta;
    }
    //Carga las partidas desde el servidor
    private static void CargarPartidasJugadorSQL() {
        try (Connection con = DriverManager.getConnection(URLfinal)) {
            partidas.clear();
            String sql = "SELECT * From partidasguardadas pg " +
                    "join personajes pj on pg.IDpersonaje = pj.IdPersonaje " +
                    "where IDusuario = ?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1, jugador.getID());
            ResultSet rs = pre.executeQuery();
            while (rs.next()) {
                partidas.add(new PartidaGuardada(
                        rs.getInt("IDpersonaje"),
                        rs.getInt("ContadorCombates"),
                        rs.getInt("Visto_Texto_principio"),
                        rs.getInt("Visto_Texto_Altar"),
                        rs.getInt("Visto_Texto_Hoguera"),
                        rs.getInt("Hoguera"),
                        rs.getInt("Quimera"),
                        rs.getInt("Visto_Puertas"),
                        rs.getInt("Altar")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Guardar las partidas en el servidor
    private static void GuardarPartidasJugadorSQL() {
        hoguera = false;                      //bloquea el uso de la hoguera
        altar = false;                        //bloquea el uso del altar
        quimera = false;                      //texto de la puerta de la quimera
        //Contador de las salas pasada
        int VistoTextoPrincipio = 0;
        int VistoTextoAltar = 0;
        int VistoTextoHoguera = 0;
        int VistoPuertas = 0;
        int Hoguera = 0;
        int Altar = 0;
        int Quimera = 0;
        int cont = 0;

        if (visto_Texto_Principio) {
            VistoTextoPrincipio = 1;
        }
        if (visto_Texto_altar) {
            VistoTextoAltar = 1;
        }
        if (visto_Texto_Hoguera) {
            VistoTextoHoguera = 1;
        }
        if (visto_puertas) {
            VistoPuertas = 1;
            if (hoguera) {
                Hoguera = 1;
            }
            if (altar) {
                Altar = 1;
            }
            if (quimera) {
                Quimera = 1;
            }

            try (Connection con = DriverManager.getConnection(URLfinal)) {
                String sql = "UPDATE partidasguardadas set " +
                        " ContadorCombates=?, " +
                        " Visto_Texto_principio=?, " +
                        " Visto_Texto_Altar=?, " +
                        " Visto_Texto_Hoguera=?, " +
                        " Hoguera=?, " +
                        " Quimera=?, " +
                        " Visto_Puertas=?, " +
                        " Altar=? " +
                        " WHERE IDpersonaje=?;";
                PreparedStatement pre = con.prepareStatement(sql);
                pre.setInt(1, cont);
                pre.setInt(2, VistoTextoPrincipio);
                pre.setInt(3, VistoTextoAltar);
                pre.setInt(4, VistoTextoHoguera);
                pre.setInt(5, Hoguera);
                pre.setInt(6, Quimera);
                pre.setInt(7, VistoPuertas);
                pre.setInt(8, Altar);
                pre.setInt(9, personaje.getID());
                pre.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    //----------------------------------------------------------------
    //Eliminar personaje
    private static void BorrarPersonajeSQL ( int Npersonaje){
        try (Connection con = DriverManager.getConnection(URLfinal)) {
            PreparedStatement pre = con.prepareStatement("DELETE FROM personajes WHERE IDpersonaje=?");
            pre.setInt(1, personajes.get(Npersonaje).getID());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Subir personaje
    private static void SubirPersonajeSQL (Personaje p1){
        try (Connection con = DriverManager.getConnection(URLfinal)) {
            String sql = "INSERT INTO personajes (IDusuario,Nombre,Clase,Vida,Fuerza,Resistencia,Critico,EspadaEquipada,EscudoEquipado) VALUES (?,?,?,?,?,?,?,?,?)";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1, jugador.getID());
            pre.setString(2, p1.getNombre());
            pre.setString(3, p1.getClase());
            pre.setInt(4, p1.getVida());
            pre.setInt(5, p1.getFuerza());
            pre.setInt(6, p1.getResistencia());
            pre.setInt(7, p1.getCritico());
            pre.setInt(8, p1.getArma().getIDarma());
            pre.setInt(9, p1.getEscudo().getIDescudo());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Actualiz las armas del personaje en la base de datos
    private static void ActualizarPersonajeBaseDatos (Personaje p1){
        try (Connection con = DriverManager.getConnection(URLfinal)) {
            if (ExistePersonaje()) {
                String sql = "UPDATE personajes SET Vida=?, Fuerza=?, Resistencia=?, Critico=? ,EspadaEquipada=?, EscudoEquipado=?, Experiencia=?, PuntosMejora=?, PuntosParaNivel=? WHERE IDpersonaje=?";
                PreparedStatement pre = con.prepareStatement(sql);
                pre.setInt(1, p1.getVida());
                pre.setInt(2, p1.getFuerza());
                pre.setInt(3, p1.getResistencia());
                pre.setInt(4, p1.getCritico());
                pre.setInt(5, p1.getArma().getIDarma());
                pre.setInt(6, p1.getEscudo().getIDescudo());
                pre.setInt(7, p1.PreguntarExperiencia());
                pre.setInt(8, p1.PreguntarPuntosdemejora());
                pre.setInt(9, p1.Preguntarpuntosparasubirnivel());
                pre.setInt(10, p1.getID());
                pre.executeUpdate();
            } else {
                System.out.println("No existe el personaje");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Metodo par comprobar si existe un personaje
    public static boolean ExistePersonaje () {
        boolean encontrado = false;
        try (Connection con = DriverManager.getConnection(URLfinal)) {
            String sql = "SELECT * FROM personajes where IdPersonaje=? and IDusuario=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1, personaje.getID());
            pre.setInt(2, jugador.getID());
            ResultSet re = pre.executeQuery();
            if (re.next()) {
                encontrado = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return encontrado;
    }
    //Fin metodos SQL /////////////////////////////////////////////////////////////////////


    //Metodos para JSON /////////////////////////////////////////////////////////////////
    //Escribir objeto
    private static void GuardarPersonajesJSON () {
        //Ayudas
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        //Conectar con el archivo
        try (FileWriter fw = new FileWriter(rutapersonajes)) {
            String json = gson.toJson(personajes);
            fw.write(json);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //Leer Json
    private static void LeerPersonajesJSON () {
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
    private static void GuardarUsuarioAnterior (Usuario usuario){
        //Ayudas
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        //Conectar con el archivo
        try (FileWriter fw = new FileWriter(rutausuarioanterior)) {
            String json = gson.toJson(usuario);
            fw.write(json);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //Cargar el usuario anterior Json
    private static void CargarUsuarioAnterior () {
        //Leer archivo
        try (FileReader fr = new FileReader(rutausuarioanterior)) {
            Gson gson = new Gson();
            jugadoranterior = gson.fromJson(fr, Usuario.class);
        } catch (Exception e) {
            //si el archivo no existe dará error pero no quiero que salga
        }
    }
    //comprobar que el ultimo usuario es el mismo
    private static boolean ComprobarUsuarioAnterior (String Nombre, String contrasena){
        boolean respuesta = false;
        if (jugadoranterior.getUsuario() != null) {
            if (jugadoranterior.getUsuario().equals(Nombre) && jugadoranterior.getContrasena().equals(contrasena)) {
                respuesta = true;
            }
        }
        return respuesta;
    }
    //-----------------------------------------------------------------------------------------
    //Guardar partidas
    private static void GuardarPartidasJson () {
        //Ayudas
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        //Conectar con el archivo
        try (FileWriter fw = new FileWriter(rutapartidas)) {
            String json = gson.toJson(partidas);
            fw.write(json);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //Cargar partidas
    private static void CargarPartidasJson () {
        //Leer archivo
        try (FileReader fr = new FileReader(rutapartidas)) {
            Gson gson = new Gson();
            Type LISTA = new TypeToken<ArrayList<PartidaGuardada>>() {
            }.getType();
            partidas = gson.fromJson(fr, LISTA);
        } catch (Exception e) {
            //Si el archivo de partidas no existe saltara erro pero no quiero mostar nada
        }
    }
    //Fin metodos JSon //////////////////////////////////////////////////////////////////


    //Metodo para buscar un arma y escudo // ///////////////////
    private static Arma BuscarArma ( int IDarma){
        Arma arma = null;
        try (Connection con = DriverManager.getConnection(URLfinal);) {
            String sql = "SELECT * FROM armas WHERE IDarma=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1, IDarma);
            ResultSet re = pre.executeQuery();
            if (re.next()) {
                arma = new Arma(
                        re.getInt("IDarma"),
                        re.getString("Nombre"),
                        re.getInt("Fuerza"),
                        re.getInt("Critico"),
                        re.getInt("Experiencia")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return arma;
    }         //
    private static Escudo BuscarEscudo ( int IDescudo){
        Escudo escudo = null;
        try (Connection con = DriverManager.getConnection(URLfinal);) {
            String sql = "SELECT * FROM escudos WHERE IDescudo=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1, IDescudo);
            ResultSet re = pre.executeQuery();
            if (re.next()) {
                escudo = new Escudo(
                        re.getInt("IDescudo"),
                        re.getString("Nombre"),
                        re.getInt("Defensa"),
                        re.getInt("Experiencia")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return escudo;
    }    //
    //Finde metodos de buscar armas  y escudo especificas // ///

    //Metodo para buscar usuario
    private static boolean BuscarUsuario (String Usuario){
        boolean encontrado = false;
        try (Connection con = DriverManager.getConnection(URLfinal)) {
            PreparedStatement pre = con.prepareStatement("SELECT * FROM usuarios WHERE Usuario=?");
            pre.setString(1, Usuario);
            ResultSet re = pre.executeQuery();
            if (re.next()) {
                encontrado = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return encontrado;
    }

    //Arma aleatoria
    public static Arma ArmaAleatoria ( int nivel){
        Arma arma = null;
        try (Connection con = DriverManager.getConnection(URLfinal)) {
            String sql = "SELECT count(*) FROM armas WHERE Nivel<=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1, nivel);
            ResultSet re = pre.executeQuery();
            int Nespadas = 1;
            if (re.next()) {
                Nespadas = re.getInt("count(*)");
            }
            Random r = new Random();
            int aleatorio = r.nextInt(Nespadas) + 1;
            String sql2 = "SELECT * FROM armas WHERE Nivel<=?";
            PreparedStatement pre2 = con.prepareStatement(sql2);
            pre2.setInt(1, nivel);
            ResultSet re2 = pre2.executeQuery();
            int contador = 0;
            while (re2.next()) {
                contador++;
                if (contador == aleatorio) {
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

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return arma;
    }

    //Escudo aleatorio
    public static Escudo EscudoAleatorio ( int nivel){
        Escudo escudo = null;
        try (Connection con = DriverManager.getConnection(URLfinal);) {
            String sql = "SELECT count(*) FROM escudos WHERE Nivel<=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1, nivel);
            ResultSet re = pre.executeQuery();
            int Nescudos = 0;
            if (re.next()) {
                Nescudos = re.getInt("count(*)");
            }
            Random r = new Random();
            int aleatorio = r.nextInt(Nescudos) + 1;
            String sql2 = "SELECT * FROM escudos WHERE Nivel<=?";
            PreparedStatement pre2 = con.prepareStatement(sql2);
            pre2.setInt(1, nivel);
            ResultSet re2 = pre2.executeQuery();
            int contador = 0;
            while (re2.next()) {
                contador++;
                if (contador == aleatorio) {
                    escudo = new Escudo(
                            re2.getInt("IDescudo"),
                            re2.getString("Nombre"),
                            re2.getInt("Defensa"),
                            re2.getInt("Experiencia")
                    );
                    break;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return escudo;
    }

}