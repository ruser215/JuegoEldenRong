package Juego.Clases;
import java.util.Random;

public class Arma {
    //Atributo
    private String nombre;
    private int fuerza,critic,exp;

    //Constructor
    public Arma(String nombre, int fuerza, int critic, int exp) {
        this.fuerza = fuerza;
        this.nombre = nombre;
        this.critic = critic;
        this.exp = exp;
    }

    //Getters
    public int getFuerza() {
        return fuerza;
    }

    public int getCritic() {
        return critic;
    }

    public int getExp() {
        return exp;
    }


    //Metodos

    //Este metodo proporciona un arma aleatoria
    public static Arma Armaaleatoria(int num) {
        Random r = new Random();
        //ayudas
        int a = 0;
        //Lista de armas flojas
        Arma[] drop1 = new Arma[9];
        drop1[0] = new Arma("Espada de madera", r.nextInt(1, 20), r.nextInt(1, 20),15);
        drop1[1] = new Arma("Espada de cobre", r.nextInt(1, 20), r.nextInt(1, 20), 15);
        drop1[2] = new Arma("Espada de hierro", r.nextInt(1, 20), r.nextInt(1, 20), 15);
        drop1[3] = new Arma("Hacha de hierro", r.nextInt(1, 20), r.nextInt(1, 20), 15);
        drop1[4] = new Arma("Maza", r.nextInt(1, 20), r.nextInt(1, 20), 15);
        drop1[5] = new Arma("Espada ancha", r.nextInt(1, 20), r.nextInt(1, 20), 15);
        drop1[6] = new Arma("Estoque", r.nextInt(1, 20), r.nextInt(1, 20), 15);
        drop1[7] = new Arma("Navaja", r.nextInt(1, 20), r.nextInt(1, 20), 15);
        drop1[8] = new Arma("Machete", r.nextInt(1, 20), r.nextInt(1, 20), 5);
        //Armas medias
        Arma[] drop2 = new Arma[9];
        drop2[0] = new Arma("Hacha Vikinga", r.nextInt(15, 60), r.nextInt(15, 60), 35);
        drop2[1] = new Arma("Espada dorada de los Solary", r.nextInt(15, 60), r.nextInt(15, 60),35);
        drop2[2] = new Arma("Espada curba Lunary", r.nextInt(15, 60), r.nextInt(15, 60), 35);
        drop2[3] = new Arma("Espada de Mitril", r.nextInt(15, 60), r.nextInt(15, 60), 35);
        drop2[4] = new Arma("Katana de Ronin", r.nextInt(15, 60), r.nextInt(15, 60), 35);
        drop2[5] = new Arma("Espada de diamante", r.nextInt(15, 60), r.nextInt(15, 60), 35);
        drop2[6] = new Arma("Daga de la sombra", r.nextInt(15, 60), r.nextInt(15, 60), 35);
        drop2[7] = new Arma("Bo", r.nextInt(15, 60), r.nextInt(15, 60), 35);
        drop2[8] = new Arma("Tabla con clavo", r.nextInt(15, 60), r.nextInt(15, 60), 35);
        //Armas tochas
        Arma[] drop3 = new Arma[9];
        drop3[0] = new Arma("Luz de luna", r.nextInt(50, 100), r.nextInt(50, 100),55);
        drop3[1] = new Arma("Hacedor de viudas", r.nextInt(50, 100), r.nextInt(50, 100), 55);
        drop3[2] = new Arma("Aniquiador de mundos", r.nextInt(50, 100), r.nextInt(50, 100), 55);
        drop3[3] = new Arma("Espada Maestra", r.nextInt(50, 100), r.nextInt(50, 100), 55);
        drop3[4] = new Arma("Soledad Eterna", r.nextInt(50, 100), r.nextInt(50, 100), 55);
        drop3[5] = new Arma("Llave espada", r.nextInt(50, 100), r.nextInt(50, 100), 55);
        drop3[6] = new Arma("Crotolamo", r.nextInt(50, 100), r.nextInt(50, 100), 55);
        drop3[7] = new Arma("Matadragones", r.nextInt(50, 100), r.nextInt(50, 100), 55);
        if (num == 1) {// Selecion de la puerta de la Cabra
            a = r.nextInt(101);
            if (a >= 0 && a <= 70) {
                int b = r.nextInt(drop1.length);
                return  drop1[b];
            }
            if (a >= 71 && a <= 90) {
                int b = r.nextInt(drop2.length);
                return  drop2[b];
            }
            if (a >= 91 && a <= 100) {
                int b = r.nextInt(drop3.length);
                return drop3[b];
            }
        }
        if (num == 2) { //Selecion de la puerta del Leon
            a = r.nextInt(101);
            if (a >= 0 && a <= 20) {
                int b = r.nextInt(drop1.length);
                return drop1[b];
            }
            if (a >= 21 && a <= 80) {
                int b = r.nextInt(drop2.length);
                return drop2[b];
            }
            if (a >= 81 && a <= 100) {
                int b = r.nextInt(drop1.length);
                return drop3[b];
            }
        }
        if (num == 3) { //Selecion de la puerta del Leon
            a = r.nextInt(101);
            if (a >= 0 && a <= 10) {
                int b = r.nextInt(drop1.length);
                return drop1[b];
            }
            if (a >= 11 && a <= 45) {
                int b = r.nextInt(drop1.length);
                return drop2[b];
            }
            if (a >= 46 && a <= 100) {
                int b = r.nextInt(drop1.length);
                return drop3[b];
            }
        }
        return null;
    }

    //Este metodo les da a los boses su armas
    public static Arma Armaboss(int num){
        if (num == 1){
            Arma artorias = new Arma("Espadon de Artorias", 170, 0,300);
            return artorias;
        }else if (num == 2){
            Arma ganon = new Arma("Espada oscura", 170, 0,  300);
            return ganon;
        }else if (num == 3){
            Arma Arthas = new Arma("Frosmourne", 170, 0,  300);
            return Arthas;
        }else if (num == 4){
            Arma maria = new Arma("Maria", 150, 0,  300);
            return maria;
        }
        return null;
    }

    //datos del arma
    public String toString(){
        return "[" + nombre + "] - Fuerza [" + fuerza + "] - PrCritica [" + critic + "]";
    }

}