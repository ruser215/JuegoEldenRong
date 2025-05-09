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

    //Reequipar Enemigo
    public void Reequipar(Escudo escudo, Arma arma){
        this.escudo = escudo;
        this.arma = arma;
    }


}
