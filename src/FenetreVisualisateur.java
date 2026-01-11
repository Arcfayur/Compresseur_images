package fr.iutfbleau.PIF;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;


/***
 * Classe représentant la fenêtre de visualisation d'une image PIF.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class FenetreVisualisateur extends JFrame {


    /***
     * L'image à afficher
     */
    private BufferedImage image;

    /***
     * La position x de l'image dans la fenêtre
     */
    public int posX;

    /***
     * La position y de l'image dans la fenêtre
     */
    public int posY;



    /***
     * Constructeur qui crée une fenêtre de visualisation pour une image au format PIF donnée.
     * 
     * @param img l'image à afficher
     */
    public FenetreVisualisateur(BufferedImage img) {
        this.image = img;
        this.posX = 0;
        this.posY = 0;
        
        Dimension tailleEcran = Toolkit.getDefaultToolkit().getScreenSize();
        int largeur = Math.min(this.image.getWidth() + 100, tailleEcran.width - 200);
        int hauteur = Math.min(this.image.getHeight() + 100, tailleEcran.height - 200);
        this.setSize(largeur, hauteur);
        this.setLocationRelativeTo(null); 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JImagePIF imagePif = new JImagePIF(this.image);
        this.add(imagePif);

        ControleurFenetreVisualisateur monControleur = new ControleurFenetreVisualisateur(imagePif);
        imagePif.addMouseListener(monControleur);
        imagePif.addMouseMotionListener(monControleur);

        this.setVisible(true);
    }
}