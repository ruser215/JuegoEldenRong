package Juego.Clases;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
//Esta clase esuna clase de ayuda para agregar un fondo al panel
public class FondoPanel extends JPanel {
    private Image imagen;

    public FondoPanel(String rutaImagen) {
        // Cargar la imagen como recurso (funciona si /Imagenes está en src)
        ImageIcon icono = new ImageIcon(rutaImagen);
        this.imagen = icono.getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagen != null) {
            g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
        } else {
            g.setColor(Color.RED);
            g.drawString("No se pudo cargar la imagen", 10, 20);
        }
    }
}
