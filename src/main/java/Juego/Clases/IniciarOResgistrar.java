package Juego.Clases;

import Juego.Partida;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class IniciarOResgistrar {
    private JPanel Principal;

    public IniciarOResgistrar(){
        JFrame InicioRegistro = new JFrame("Elden Ring");
        //Agregar la fotodel fondo
        Principal = new FondoPanel("src/main/resources/Imagenes/o9eghmv4hwt81.jpg");
        InicioRegistro.setContentPane(Principal);
        InicioRegistro.setSize(1000,700);
        InicioRegistro.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        InicioRegistro.setVisible(true);
        InicioRegistro.setLocationRelativeTo(null);
        InicioRegistro.setResizable(false);
        InicioRegistro.setLayout(null);

        JButton iniciar = new JButton("Iniciar Sesión");
        iniciar.setBounds(750,400,150,30);
        iniciar.setBackground(new Color(234, 212, 125));
        InicioRegistro.add(iniciar);

        JButton Resgistrar = new JButton("Registrarse");
        Resgistrar.setBackground(new Color(234, 212, 125));
        Resgistrar.setBounds(750,450,150,30);
        InicioRegistro.add(Resgistrar);

        Resgistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Partida partida = new Partida();


            }
        });








    }


        public static void main(String[] args) {
            SwingUtilities.invokeLater(IniciarOResgistrar::new);
        }


}
