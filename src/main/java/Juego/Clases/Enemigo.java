package Juego.Clases;
import java.util.Random;

public class Enemigo {

    //Atributos
    private String nombre, Descripcion;
    private int vidamax, vidaact, fuerza, resistencia, experiencia, frecuencia;
    private Escudo escudo;
    private Arma arma;
    private Random r = new Random();

    //Constructor
    public Enemigo(String nombre, int vidamax, int fuerza, int resistencia,String Descripcion,  Escudo escudo, Arma arma, int frecuencia, int experiencia) {
        this.vidaact = vidamax;
        this.nombre = nombre;
        this.vidamax = vidamax;
        this.resistencia = resistencia;
        this.fuerza = fuerza;
        this.Descripcion = Descripcion;
        this.escudo = escudo;
        this.arma = arma;
        this.experiencia = experiencia;
        this.frecuencia=frecuencia;
    }
    public Enemigo(String nombre, int vidamax, int fuerza, int resistencia,String Descripcion, int frecuencia, int experiencia) {
        this.vidaact = vidamax;
        this.nombre = nombre;
        this.vidamax = vidamax;
        this.resistencia = resistencia;
        this.fuerza = fuerza;
        this.Descripcion = Descripcion;
        this.experiencia = experiencia;
        this.frecuencia=frecuencia;
    }


    //Metodos
    public void Equipar(Escudo escudo, Arma arma){
        this.escudo = escudo;
        this.arma = arma;
    }

    //Este seusa para la frecuencia de ataque
    public int getFrecuencia() {
        return frecuencia;
    }

    //Este da la cantidad de vida actual
    public int Vidaact(){
        return vidaact;
    }

    //Barra de vida
    public void barravida(){
        int c = (vidaact * 100) / vidamax;
        int a = 100 - c;
        String resultado =nombre+" PH <";
        for (int i = 0; i < c; i++) {// Esto pone barras por cada porcentaje de vida que tenga
            resultado += "|";
        }
        for (int i = 0; i < a; i++) {// Esto pone espacios por cada porcentaje que le falte
            resultado += " ";
        }
        resultado += "> "+c+"%";
        System.out.println(resultado); // Escribe el conjunto completo
    }

    //Este genera enemigos aleatorios
    public static Enemigo EnemigoAleatorio(int n) {
        //lista de enemigos
        Random r = new Random();
        Enemigo[] Facil = new Enemigo[3];// Enemigos de dificultad facil
            Facil[0] = new Enemigo("Esqueleto",r.nextInt(400, 500),r.nextInt(5, 15), r.nextInt(10,20),"A lo lejos de la sala ves un monton de huesos. \n Cuando te acercas, estos empiezan a temblar, y como por arte de magia, empiezan a unirse hasta formar un esqueleto.", Escudo.Escudoaleatorio(n), Arma.Armaaleatoria(n),4, r.nextInt(200,300));
            Facil[1] = new Enemigo("Caballero no muerto",r.nextInt(400, 500),r.nextInt(5, 15), r.nextInt(10,20), "Una figura de un caballero se encuentra de espaldas a ti. \n Al acercarte, este se da la vuelta y deja ver un rostro completamente \n derretido por el paso de los años de contina pudredumbre.", Escudo.Escudoaleatorio(n), Arma.Armaaleatoria(n),6,r.nextInt(200,300));
            Facil[2] = new Enemigo("Persona Aterrada",r.nextInt(400, 500),r.nextInt(5, 15), r.nextInt(10,20), "Te preparas para luchar, mirando fijamente la figura que se encuentra delante de ti, \n al darse la vuelta te das cuenta que es una simple persona, \n observas el miedo en su rostro, pero no te queda de otras, acaba con ella para seguir.", Escudo.Escudoaleatorio(n), Arma.Armaaleatoria(n),5,r.nextInt(200,300));

        Enemigo[] Medio = new Enemigo[3];//enemigos de dificultad media
            Medio[0] = new Enemigo("Caballero",r.nextInt(500, 600),r.nextInt(15, 25), r.nextInt(20,40), "Puedes ver delante tuya a tu enemigo, mirandote ferozmente \n -Preparate para luchar!" , Escudo.Escudoaleatorio(n), Arma.Armaaleatoria(n),3,r.nextInt(300,400));
            Medio[1] = new Enemigo("Ronin",r.nextInt(500, 600),r.nextInt(15, 25), r.nextInt(20,40), "Un extraño guerrero que parece no encajar en este momento \n pero en su mirada puedes ver una inmensa tristeza.", Escudo.Escudoaleatorio(n), Arma.Armaaleatoria(n),4,r.nextInt(300,400));
            Medio[2] = new Enemigo("Vikingo",r.nextInt(500, 600),r.nextInt(15, 25), r.nextInt(20,40), "Su mirada infunde miedo, no necesita armadura \n solo necesita su ira para derrotarte", Escudo.Escudoaleatorio(n), Arma.Armaaleatoria(n),5,r.nextInt(300,400));

        Enemigo[] Fuerte = new Enemigo[3];//Enemigos de dificultad fuerte
            Fuerte[0] = new Enemigo("General de Ejercitos", r.nextInt(1000, 1500), r.nextInt(30, 40), r.nextInt(30, 40), "Al entrar a la sala, una figura imponente da un paso hacia adelante.\n Un haz de luz deja ver una entre sonrisa que proviene de su rostro. \n Siemtes que esto va a ser un desafio", Escudo.Escudoaleatorio(n), Arma.Armaaleatoria(n), 4,r.nextInt(400,500));
            Fuerte[1] = new Enemigo("Emperador muerto", r.nextInt(1000, 1500), r.nextInt(30, 40), r.nextInt(30, 40), "Un olor a putrefaccion llena tus pulmones, puedes ver una armadura dorada, llena de oro propia de un emperador \n Al darse la vuelta la figura, te das cuenta que dejó hace mucho de estar vivo \n Notas su rabia interna y su deseo de venganza." , Escudo.Escudoaleatorio(n), Arma.Armaaleatoria(n),2,r.nextInt(400,500));
            Fuerte[2] = new Enemigo("Minotauro", r.nextInt(1000, 1500), r.nextInt(30, 40), r.nextInt(30, 40), "Entras a la sala, el sonido de un fuerte bramido te hace estremecerte. \n La figura de un ser mitad toro mitad humano aparede de las sombras. \n Este no va a ser un combate facil", Escudo.Escudoaleatorio(n), Arma.Armaaleatoria(n),3,r.nextInt(400,500));

        Enemigo[] Boss = new Enemigo[4]; //Lista de bosses
            Boss[0] = new Enemigo("Artorias", 2500, 100, 100, "El Caminate del Abismo, es la sombra de un heroe caido, un caballero cuya valentia desadió la oscuridad misma, \n  pero cuya alma fue consumida por el Abismo que in dia juró destruir",Escudo.Escudoboss(1),Arma.Armaboss(1),2,1000 );
            Boss[1] = new Enemigo ("Ganon", 3000, 110, 70,"Un ser consumido por la obsesion y la venganza, \n simbolo de tragedia y destrucion.", Escudo.Escudoboss(2), Arma.Armaboss(2),  3, 1000);
            Boss[2] = new Enemigo("Arthas",2500, 100, 120,"El principe caido que se convierte en el despiadado Rey Exanime, \n se\u00F1or de los muertos vivientes.", Escudo.Escudoboss(3), Arma.Armaboss(3), 2, 1000);
            Boss[3] = new Enemigo("Lady Maria de la torre del Reloj Astral", 2000, 150, 70,"Una cazadora tragica atrapada en una pesadilla de su propia culpa y arrepentimiento", Escudo.Escudoboss(4), Arma.Armaboss(4),  1, 1000);
        if (n==1){
            int a = r.nextInt(Facil.length);
            return Facil[a];
        }
        if (n==2){
            int a = r.nextInt(Medio.length);
            return Medio[a];
        }
        if (n==3){
            int a = r.nextInt(Fuerte.length);
            return Fuerte[a];
        }
        if (n==4){
            int a = r.nextInt(Boss.length);
            return Boss[a];
        }
        return null;
    }



    //Muerte del enemigo
    public void Derrota(){
        vidaact = 0;
        System.out.println("El enemigo "+nombre+ " ha sido derrotado");
    }

    //Ataque enemigo
    public int ataque(){
        int a = (fuerza*fuerza)+arma.getFuerza();
        int b = a/2;
        return r.nextInt(b,a);
    }

    //recibir daño enemigo
    public void Golperecibido(int a){
        int g = a - resistencia;
        if (g<=0){
            System.out.println("No le haces daño");
        }
        if (g<vidaact) {
            vidaact -= g;
        }
        if (g>=vidaact){
            Derrota();
        }
    }

    //Devuelve el escudo
    public Escudo getEscudo() {
        return escudo;
    }

    //Devuelve el arma
    public Arma getArma() {
        return arma;
    }

    //Devuelve la experiencia
    public int experiencia() {
        return experiencia+escudo.getExp()+arma.getExp();
    }

    //Descripcion
    public String InicioCombate(){
        return Descripcion;
    }



}
