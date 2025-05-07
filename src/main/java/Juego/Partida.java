package Juego;
import Juego.Clases.*;
import java.util.Random;
import java.util.Scanner;

public class Partida {
    private static boolean visto_Texto_Principio = false;       //Texto del inicio
    private static boolean visto_Texto_altar = false;           //texto del altar
    private static boolean visto_Texto_Hoguera = false;         //Texto de la hoguera
    public static boolean bloqueo = false;                      //bloqueo de el altar y de la hoguera
    public static boolean quimera = false;                      //texto de la puerta de la quimera
    public static boolean visto_puertas = false;                //texto de las puertas
    public static int cont = 0;

    //Datos para connectarse a base de datos
    private static final String URLCasa = "jdbc:mysql://192.168.1.92:3306/eldenrong";
    private static final String URLinsti= "jdbc:mysql://92.185.178.209:3306/eldenrong";
    private static String URLfinal = "";
    private static final String USER = "juego";
    private static final String PASSWORD = "juegojuego";


    //Metodo como menu principal
    private static void Menu(Personaje p1){
        Scanner sc = new Scanner(System.in);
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
               default: System.out.println("Opcion no encontrada");break;
           }
       }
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
        }
    }





    //Metodo para crear usuario






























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
                Partida.cont++;
                if (opcion==1){
                    Combate(p1, Enemigo.EnemigoAleatorio(1));// Esta seleciona el combate con la cabra
                    bloqueo = false;
                }else if (opcion==2){
                    Combate(p1, Enemigo.EnemigoAleatorio(2));// Esta seleciona el combate con el leon
                    bloqueo = false;
                }else if (opcion==3){
                    Combate(p1, Enemigo.EnemigoAleatorio(3));// Esta seleciona el combate contra el drago
                    bloqueo = false;
                }else if (opcion==4&&cont>=10){
                    Combate(p1, Enemigo.EnemigoAleatorio(4));// Esta selecciona el combate contra la quimera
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

    //Este es donde empieza el juego
    public static void main(String[] args) {
        //objeto personaje pre creado
        Personaje p1 = new Personaje();

        //Tititulo
        Partida.Titulo();

        //Creación de personaje
        Personaje.Crearpj(p1);

        //Menú de acción
        Partida.Menu(p1);

    }
}










