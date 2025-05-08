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

    //datos del arma
    public String toString(){
        return "[" + nombre + "] - Fuerza [" + fuerza + "] - PrCritica [" + critic + "]";
    }

}