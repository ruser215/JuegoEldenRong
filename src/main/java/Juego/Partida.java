package Juego;
import Juego.Clases.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Partida {
    //Guardar el usuario registrado
    private static Usuario jugador = new Usuario();
    private static boolean registrado = false;
    //Personaje precreado
    private static Personaje P1 = new Personaje();
    private static int IDpj = 0;
    private static Integer[] IDpersonajes = new Integer[3];
    private static Personaje[] personajes = new Personaje[3];
    //variables de la partida
    private static boolean visto_Texto_Principio = false;        //Texto del inicio
    private static boolean visto_Texto_altar = false;            //texto del altar
    private static boolean visto_Texto_Hoguera = false;          //Texto de la hoguera
    private static boolean bloqueo = false;                      //bloqueo de el altar y de la hoguera
    private static boolean quimera = false;                      //texto de la puerta de la quimera
    private static boolean visto_puertas = false;                //texto de las puertas
    private static int cont = 0;                                 //Contador de las salas pasadas

    //Datos para connectarse a base de datos
    private static final String URLCasa = "jdbc:mysql://192.168.1.92:3306/eldenrong";
    private static final String URLinsti= "jdbc:mysql://92.185.178.209:3306/eldenrong";
    private static String URLfinal = URLCasa;
    private static final String USER = "juego";
    private static final String PASSWORD = "juegojuego";

    //Metodo como menu principal
    private static void Menu(Personaje p1){
        Scanner sc = new Scanner(System.in);
        Titulo();
        if (visto_Texto_Principio==false) {
            System.out.println("""
                    El aire pesado y cargado de misterio envuelve al protagonista mientras despierta en una sala de 
                    imponente arquitectura gótica medieval. Altas columnas de piedra oscura, adornadas con intrincados 
                    relieves, se elevan hacia un techo abovedado que apenas deja filtrar un tenue resplandor. 
                    Frente a él se alzan tres puertas, cada una distinta en su diseño, como si fueran portales a destinos 
                    desconocidos.
                    
                    A su izquierda, un altar de aspecto antiguo emite un resplandor rojizo, grabados misteriosos parecen 
                    contar historias olvidadas por el tiempo. A su derecha, una hoguera parpadea suavemente, su calor 
                    es reconfortante, pero su chisporroteo sugiere que guarda secretos. El silencio de la sala solo es 
                    interrumpido por un lejano y ominoso susurro, como si el lugar mismo lo invitara a tomar su primera 
                    decisión.
                    """);
        }
        visto_Texto_Principio = true;
        System.out.println("En ese mismo momento en tu mente escuchas un susurro");
        while (p1.getVida()!=0){
           System.out.println("- Que quieres hacer?");
           System.out.println();
           System.out.println("1- Acercarse a las puertas (Puertas terminadas = "+cont+")");
           System.out.println("2- Acercarse al altar");
           System.out.println("3- Acercarse a la fogata");
           System.out.println("4- Inventario");
           System.out.println("5- Salir del juego y guardar");
           System.out.println();
           int opcion = sc.nextInt();
           sc.nextLine();
           switch (opcion) {
               case 1:
                   Partida.Selecion_Combate(p1);break;
               case 2:if (bloqueo==false){
                   Partida.Altar(p1);
                    }else {
                   System.out.println("Esta opcion está bloqueada, primero, ve a las puertas");
                    };break;
               case 3:if (bloqueo==false){
                   Partida.Hoguera(p1);break;
                    }else{
                   System.out.println("Esta opcion está bloqueada, primero, ve a las puertas");
                    }break;
               case 4: Menuinventario(p1);break;
               case 5:
                   System.out.println("Hasta pronto");
                   ActualizarPersonajeBaseDatos(P1);
                   GuardarPartida();
                   Subirinventario(P1);
                   ReiniciarVariables();
                   MenuPrincipal();
                   break;
               default: System.out.println("Opcion no encontrada");break;
           }
       }
    }

    //metodo para Comprobar Conexion
    public static boolean ComprobarConexion(){
        boolean resultado = false;
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD);){
            if(con.isValid(5)){
                resultado = true;
            }else{
                resultado = false;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return resultado;
    }

    //Metodo para cambiar entre local e intituto
    public static void Local_Intituto(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Cambio de conexion");
        System.out.println("1-Local");
        System.out.println("2-Online");
        switch (sc.nextInt()){
            case 1:
                URLfinal = URLCasa;
                System.out.println("Se ha cambiado a conexion local de conexion a local");
                break;
            case 2:
                URLfinal = URLinsti;
                System.out.println("Se ha cambiado a conexion local de conexion a remota");
                break;
            default:
                System.out.println("Opcion no encontrada");
        }
    }

    //metodo del menu principal
    private static void MenuPrincipal(){
        do {
            Scanner sc = new Scanner(System.in);
            System.out.println("Bienvenido a Eldenrong! primeramente registrese o inicie sesion");
            System.out.println("1-Inicio de Sesion");
            System.out.println("2-Registrarse");
            switch (sc.nextInt()) {
                case 1:
                    IniciarSesion();
                    break;
                case 2:
                    RegistrarUsuario();
                    break;
                default:
                    System.out.println("Opcion no encontrada");
            }
        }while(registrado==false);
    }

    //Metodo para crear usuario
    private static boolean RegistrarUsuario(){
        Scanner sc = new Scanner(System.in);
        boolean registrado = false;
        try(Connection con = DriverManager.getConnection(URLfinal, USER, PASSWORD);){
            boolean reintentar = true;
            int cont=0;
            do{
                while(cont<0) {
                    System.out.println("Escriba el nombre de usuario");
                    String usuario = sc.nextLine();
                    if (BuscarUsuario(usuario)) {
                        System.out.println("El usuario ya existe");
                        System.out.println("Desea reintentar? (S/N)");
                        char respuesta = sc.nextLine().charAt(0);
                        if (respuesta == 's' || respuesta == 'S') {
                            reintentar = true;
                        } else if (respuesta == 'n' || respuesta == 'N') {
                            reintentar = false;
                        } else {
                            System.out.println("Opcion no valida");
                        }
                    } else {
                        String Nombre;
                        String Apellido1;
                        String Apellidos2;
                        String Contrasena1;
                        System.out.println("Introduce tu nombre");
                        Nombre = sc.nextLine();
                        System.out.println("Introduce tu primer apellido");
                        Apellido1 = sc.nextLine();
                        System.out.println("Introduce tu segundo apellido");
                        Apellidos2 = sc.nextLine();
                        boolean iguales = false;
                        do {
                            System.out.println("Introduce la contraseña");
                            Contrasena1 = sc.nextLine();
                            System.out.println("Repite la contraseña");
                            String Contrasena2 = sc.nextLine();
                            if (Contrasena1.equals(Contrasena2)) {
                                iguales = true;
                            } else {
                                System.out.println("La contraseña no coincide, intente nuevamente");
                            }
                        } while (iguales = false);
                        System.out.println("Quieres confirmar estos datos? (S/N)");
                        cont++;
                        System.out.println("Usuario: " + usuario + "\nNombre: " + Nombre + "\nApellido1: " + Apellido1 + "\nApellido2: " + Apellidos2);
                        String respuesta = sc.nextLine();
                        if (respuesta.equals("s") || respuesta.equals("S")) {
                            reintentar = true;
                        } else if (respuesta.equals("n") || respuesta.equals("N")) {
                            reintentar = false;
                        } else {
                            System.out.println("Opcion no valida");
                        }
                        PreparedStatement pre = con.prepareStatement("INSERT INTO usuarios (Usuario,Nombre,Apellido1,Apellido2,Clave) values (?,?,?,?,?)");
                        pre.setString(1, usuario);
                        pre.setString(2, Nombre);
                        pre.setString(3, Apellido1);
                        pre.setString(4, Apellidos2);
                        pre.setString(5, Contrasena1);
                        pre.executeUpdate();
                        System.out.println("Usuario registrado correctamente");
                        registrado = true;
                        reintentar = false;
                    }
                }
            }while(reintentar==true);
        }catch (SQLException e){
            e.printStackTrace();
        }
        return registrado;
    }

    //Metodo para buscar usuario
    private static boolean BuscarUsuario(String Usuario){
        boolean encontrado = false;
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)){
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

    //Metodo para iniciar sesion
    private static void IniciarSesion(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Usuario");
        String Usuario = sc.nextLine();
        System.out.println("Contrase\u00f1a");
        String Contrasena = sc.nextLine();
        if (BuscarUsuario(Usuario)) {
            try (Connection con = DriverManager.getConnection(URLfinal, USER, PASSWORD);) {
                String sql = "SELECT * FROM usuarios WHERE Usuario=?";
                PreparedStatement pre = con.prepareStatement(sql);
                pre.setString(1, Usuario);
                ResultSet re = pre.executeQuery();
                if (re.next()) {
                    if (re.getString("Clave").equals(Contrasena)) {
                        System.out.println("Bienvenido " + re.getString("Usuario"));
                        jugador = new Usuario(re.getInt("IDusuario"), re.getString("Usuario"));
                        registrado = true;
                    } else {
                        System.out.println("Contrase\u00f1a incorrecta");
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Este usuario no existe");
        }
        MenuPersonaje(registrado);
    }

    //Metodo para Seleccionar o crearpersonaje
    private static void MenuPersonaje(boolean registrado){
        if(registrado==true) {
            if (Npersonajes() == 0) {
                CeroPersonajes();
            } else if (Npersonajes() == 3) {
                TresPersonajes();
            } else {
                UnPersonaje();
            }
        }
    }

    //Numero de personajes
    private static int Npersonajes(){
        int Npj = 0;
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)){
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

    //Subir personaje
    private static void SubirPersonaje(Personaje p1){
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)){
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
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)){
            if(ExistePersonaje(IDpj,jugador.getID())){
                String sql = "UPDATE personajes SET Vida=?, Fuerza=?, Resistencia=?, Critico=? ,EspadaEquipada=?, EscudoEquipado=?, Experiencia=?, PuntosMejora=?, PuntosParaNivel=? WHERE IDpersonaje=?";
                PreparedStatement pre = con.prepareStatement(sql);
                pre.setInt(1,p1.getVida());
                pre.setInt(2,p1.getFuerza());
                pre.setInt(3,p1.getResistencia());
                pre.setInt(4,p1.getCritico());
                pre.setInt(5,p1.getArma().getIDarma());
                pre.setInt(6,p1.getEscudo().getIDescudo());
                pre.setInt(7,IDpj);
                pre.setInt(8,p1.PreguntarExperiencia());
                pre.setInt(9,p1.PreguntarPuntosdemejora());
                pre.setInt(10,p1.Preguntarpuntosparasubirnivel());
                pre.executeUpdate();
            }else{
                System.out.println("No existe el personaje");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    //Reiniciar variables
    private static void ReiniciarVariables(){
        //Guardar el usuario registrado
        jugador = new Usuario();
        registrado = false;
        //Personaje precreado
        P1 = new Personaje();
        IDpj = 0;
        IDpersonajes = new Integer[3];
        personajes = new Personaje[3];
        //variables de la partida
        visto_Texto_Principio = false;        //Texto del inicio
        visto_Texto_altar = false;            //texto del altar
        visto_Texto_Hoguera = false;          //Texto de la hoguera
        bloqueo = false;                      //bloqueo de el altar y de la hoguera
        quimera = false;                      //texto de la puerta de la quimera
        visto_puertas = false;                //texto de las puertas
        cont = 0;
    }

    //Metodo par comprobar si existe un personaje
    public static boolean ExistePersonaje(int IDpj, int IDusuario){
        boolean encontrado = false;
            try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)){
                String sql = "SELECT * FROM personajes where IdPersonaje=? and IDusuario=?";
                PreparedStatement pre = con.prepareStatement(sql);
                pre.setInt(1,IDpj);
                pre.setInt(2,IDusuario);
                ResultSet re = pre.executeQuery();
                if(re.next()){
                    encontrado = true;
                }
            }catch (SQLException e){
                e.printStackTrace();
            }
        return encontrado;
    }

    //Opciones seguncantidad de personajes del jugador
    private static void CeroPersonajes(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Selecciona un opcion");
        System.out.println("1-Crear personaje");
        System.out.println("2-Cambiar Cuenta");
        int seleccion = sc.nextInt();
        sc.nextLine();
        switch (seleccion) {
            case 1:
                Personaje.Crearpj(P1); //Crear personaje
                SubirPersonaje(P1);//Subir el personaje
                MenuPersonaje(registrado);
                break;
            case 2:
                MenuPrincipal();
                break;
            default:
                System.out.println("Opcion no valida");
        }
    }
    private static void UnPersonaje(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Selecciona un opcion");
        System.out.println("1-Crear personaje");
        System.out.println("2-Cargar personaje");
        System.out.println("3-Eliminar personaje");
        System.out.println("4-Cambiar Cuenta");
        int seleccion = sc.nextInt();
        sc.nextLine();
        switch (seleccion) {
            case 1:
                Personaje.Crearpj(P1); //crear personaje
                SubirPersonaje(P1); //subir el personaje
                MenuPersonaje(registrado);
                break;
            case 2:
                Partida.CargarPersonaje();//Cargar personaje
                Menu(P1); //iniciar la partida
                break;
            case 3:
                BorrarPersonaje(); //borrar perosnaje
                MenuPersonaje(registrado);//volver a selecionar las opciones
                break;
            case 4:
                MenuPrincipal();
                break;
            default:
                System.out.println("Opcion no valida");
        }
    }
    private static void TresPersonajes(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Selecciona un opcion");
        System.out.println("1-Cargar personaje");
        System.out.println("2-Eliminar personaje");
        System.out.println("3-Cambiar Cuenta");
        int seleccion = sc.nextInt();
        sc.nextLine();
        switch (seleccion) {
            case 1:
                Partida.CargarPersonaje();//Cargar personaje
                Menu(P1); //iniciar la partida
                break;
            case 2:
                BorrarPersonaje(); //borrar perosnaje
                MenuPersonaje(registrado);//volver a selecionar las opciones
                break;
            case 3:
                MenuPrincipal();
                break;
            default:
                System.out.println("Opcion no valida");
        }
    }
    //Opciones segun cantidad de personajes del jugador finalizado

    //Ver personajes
    private static void Verpersonajes(){
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)){
            String sql = "SELECT * FROM personajes WHERE IDusuario=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1,jugador.getID());
            ResultSet re = pre.executeQuery();
            int contador = 0;
            while(re.next()){
                IDpersonajes[contador] = re.getInt("IDpersonaje");
                personajes[contador] = new Personaje(
                        re.getString("Nombre"),
                        re.getString("Clase"),
                        re.getInt("Vida"),
                        re.getInt("Fuerza"),
                        re.getInt("Resistencia"),
                        re.getInt("Critico"),
                        BuscarEscudo(re.getInt("EscudoEquipado")),
                        BuscarArma(re.getInt("EspadaEquipada"))
                );
                personajes[contador].CargarExperiencia(
                        re.getInt("Experiencia"),
                        re.getInt("PuntosMejora"),
                        re.getInt("PuntosParaNivel"));
                contador++;
            }
            for(int i = 0; i<IDpersonajes.length; i++){
                if (IDpersonajes[i]==null || personajes[i]==null) {
                    System.out.println((i+1)+" - "+"[Hueco vacio]");
                }else{
                    System.out.println((i+1)+" - "+" Nombre: "+personajes[i].getNombre()+" Clase: "+personajes[i].getClase());
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    //Cargar personaje
    private static void CargarPersonaje(){
        Scanner sc = new Scanner(System.in);
        boolean aceptado = false;
        while(aceptado==false) {
            System.out.println("Selecciona el personaje");
            Verpersonajes();
            int personaje = sc.nextInt()-1;
            sc.nextLine();
            if (personajes[personaje] != null) {
                IDpj = IDpersonajes[personaje];
                P1 = personajes[personaje];
                DescargarInventario(P1);
                aceptado = true;
            }else{
                System.out.println("Error al seleccionar");
            }
        }
        CargarPartida();
        Menu(P1);
    }
    //Borrar personaje
    private static void BorrarPersonaje(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Selecciona el personaje que quieres borrar");
        Verpersonajes();
        int personaje = sc.nextInt();
        sc.nextLine();
        if (ExistePersonaje(IDpersonajes[personaje-1],jugador.getID())) {
            try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)){
                String sql = "DELETE FROM personajes WHERE IdPersonaje=?";
                PreparedStatement pre = con.prepareStatement(sql);
                pre.setInt(1,IDpersonajes[personaje-1]);
                pre.executeUpdate();
            }catch (SQLException e){
                e.printStackTrace();
            }
            for(int i = 0; i<IDpersonajes.length; i++){
                IDpersonajes[i] = null;
                personajes[i] = null;
            }
        }else{
            System.out.println("No existe el personaje");
        }
    }

    //Cargar partida
    private static void CargarPartida(){
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)){
            PreparedStatement pre = con.prepareStatement("SELECT * FROM partidasguardadas WHERE IDpersonaje=?");
            pre.setInt(1,IDpj);
            ResultSet re = pre.executeQuery();
            if(re.next()){
                cont = re.getInt("ContadorCombates");
                if(re.getInt("Visto_Texto_principio")==1){
                    visto_Texto_Principio = true;
                }
                if(re.getInt("Visto_Texto_Altar")==1){
                    visto_Texto_altar = true;
                }
                if(re.getInt("Visto_Texto_Hoguera")==1){
                    visto_Texto_Hoguera = true;
                }
                if(re.getInt("Bloqueo")==1){
                    bloqueo = true;
                }
                if(re.getInt("Quimera")==1){
                    quimera = true;
                }
                if(re.getInt("Visto_Puertas")==1){
                    visto_puertas = true;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    //Guardar Partida
    private static void GuardarPartida(){
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)){
            String sql = "UPDATE partidasguardadas SET ContadorCombates=?," +
                    "Visto_Texto_principio=?, Visto_Texto_Altar=?, Visto_Texto_Hoguera=?, " +
                    "Bloqueo=?, Quimera=?, Visto_Puertas=? WHERE IDpersonaje=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1,cont);
            pre.setInt(2,visto_Texto_Principio?1:0);
            pre.setInt(3,visto_Texto_altar?1:0);
            pre.setInt(4,visto_Texto_Hoguera?1:0);
            pre.setInt(5,bloqueo?1:0);
            pre.setInt(6,quimera?1:0);
            pre.setInt(7,visto_puertas?1:0);
            pre.setInt(8,IDpj);
            pre.executeUpdate();
        }catch (SQLException e){}
    }

    //Metodo para buscar arma especifica
    private static Arma BuscarArma(int IDarma) {
        Arma arma = null;
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD);){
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
    }

    //Metodo para buscar Escudo Especifico
    private static Escudo BuscarEscudo(int IDescudo){
        Escudo escudo = null;
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD);){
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
    }

    //Enemigo aleatorio
    public static Enemigo EnemigoAleatorio(int nivel){
        Enemigo enemigo = null;
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD);) {
            String sql = "SELECT count(*) FROM enemigos WHERE Nivel<=?";
            PreparedStatement pre = con.prepareStatement(sql);
            pre.setInt(1,nivel);
            ResultSet re = pre.executeQuery();
            int Nenemigo = 0;
            if(re.next()) {
                Nenemigo = re.getInt("count(*)");
            }
            Random r = new Random();
            int aleatorio = r.nextInt(Nenemigo)+1;
            String sql2 = "SELECT * FROM enemigos WHERE Nivel<=?";
            PreparedStatement pre2 = con.prepareStatement(sql2);
            pre2.setInt(1,nivel);
            ResultSet re2 = pre2.executeQuery();
            int contador = 0; //esto contara hasta llegar a la fila deseada
            while(re2.next()) {
                contador++;
                if(contador == aleatorio) {
                    enemigo = new Enemigo(
                            re2.getString("Nombre"),
                            re2.getInt("Vida"),
                            re2.getInt("Fuerza"),
                            re2.getInt("Resistencia"),
                            re2.getString("Descripcion"),
                            Partida.EscudoAleatorio(nivel),
                            Partida.ArmaAleatoria(nivel),
                            re2.getInt("Frecuencia"),
                            re2.getInt("Experiencia"));
                    break;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return enemigo;
    }
    //Escudo aleatorio
    public static Escudo EscudoAleatorio(int nivel){
        Escudo escudo = null;
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD);) {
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
    //Arma aleatoria
    public static Arma ArmaAleatoria(int nivel){
        Arma arma = null;
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)) {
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


    //Metodo para imprimir el titulo
    public static void Titulo(){
        Scanner sc = new Scanner(System.in);
        System.out.println("     ⠉⢻⣿⡟⠛⠛⠻⡇⣀⣀⣀⠀⠀⠀⣀⣀⣀⣀⡀⠀⢀⣀⣀⣀⣀⣀⢀⣀⣀⣀⠀⠀⣀⣀⡀⠀⠀⠀⣀⣀⣀⣀⠀⠀⣀⣀⣀⣀⣀⣀⣀⡀⠀⠀⣀⣀⡀⣠⣴⠶⠛⠛⠲⣶⠐    ");
        System.out.println("⠀      ⣿⠁⠀⠀⢀⠀⠀⣿⡇⠀⠀⠀⠘⣿⠀⠈⠙⢷⣦⠈⣿⠁⠈⡙⠀⠈⡿⣷⣄⠀⠀⡏⠀⠀⠀⠀⣿⡇⠀⢹⡇⠀⠀⢻⣿⠀⠀⢸⡿⣦⡀⠀⠘⡇⣰⣿⠁⠀⠀⠀⠀⠁⠀    ");
        System.out.println("       ⣿⠗⠒⠲⢿⠀⠀⣿⠀⠀⠀⠀⠀⣿⠀⠀⠀⢸⣿⠀⣿⠒⠒⡇⠀⠀⡇⠈⠻⣷⡄⡇⠀⠀⠀⠀⣿⡷⢶⣟⠁⠀⠀⢸⣿⠀⠀⢸⡇⠈⢿⣦⡀⡇⣿⣧⠀⠀⠀⠤⣤⣤⠤   ");
        System.out.println("      ⢀⣿⡄⠀⠀⠀⢀⣀⣿⣇⣀⣀⣞⣰⣿⣀⣀⣠⡾⢋⣠⣿⣄⣀⣠⠆⣠⣇⣀⠀⠈⢿⡇⠀⠀⠀⠀⣿⣇⡈⠻⣧⣀⣀⣸⣿⣀⣀⣸⣇⡀⠀⠙⢿⡇⠘⣿⣦⡀⠀⠀⢸⣿⠀   ");
        System.out.println("     ⠤⠼⠿⠷⠤⠴⠶⠏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠁⠀⠈⠙⢛⠓⠒⠚⠛⠁  ");
        System.out.println();
        System.out.println("Pulsa enter para Empezar");
        sc.nextLine();
    }

    //Este metodo te permite mejorar el personaje
    public static void Altar(Personaje p1){
        Scanner sc = new Scanner(System.in);
        System.out.println();
        if(visto_Texto_altar==false) { //Este texto solo se debe ver la primera vez que llegas al altar
            System.out.println("""
                    Te encuentras delante del altar, este altar te hace sentir raro, nunca antes lo habias visto pero...
                    Es raro, es como si te resultase familiar y supieses para que se usa.
                    
                    Te arrodillas delante de este y empiezas a rezar en una lengua que ni si quiera conocias""");
            System.out.println();
            System.out.println("""
                    (En Este altar puedes mejorar las caracteristicas de tu personaje, conforme consigas puntos, 
                    conseguir la experiencia necesaria para conseguir un punto cada vez será mas dificil) """);
        }
        visto_Texto_altar=true;
        boolean confirmar = true;
        boolean salir = false;
        System.out.println();
        System.out.println("Actualmente dispones de "+p1.Npuntosmejora()+" de mejora");
        while (salir==false) {
            if (p1.Npuntosmejora() > 0) {
                while (confirmar == true) {
                    if (p1.Npuntosmejora() == 0) {
                        confirmar = false;
                    }
                    if (p1.Npuntosmejora() > 0) {
                        System.out.println();
                        System.out.println(p1);
                        System.out.println();
                        System.out.println("Dispones de " + p1.Npuntosmejora() + " de mejora");
                        System.out.println();
                        System.out.println("Que deseas mejorar?");
                        System.out.println();
                        System.out.println("1- Vida Maxima");
                        System.out.println("2- Fuerza");
                        System.out.println("3- Resistencia");
                        System.out.println("4- Critico");
                        System.out.println("5- No quiero mejorar");
                        System.out.println();
                        int opcion = sc.nextInt();
                        sc.nextLine();
                        switch (opcion) {
                            case 1:
                                p1.SubirVidamaxima();
                                p1.VidaAlMaximo();
                                break;
                            case 2:
                                p1.SubirFuerza();
                                break;
                            case 3:
                                p1.SubirResistencia();
                                break;
                            case 4:
                                p1.SubirCritico();
                                break;
                            case 5:
                                salir = true;
                                break;
                            default:
                                System.out.println("Opcion no encontrada");
                                break;
                        }
                    }
                    bloqueo = true;
                }
            } else {
                System.out.println("No dispones de puntos para mejorar");
                salir = true;

            }
        }
    }

    //Este metodo te permite renovar las potis y curarte por completo
    public static void Hoguera(Personaje p1){
        if (visto_Texto_Hoguera==false) {
            System.out.println("""
                    Esta hoguera parece un buen sitio para descansar.
                    
                    (En esta hoguera podrar regenerar tus pociones ademas de curarte por completo) """);
        }
        Scanner sc = new Scanner(System.in);
        System.out.println();
        p1.barravida();
        System.out.println();
        System.out.println("Tienes "+p1.Npotis()+" poti/s");
        System.out.println();
        System.out.println("Desea descansar");
        System.out.println("1- Si");
        System.out.println("2- No");
        System.out.println();
        p1.barravida();
        System.out.println();
        System.out.println("Ahora tienes "+p1.Npotis()+" poti/s");
        System.out.println();
        int opcion = sc.nextInt();
        sc.nextLine();
        switch (opcion) {
            case 1:bloqueo=true;
                p1.Hoguera();
                break;
            case 2:break;
            default:System.out.println("Opcion no encontrada");break;
        }
    }

    //Este metodo te permite selecionar el combate que deseas
    public static void Selecion_Combate(Personaje p1) {
        Scanner sc = new Scanner(System.in);
        //variables
        int opcion = 0;

        if (p1.getVida()>0) {
            do {
                if(quimera==false&&cont>=10){ //Esta es la descripcion que debe salir cuando se llega a derrotar 10 puertas
                 System.out.print(""" 
                         Estas de nuevo frente a las cuatro puertas.
                         
                         - Cuatro puertas?...
                         
                         Puedes ver que ha aparecido una cuarta puerta, 
                         Esta es ligeramente mayor a las otras tres, y...
                         Esta tiene un dibujo diferente, pero familiar.
                         Es un animal... pero mucho mas aterrador.
                         Un grabado en la puerta de piedra te deja ver la silueta de un leon,
                         que de su espalda sale una cabeza de cabra, y de su cola una cabeza de dragon.
                         Ha aparecido la puerta de la quimera. """);
                 quimera = true;
                }
                if (visto_puertas){
                    System.out.println("""
                            Estas frente a 3 puetas, la primera puerta tiene grabada la cabeza de una cabra,
                            la segunda el de una leon y la tercera tiene el grabado de un gragon.
                            
                            Las puertas son realmente imponentes lo que te hace sentierte pequeño.""");
                }
                //Opciones del jugador
                System.out.println();
                System.out.println("Que camino eliges?");
                System.out.println("1. Puesta de la Cabra");
                System.out.println("2. Puesta del Leon");
                System.out.println("3. Puerta del Dragon");
                if (cont == 10){
                    System.out.println("4. Puerta de la quimera");
                }
                System.out.println("----------------------------------------");
                System.out.println("5. Salir");
                System.out.println();
                opcion = sc.nextInt();// aqui se selecionan las puestas
                sc.nextLine();
                if (opcion==1){
                    Combate(p1, EnemigoAleatorio(1));// Esta seleciona el combate con la cabra
                    bloqueo = false;
                }else if (opcion==2){
                    Combate(p1, EnemigoAleatorio(2));// Esta seleciona el combate con el leon
                    bloqueo = false;
                }else if (opcion==3){
                    Combate(p1, EnemigoAleatorio(3));// Esta seleciona el combate contra el drago
                    bloqueo = false;
                }else if (opcion==4&&cont>=10){
                    Combate(p1, EnemigoAleatorio(4));// Esta selecciona el combate contra la quimera
                    bloqueo = false;
                }else {
                    System.out.println("Opcion no encontrada, intentalo de nuevo");
                }
            } while (opcion != 5&&p1.getVida()>0);
        }
        if(p1.getVida()<=0) {
            System.out.println();
            System.out.println("Tu aventura termina aqui");
        }

    }

    //Esto seria el sistema de Lucha
    private static void Combate(Personaje p1, Enemigo e1) {
        Random r = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.println();
        System.out.println(e1.InicioCombate());
        System.out.println();
        //ayudas de atributos
        int accion;
        e1.barravida();
        p1.barravida();
        do {
            int a = r.nextInt(e1.getFrecuencia() + 1);
            if (a == 0) {
                System.out.println();
                int ataque = e1.ataque();
                System.out.println("El enemigo te ataca");
                System.out.println("Te ha hecho "+ataque+" puntos de vida");
                System.out.println();
                p1.Recibirgolpe(ataque);
                e1.barravida();
                p1.barravida();
            }
            if (a != 0) {
                System.out.println();
                System.out.println("Que deseas hacer?");
                System.out.println("1. Beber");
                System.out.println("2. Atacar");
                accion = sc.nextInt();
                sc.nextLine();
                switch (accion) {
                    case 1:
                        p1.Beber();
                        e1.barravida();
                        p1.barravida();
                        break;
                    case 2:
                        e1.Golperecibido(p1.Danioreal());
                        e1.barravida();
                        p1.barravida();
                        break;
                    default:
                        System.out.println("Opcion no contemplada, intentalo de nuevo");
                }
            }
            if (e1.Vidaact()<=0){
                p1.dropsequipo(e1);
                cont++;
                p1.masexperiencia(e1.experiencia());
            }
        }while (e1.Vidaact()>0&&p1.getVida()>0);
    }

    //Inventario armas
    private static void Menuinventario(Personaje p1) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        boolean cambio = true;
        while (cambio) {
            System.out.println();
            System.out.println("Que quieres cambiar?");
            System.out.println("1- Arma");
            System.out.println("2- Escudo");
            System.out.println("3- Nada");
            System.out.println();
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1: p1.CambioArmas();break;
                case 2: p1.CambioEscudo();break;
                case 3: cambio = false;break;
                default:
                    System.out.println("Error en lo seleccionado");
            }
        }
    }

    //----------------------//
    // Descargar Inventario //
    //----------------------//

    //Descargar inventario
    public static void DescargarInventario(Personaje p1) {
        P1.setInventarioarmas(DescargarArmas());
        P1.setInventarioescudo(DescargarEscudos());
    }

    //Descargar armas
    public static Arma[] DescargarArmas(){
        ArrayList<Integer> ids = new ArrayList<>();
        Arma[] respuesta = new Arma[3];
            try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)) {
                PreparedStatement pre = con.prepareStatement("Select * From inventarioArmas WHERE IDPersonaje=?");
                pre.setInt(1,IDpj);
                ResultSet re = pre.executeQuery();
                while (re.next()){
                    ids.add(re.getInt("IDArma"));
                }
                for (int i = 0; i < Math.min(ids.size(),3); i++) {
                    respuesta[i] = BuscarArma(ids.get(i));
                }
            }catch (SQLException e){
                e.printStackTrace();
            }
        return respuesta;
    }

    //Descargar escudos
    public static Escudo[] DescargarEscudos(){
        ArrayList<Integer> ids = new ArrayList<>();
        Escudo[] respuesta = new Escudo[3];
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)) {
            PreparedStatement pre = con.prepareStatement("Select * From inventarioEscudos WHERE IDPersonaje=?");
            pre.setInt(1,IDpj);
            ResultSet re = pre.executeQuery();
            while (re.next()){
                ids.add(re.getInt("IDEscudo"));
            }
            for (int i = 0; i < Math.min(ids.size(),3); i++) {
                respuesta[i] = BuscarEscudo(ids.get(i));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return respuesta;
    }


    //------------------//
    // Subir Inventario //
    //------------------//

    //Subir inventario
    private static void Subirinventario(Personaje p1) {
        Eliminarnventarioescudo(p1);
        EliminarinventarioArmas(p1);
        Subirinventarioescudo(p1);
        SubirinventarioArmas(p1);
    }

    //Subir inventaio armas
    public static void SubirinventarioArmas(Personaje p1) {
        Arma[] armas = p1.Darinventarioarmas();
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)) {
            String sql = "INSERT INTO inventarioarmas (IDPersonaje,IDArma) VALUES (?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            for(Arma a: armas) {
                if(a!=null) {
                    ps.setInt(1,IDpj);
                    ps.setInt(2,a.getIDarma());
                    ps.executeUpdate();
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    //Subir inventario escudos
    public static void Subirinventarioescudo(Personaje p1) {
        Escudo[] escudos = p1.Darinventarioescudo();
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)) {
            String sql = "INSERT INTO inventarioescudos (IDpersonaje, IDEscudo) VALUES (?,?)";
            PreparedStatement pre = con.prepareStatement(sql);
            for (Escudo e : escudos) {
                if (e != null) {
                    pre.setInt(1, IDpj);
                    pre.setInt(2, e.getIDescudo());
                    pre.executeUpdate();
                }
            }
            pre.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    //Eliminar inventario escudos Servidor
    public static void Eliminarnventarioescudo(Personaje p1) {
        Escudo[] escudos = p1.Darinventarioescudo();
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)) {
            String sql = "DELETE FROM inventarioescudos WHERE IDpersonaje=? AND IDEscudo=?";
            PreparedStatement pre = con.prepareStatement(sql);
            for (Escudo e : escudos) {
                if (e != null) {
                    pre.setInt(1, IDpj);
                    pre.setInt(2, e.getIDescudo());
                    pre.executeUpdate();
                }
            }
            pre.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    //Eliminar inventatio armas servidor
    public static void EliminarinventarioArmas(Personaje p1) {
        Arma[] armas = p1.Darinventarioarmas();
        try(Connection con = DriverManager.getConnection(URLfinal,USER,PASSWORD)) {
            String sql = "DELETE FROM inventarioarmas WHERE IDpersonaje=? AND IDArma=?";
            PreparedStatement ps = con.prepareStatement(sql);
            for(Arma a: armas) {
                if(a!=null) {
                    ps.setInt(1,IDpj);
                    ps.setInt(2,a.getIDarma());
                    ps.executeUpdate();
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }






    //Este es donde empieza el juego
    public static void main(String[] args) {
        //Metodo para cmabiar entre ip local o publica
        Local_Intituto();
        //Primer titulo del juego
        Titulo();
        //Menu principal
        MenuPrincipal();

    }
}










