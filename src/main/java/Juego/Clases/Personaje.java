package Juego.Clases;
import java.util.Objects;
import java.util.Random;
import java.util.Scanner;
import Juego.Partida;

public class Personaje{
    //Atributos
    private String nombre, clase;
    private int vidaMax, vidaAct, fuerza, resistencia, critico;
    private int poti = 10;
    private Escudo escudo;
    private Arma arma;
    private int Exp = 0; //experiencia de personaje
    private int Puntosdemejora = 0; // puntos de mejora del personaje
    private int puntosparasubirnivel = 100; // Se incrementará para que cueste mas subir de nivel
    private Arma[] inventarioarmas = new Arma[3];
    private Escudo[] inventarioescudo = new Escudo[3];
    private int ID;

    // Constructor
    public Personaje() {
    }

    public Personaje(String nombre, String clase, int vidaMax, int fuerza, int resistencia, int critico, Escudo escudo, Arma arma, int IDpj) {
        this.nombre = nombre;
        this.clase = clase;
        this.vidaMax = vidaMax;
        this.vidaAct = vidaMax;
        this.fuerza = fuerza;
        this.resistencia = resistencia;
        this.critico = critico;
        this.arma = arma;
        this.escudo = escudo;
        this.ID = IDpj;
    }

    public Personaje(String nombre, String clase, int vidaMax, int fuerza, int resistencia, int critico, Escudo escudo, Arma arma) {
        this.nombre = nombre;
        this.clase = clase;
        this.vidaMax = vidaMax;
        this.vidaAct = vidaMax;
        this.fuerza = fuerza;
        this.resistencia = resistencia;
        this.critico = critico;
        this.arma = arma;
        this.escudo = escudo;
    }



    //------------------------------------//
    //              Metodos               //
    //------------------------------------//

    //Para cuando el jugador muera, mostar un "HAS MUERTO" por pantalla
    private void Morir() {
        vidaAct = 0;
        System.out.println("HAS MUERTO");
    }

    //vida personaje
    public int getVida(){
        return vidaAct;
    }

    //Metodo para cargar la experiencia
    public void CargarExperiencia(int xp, int Puntosdemejora, int puntosparasubirnivel){
        this.Exp = xp;
        this.Puntosdemejora = Puntosdemejora;
        this.puntosparasubirnivel = puntosparasubirnivel;
    }
    //saber id
    public int getID(){
        return ID;
    }

    //Preguntar experiencia
    public int PreguntarExperiencia(){
        return Exp;
    }

    //Preguntar puntos de mejora
    public int PreguntarPuntosdemejora(){
        return Puntosdemejora;
    }

    //Preguntar puntos para subir nivel
    public int Preguntarpuntosparasubirnivel(){
        return puntosparasubirnivel;
    }

    //Calcula la defensa
    private int Defensatotal(){
        return (resistencia*5)+escudo.getDefensa();
    }

    //Daño realizado por el pj
    public int AtacarPJ(){
        Random r = new Random();
        int a = (fuerza*fuerza)+arma.getFuerza();
        int b = (a/2);
        int c = b + (b/2);
        return r.nextInt(c,a);

    }

    //Arma equipada
    public void ArmaEquipada(){
        System.out.println("Arma:");
        System.out.println(arma);
    }

    //Escudo equipado
    public void EscudoEquipado(){
        System.out.println("Escudo:");
        System.out.println(escudo);
    }

    //Calculo Del daño de ataque normal y critico
    public int Danioreal(){
        boolean critico = Sicritico();
        if (critico==true){
            int ataque = 2*AtacarPJ();
            System.out.println("El golpe ha sido critico");
            System.out.println("Le haces "+ataque+" puntos de vida");
            return ataque;
        }
        if (critico==false){
            int ataque = AtacarPJ();
            System.out.println("Le haces "+ataque+" puntos de vida");
            return ataque;
        }
        return 0;
    }

    // El metodo siguiente dice si es o no critico
    private boolean Sicritico(){
        Random r = new Random();
        int p = critico + arma.getCritic();
        int c = r.nextInt(101);
        return c <= p;
    }

    //Creacion de personaje
    public static void Crearpj(Personaje p1){
        Partida p = new Partida();
        String nombre;
        int selec = 0;
        int CONFIRMAR = 1;
        int c = 0;
        int GUERRERO = 1;
        int ESPADACHIN = 2;
        int MARGINADO = 3;
        Scanner sc = new Scanner(System.in);
        System.out.println(" Creacion de Personaje");
        System.out.println("-----------------------");
        do {
            c=0;
            System.out.println(" Escriba un nombre");
            System.out.println();
            nombre = sc.nextLine();
            System.out.println();
            System.out.println("Desea confirmar el nombre?");
            System.out.println("---------------------------");
            System.out.println("  1-Si");
            System.out.println("  2-No");
            System.out.println();
            c = sc.nextInt();
            sc.nextLine();
        }while(c!=CONFIRMAR);
        do {   //Repite la selecion de la clase
            System.out.println();
            System.out.println("Seleccione una clase");
            System.out.println("1-Guerrero");
            System.out.println("2-Espadachin");
            System.out.println("3-Marginado");
            System.out.println();
            selec = sc.nextInt();
            sc.nextLine();

            if (selec == GUERRERO){
                p1.setPersonaje("Guerrero", nombre, 1000, 15, 20, 15, Partida.EscudoAleatorio(1),Partida.ArmaAleatoria(1));
                System.out.println();
                System.out.println(p1);
            }
            if (selec == ESPADACHIN){
                p1.setPersonaje("Espadachin", nombre, 750, 10, 10, 25,Partida.EscudoAleatorio(1),Partida.ArmaAleatoria(1));
                System.out.println();
                System.out.println(p1);
            }
            if (selec == MARGINADO){
                p1.setPersonaje("Marginado", nombre, 500, 5, 5, 5,Partida.EscudoAleatorio(1),Partida.ArmaAleatoria(1));
                p1.masexperiencia(700);
                System.out.println();
                System.out.println(p1);
                System.out.println("Este personaje dispone de "+p1.Npuntosmejora()+" de mejora");
            }
            if (selec < 1||selec > 3) {
                System.out.println("Valor incorrecto, intentalo de nuevo");
            }
            do { // Confirma la selección de pj, y si deseamos cancelar la seleccion, El if de abajo cambia a 0 para que el while vuelva a preguntar por la clase
                System.out.println();
                System.out.println("--------------------");
                System.out.println("Confirmar personaje?");
                System.out.println("--------------------");
                System.out.println("1-Si");
                System.out.println("2-NO");
                System.out.println();
                c = sc.nextInt();
                sc.nextLine();
                System.out.println();
            } while (c<1||c>2);
            if (c == 2){ // Este if cambia selec para que se vuelva a preguntar por la clase
                selec = 0;
            }
        }while (selec < 1||selec > 3);
    }

    //Barra de vida
    public void barravida(){
        int c = (vidaAct * 100) / vidaMax;
        int a = 100 - c;
        String resultado = clase+" "+nombre+" PH <";
        for (int i = 0; i < c; i++) {// Esto pone barras por cada porcentaje de vida que tenga
            resultado += "|";
        }
        for (int i = 0; i < a; i++) {// Esto pone espacios por cada porcentaje que le falte
            resultado += " ";
        }
        resultado += "> "+c+"%";
        System.out.println(resultado); // Escribe el conjunto completo
    }

    //Daño recibido
    public void Recibirgolpe(int a){
        int b = a - Defensatotal();
        if (b>=vidaAct) {
            Morir();
        }
        if (b<vidaAct&&b>0){
            vidaAct -= Math.abs(b);
        }else {
            System.out.println("El ataque ha sido bloqueado");
        }
    }

    //Beber pocion de vida
    public void Beber(){
        poti --;
        int a = Defensatotal()*5;
        if ((vidaAct+a)>vidaMax){
            vidaAct = vidaMax;
        }else {
            vidaAct += a;
        }
        System.out.println("Te has curado "+a+" puntos de vida");
        System.out.println("Te quedan "+poti+" pociones de vida");
    }

    //agregar los objetos
    public void setPersonaje(String clase, String nombre, int vidaMax, int fuerza, int resistencia, int critico, Escudo escudo, Arma arma) {
        this.nombre = nombre;
        this.resistencia = resistencia;
        this.fuerza = fuerza;
        this.vidaAct = vidaMax;
        this.vidaMax = vidaMax;
        this.clase = clase;
        this.critico = critico;
        this.arma = arma;
        this.escudo = escudo;
    }





    //getters
    public String getNombre() {
        return nombre;
    }

    public String getClase() {
        return clase;
    }

    public int getVidaAct(){
        return vidaAct;
    }

    public int getVidaMax() {
        return vidaMax;
    }

    public int getFuerza() {
        return fuerza;
    }

    public int getResistencia() {
        return resistencia;
    }

    public int getCritico() {
        return critico;
    }

    public Escudo getEscudo() {
        return escudo;
    }

    public Arma getArma() {
        return arma;
    }


    //setters
    public void setInventarioarmas(Arma[] inventarioarmas) {
        this.inventarioarmas = inventarioarmas;
    }

    public void setInventarioescudo(Escudo[] inventarioescudo) {
        this.inventarioescudo = inventarioescudo;
    }

    //Metodo para pedir el porcentaje de vida
    public int PorcentajeVida(){
        double respuesta  = (getVidaAct() * 100) / getVidaMax();
        return (int) respuesta;
    }


    //Metodo para reiniciar las potis y curarte por completo en la hoguera


    //Metodos para los drops
    private void porEscudo(Enemigo enemigo) {
        Scanner sc = new Scanner(System.in);
        //Atributos ayuda
        int opcion;
        boolean Cambio = false;
        //metodo
        for (int i = 0; i<3; i++){
            if (inventarioescudo[i]==null){
                inventarioescudo[i] = enemigo.getEscudo();
                i=3;
                System.out.println("Has conseguido "+enemigo.getEscudo());
            }
        }
        if (inventarioescudo[0]!=null&&inventarioescudo[1]!=null&&inventarioescudo[2]!=null){
            System.out.println();
            Inventarioescudo();
            System.out.println();
            System.out.println("Deseas tirar algun escudo para cambiarlo?");
            System.out.println("1-Si");
            System.out.println("2-NO");
            System.out.println();
            opcion = sc.nextInt();
            sc.nextLine();
            System.out.println();
            switch (opcion){
                case 1: Cambio = true; break;
                case 2: Cambio = false; break;
                default: Cambio = false; break;
            }
            while(Cambio==true){
                System.out.println("Por que escudo deseas cambiarlo?");
                System.out.println("1- "+inventarioescudo[0]);
                System.out.println("2- "+inventarioescudo[1]);
                System.out.println("3- "+inventarioescudo[2]);
                System.out.println("4- Tirar el escudo nuevo");
                System.out.println();
                opcion = sc.nextInt();
                sc.nextLine();
                switch (opcion){
                    case 1: inventarioescudo[0]=enemigo.getEscudo(); System.out.println("Has conseguido "+enemigo.getEscudo());Cambio=false; break;
                    case 2: inventarioescudo[1]=enemigo.getEscudo(); System.out.println("Has conseguido "+enemigo.getEscudo());Cambio=false; break;
                    case 3: inventarioescudo[2]=enemigo.getEscudo(); System.out.println("Has conseguido "+enemigo.getEscudo());Cambio=false; break;
                    case 4: Cambio=false; break;
                }
            }
        }
    }
    private void porArmas(Enemigo enemigo){
        Scanner sc = new Scanner(System.in);
        //Atributos ayuda
        int opcion;
        boolean Cambio = false;
        //metodo
        for (int i = 0; i<3; i++){
            if (inventarioarmas[i]==null){
                inventarioarmas[i] = enemigo.getArma();
                i=3;
                System.out.println("Has conseguido "+enemigo.getArma());
            }
        }
        if (inventarioarmas[0]!=null&&inventarioarmas[1]!=null&&inventarioarmas[2]!=null){
            System.out.println();
            Inventarioarmas();
            System.out.println();
            System.out.println("Deseas tirar alguna espada para cambiarla?");
            System.out.println("1-Si");
            System.out.println("2-NO");
            System.out.println();
            opcion = sc.nextInt();
            sc.nextLine();
            System.out.println();
            switch (opcion){
                case 1: Cambio = true; break;
                case 2: Cambio = false; break;
                default: Cambio = false; break;
            }
            while(Cambio){
                System.out.println("Cual deseas cambiar por esta nueva espada?");
                System.out.println("1- "+inventarioarmas[0]);
                System.out.println("2- "+inventarioarmas[1]);
                System.out.println("3- "+inventarioarmas[2]);
                System.out.println("4- Tirar la Espada encontrada");
                System.out.println();
                opcion = sc.nextInt();
                sc.nextLine();
                switch (opcion){
                    case 1: inventarioarmas[0]=enemigo.getArma(); System.out.println("Has conseguido "+enemigo.getArma());Cambio=false; break;
                    case 2: inventarioarmas[1]=enemigo.getArma(); System.out.println("Has conseguido "+enemigo.getArma());Cambio=false; break;
                    case 3: inventarioarmas[2]=enemigo.getArma(); System.out.println("Has conseguido "+enemigo.getArma());Cambio=false; break;
                    case 4: Cambio=false; break;
                    default: System.out.println("Opcion no valida"); break;
                }
            }
        }
    }

    //Este metodo une porArmas y porEscudos
    public void dropsequipo(Enemigo e1){
        System.out.println();
        porArmas(e1);
        porEscudo(e1);
        System.out.println();
    }

    //Aqui empiezan las mejoras de personaje //
    public void SubirVidamaxima(){
            vidaMax += 200;
            Puntosdemejora --;
            System.out.println("Tu vida maxima es ahora de "+vidaMax);
    }       //
    public void SubirFuerza(){
        fuerza += 2;
        Puntosdemejora --;
        System.out.println("Tu fuerza es ahora de "+fuerza);
    }           //
    public void SubirResistencia(){
        resistencia += 2;
        Puntosdemejora --;
        System.out.println("Tu resistencia es ahora de "+resistencia);
    }      //
    public void SubirCritico(){
        critico += 2;
         Puntosdemejora --;
        System.out.println("Tu critico es ahora de "+critico);
     }          //
    //aqui terminan las mejoras de personaje //

    //aumentar experiencia
    public void masexperiencia(int xp){
        Exp += xp;
    }

    //Este metodo pide el numero de puntos que tiene el personaje
    public int Npuntosmejora(){
        while (Exp>puntosparasubirnivel){
            Exp-=puntosparasubirnivel;
            Puntosdemejora++;
            puntosparasubirnivel+=10;
        }
        return Puntosdemejora;
    }

    //Presentacin del personaje
    @Override
    public String toString() {
        return nombre+" "+clase+"   Vmax->"+vidaMax+"   Fue->"+fuerza+"   Res->"+resistencia+"   Prcri->"+critico;
    }

    //Inventario solo armas
    public void Inventarioarmas(){
        System.out.println("Inventario de armas");
        for (int i = 1; i < inventarioarmas.length+1; i++) {
            if (inventarioarmas[i-1]==null){
                System.out.println("Hueco Vacio");
            }else{
                System.out.println(i+"- "+inventarioarmas[i-1]);
            }
        }
    }

    //Inventario solo escudos
    public void Inventarioescudo(){
        System.out.println("Inventario de escudos");
        for(int i = 1; i < inventarioescudo.length+1; i++){
            if(inventarioescudo[i-1]==null){
                System.out.println("Hueco Vacio");
            }else {
                System.out.println(i+"- "+inventarioescudo[i-1]);
            }
        }
    }

    //Dar inventario armas
    public Arma[] Darinventarioarmas(){
        return inventarioarmas;
    }

    //Dar inventario escudos
    public Escudo[] Darinventarioescudo(){
        return inventarioescudo;
    }


    //Cambiar arma
    public void CambioArmas(){
        Scanner sc = new Scanner(System.in);
        int a;
        boolean cambio = true  ;
        System.out.println();
        ArmaEquipada();
        System.out.println();
        Inventarioarmas();
        System.out.println();
        while (cambio==true){
            System.out.println();
            System.out.println("Quieres cambiar de arma?");
            System.out.println("1-Si");
            System.out.println("2-No");
            System.out.println();
            a = sc.nextInt();
            sc.nextLine();
            switch (a) {
                case 1:
                    ArmaEquipada();
                    System.out.println();
                    Inventarioarmas();
                    int b;
                    System.out.println();
                    System.out.println("Cual quieres equipar?");
                    System.out.println();
                    b = sc.nextInt()-1;
                    sc.nextLine();
                    if (inventarioarmas[b] != null) {
                        Arma ayuda = arma;
                        arma = inventarioarmas[b];
                        inventarioarmas[b] = ayuda;
                        System.out.println("Has equipado "+arma);
                    } else if (inventarioarmas[b] == null) {
                        System.out.println("No hay arma aqui");
                    } else {
                        System.out.println("Error en la seleccion");
                    }break;
                case 2:cambio = false;break;
                default:
                    System.out.println("Error en la seleccion");
                    break;
            }
        }
    }

    //Cambiar escudo
    public void CambioEscudo(){
        Scanner sc = new Scanner(System.in);
        int a;
        boolean cambio = true  ;
        System.out.println();
        EscudoEquipado();
        System.out.println();
        Inventarioescudo();
        System.out.println();
        while (cambio) {
            System.out.println();
            System.out.println("Quieres cambiar de escudo?");
            System.out.println("1-Si");
            System.out.println("2-No");
            System.out.println();
            a = sc.nextInt();
            sc.nextLine();
            switch (a) {
                case 1:
                    EscudoEquipado();
                    System.out.println();
                    Inventarioescudo();
                    int b;
                    b = sc.nextInt()-1;
                    sc.nextLine();
                    if (inventarioescudo[b] != null) {
                        Escudo ayuda = escudo;
                        escudo = inventarioescudo[b];
                        inventarioescudo[b] = ayuda;
                        System.out.println("Has equipado "+escudo);
                    } else if (inventarioescudo[b] == null) {
                        System.out.println("No hay escudo");
                    } else {
                        System.out.println("Error en la seleccion");
                    }
                    break;
                case 2:
                    cambio = false;
                    break;
                default:
                    System.out.println("Error en la seleccion");
                    break;
            }
        }
    }

    //Devuelve el numero de potis
    public int Npotis(){
        return poti;
    }


    public void Descansar(){
        int descanso = (int) ((getVidaMax() * 25) / 100);
        if((descanso+getVidaAct())>=getVidaMax()){
            vidaAct = vidaMax;
        }else{
            vidaAct += descanso;
        }
        poti = 10;
    }



    //metodos para comparar dos personajes
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Personaje)) return false;
        Personaje personaje = (Personaje) o;
        return vidaMax == personaje.vidaMax && fuerza == personaje.fuerza && resistencia == personaje.resistencia && critico == personaje.critico && Exp == personaje.Exp && Objects.equals(nombre, personaje.nombre) && Objects.equals(clase, personaje.clase) && Objects.equals(escudo, personaje.escudo) && Objects.equals(arma, personaje.arma);
    }
    @Override
    public int hashCode() {
        return Objects.hash(nombre, clase, vidaMax, fuerza, resistencia, critico, escudo, arma, Exp);
    }
}
