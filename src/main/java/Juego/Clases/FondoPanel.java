package Juego.Clases;

import javax.swing.*;
import java.awt.*;

public class FondoPanel extends JPanel {
    private Image Imagen;

    public FondoPanel(String RutaImagen){
        Imagen = new ImageIcon(RutaImagen).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (Imagen != null) {
            g.drawImage(Imagen, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
