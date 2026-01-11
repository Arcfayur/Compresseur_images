package fr.iutfbleau.PIF;
import java.awt.*;
import javax.swing.*;

public class JImagePIF extends JPanel {

    private Image image;
    public int posX;
    public int posY;
    
    public JImagePIF(Image img) {
        this.image = img;
        this.posX = 0;
        this.posY = 0;
    }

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

    public int getPosX() {
        return this.posX;
    }

    public int getPosY() {
        return this.posY;
    }

    public void setPosX(int x) {
        this.posX = x;
    }

    public void setPosY(int y) {
        this.posY = y;
    }

    public int getLargeurImage() {
        return this.image.getWidth(null);
    }

    public int getHauteurImage() {
        return this.image.getHeight(null);
    }
}