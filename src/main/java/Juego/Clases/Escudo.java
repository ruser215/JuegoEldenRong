package Juego.Clases;

import java.util.Random;

public class Escudo {
    // Atributos
    private String nombre;
    private int defensa;
    private int exp;
    //Constructor

    public Escudo(String nombre, int defensa, int exp) {
        this.nombre = nombre;
        this.defensa = defensa;
        this.exp = exp;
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

    //Metopdos

    //Agregan un escudo aleatorio
    public static Escudo Escudoaleatorio(int num) {
        Random r = new Random();
        int b = r.nextInt(101);
        Escudo[] facil = new Escudo[3];
        facil[0] = new Escudo("Tapa de madera", r.nextInt(1, 20),15);
        facil[1] = new Escudo("Escudo de madera", r.nextInt(1, 20),15);
        facil[2] = new Escudo("Escudo de cobre", r.nextInt(1, 20),15);

        Escudo[] medio = new Escudo[3];
        medio[0] = new Escudo("Escudo de Hierro", r.nextInt(20, 70),35);
        medio[1] = new Escudo("Puerta", r.nextInt(20, 70),35);
        medio[2] = new Escudo("Escudo troyano", r.nextInt(20, 70),35);

        Escudo[] dificil = new Escudo[3];
        dificil[0] = new Escudo("Muralla inpenetrable", r.nextInt(70, 120),55);
        dificil[1] = new Escudo("Escudo de los Dioses", r.nextInt(70, 120),55);
        dificil[2] = new Escudo("Escudo Solary", r.nextInt(70, 120),55);

        if (num == 1) {
            if (b >= 0 && b <= 70) {
                int a = r.nextInt(facil.length);
                return facil[a];
            }
            if (b >= 71 && b <= 90) {
                int a = r.nextInt(medio.length );
                return medio[a];
            }
            if (b >= 91 && b <= 100) {
                int a = r.nextInt(dificil.length);
                return dificil[a];
            }
        }
        if (num == 2) {
            if (b >= 0 && b <= 15) {
                int a = r.nextInt(facil.length);
                return facil[a];
            }
            if (b >= 15 && b <= 80) {
                int a = r.nextInt(medio.length);
                return medio[a];
            }
            if (b >= 81 && b <= 100) {
                int a = r.nextInt(dificil.length);
                return dificil[a];
            }
        }
        if (num == 3) {
            if (b >= 0 && b <= 10) {
                int a = r.nextInt(facil.length);
                return facil[a];
            }
            if (b >= 11 && b <= 30) {
                int a = r.nextInt(medio.length);
                return medio[a];
            }
            if (b >= 31 && b <= 100) {
                int a = r.nextInt(dificil.length);
                return dificil[a];
            }
        }
        return null;
    }



    //Les da a los boses finales su escudo
    public static Escudo Escudoboss(int num) {
        if (num == 1) {
            Escudo artorias = new Escudo("Gran escudo de Artorias", 150, 300);
            return artorias;
        }else if (num == 2) {
            Escudo ganon  = new Escudo("Magia oscura", 130, 300);
            return ganon;
        }else if (num == 3) {
            Escudo Arthas  = new Escudo("Armadura negra", 150, 300);
            return Arthas;
        }else if (num == 4) {
            Escudo Maria  = new Escudo("Destreza y velodidad", 100, 300);
            return Maria;
        }
        return null;
    }

    @Override
    public String toString() {
        return "["+nombre+"] - Defensa ["+defensa+"]";
    }
}























