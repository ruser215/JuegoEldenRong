package Juego.Clases;

import java.util.Random;

public class Escudo {
    // Atributos
    private String nombre;
    private int defensa, exp, IDescudo;
    //Constructor

    public Escudo(int IDescudo,String nombre, int defensa, int exp) {
        this.nombre = nombre;
        this.defensa = defensa;
        this.exp = exp;
        this.IDescudo = IDescudo;
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    public int getExp() {
        return exp;
    }


    public int getIDescudo() {
        return IDescudo;
    }

    @Override
    public String toString() {
        return "["+nombre+"] - Defensa ["+defensa+"]";
    }
}























