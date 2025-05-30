package Juego.Imagenes;

import Juego.Clases.FondoPanel;

import javax.swing.*;

public class Prueba {
    private JPanel panel1;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Fondo con JPanel");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        FondoPanel panelFondo = new FondoPanel("/home/ruser/Escritorio/Programacion/Juego/src/main/java/Juego/Imagenes/Eldenringsinnombre.png");
        panelFondo.setLayout(null); // si necesitas poner botones a mano

        frame.setContentPane(panelFondo);
        frame.setVisible(true);
    }



}
