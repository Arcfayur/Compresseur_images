package fr.iutfbleau.PIF;
import java.awt.*;
import javax.swing.*;


/***
 * Classe représentant un composant graphique pour afficher une image.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class JImagePIF extends JPanel {

    /***
     * L'image à afficher
     */
    private Image image;

    /***
     * La position x de l'image dans le panneau
     */
    public int posX;

    /***
     * La position y de l'image dans le panneau
     */
    public int posY;
    
    
    /***
     * Constructeur qui initialise le composant avec une image.
     * 
     * @param img l'image à afficher
     */
    public JImagePIF(Image img) {
        this.image = img;
        this.posX = 0;
        this.posY = 0;
    }


    /***
     * Méthode de peinture du composant.
     * 
     * @param pinceau le pinceau graphique
     */
    @Override
    protected void paintComponent(Graphics pinceau) {
        Graphics secondPinceau = pinceau.create();
        if (this.isOpaque()) {
            secondPinceau.setColor(this.getBackground());
            secondPinceau.fillRect(0, 0, this.getWidth(), this.getHeight());
        }

        int largeurPanneau = this.getWidth();
        int hauteurPanneau = this.getHeight();
        int largeurImage = image.getWidth(null);
        int hauteurImage = image.getHeight(null);
        int xFinal, yFinal;


        if (largeurPanneau > largeurImage) {
            xFinal = (largeurPanneau - largeurImage) / 2;
        } else {
            xFinal = this.posX;
        }

        if (hauteurPanneau > hauteurImage) {
            yFinal = (hauteurPanneau - hauteurImage) / 2;
        } else {
            yFinal = this.posY;
        }

        secondPinceau.drawImage(image, xFinal, yFinal, this);
    }


    /***
     * Renvoie la position x de l'image dans le panneau.
     * 
     * @return la position x de l'image dans le panneau
     */
    public int getPosX() {
        return this.posX;
    }


    /***
     * Renvoie la position y de l'image dans le panneau.
     * 
     * @return la position y de l'image dans le panneau
     */
    public int getPosY() {
        return this.posY;
    }


    /***
     * Définit la position x de l'image dans le panneau.
     * 
     * @param x la nouvelle position x de l'image dans le panneau
     */
    public void setPosX(int x) {
        this.posX = x;
    }


    /***
     * Définit la position y de l'image dans le panneau.
     * 
     * @param y la nouvelle position y de l'image dans le panneau
     */
    public void setPosY(int y) {
        this.posY = y;
    }


    /***
     * Renvoie la largeur de l'image.
     * 
     * @return la largeur de l'image
     */
    public int getLargeurImage() {
        return this.image.getWidth(null);
    }

    /***
     * Renvoie la hauteur de l'image.
     * 
     * @return la hauteur de l'image
     */
    public int getHauteurImage() {
        return this.image.getHeight(null);
    }
}