package Juego.Clases;
import java.util.Random;

public class Arma {
    //Atributo
    private String nombre;
    private int fuerza,critic,exp, IDarma;

    //Constructor
    public Arma(int IDarma, String nombre, int fuerza, int critic, int exp) {
        this.fuerza = fuerza;
        this.nombre = nombre;
        this.critic = critic;
        this.exp = exp;
        this.IDarma = IDarma;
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

    public String getNombre() {
        return nombre;
    }

    public int getIDarma() {
        return IDarma;
    }

    //Metodos

    //datos del arma
    public String toString(){
        return "[" + nombre + "] - Fuerza [" + fuerza + "] - PrCritica [" + critic + "]";
    }

}