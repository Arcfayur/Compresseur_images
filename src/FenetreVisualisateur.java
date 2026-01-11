package fr.iutfbleau.PIF;
import java.awt.BorderLayout;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class FenetreVisualisateur extends JFrame {

    public FenetreVisualisateur(BufferedImage image) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        int largeur = image.getWidth();
        int hauteur = image.getHeight();
        this.setSize(largeur, hauteur);

        JLabel labelImage = new JLabel(new ImageIcon(image));
        this.setLayout(new BorderLayout());
        this.add(labelImage, BorderLayout.CENTER);
        
    }
}