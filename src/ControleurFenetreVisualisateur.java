package fr.iutfbleau.PIF;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;


public class ControleurFenetreVisualisateur implements MouseListener, MouseMotionListener {

    private JImagePIF imagePif;
    private int ancienneSourisX;
    private int ancienneSourisY;

    public ControleurFenetreVisualisateur(JImagePIF imagePif) {
        this.imagePif = imagePif;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        ancienneSourisX = e.getX();
        ancienneSourisY = e.getY();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        int deplacementX = e.getX() - ancienneSourisX;
        int deplacementY = e.getY() - ancienneSourisY;

        // 2. Calcul de la nouvelle position théorique
        int nouveauX = imagePif.getPosX() + deplacementX;
        int nouveauY = imagePif.getPosY() + deplacementY;

        // 3. Gestion des limites (Clamping)
        // On ne veut pas bouger si l'image est plus petite que la fenêtre (car elle est centrée)
        // Et on ne veut pas "tirer" l'image trop loin et voir du gris.

        // --- HORIZONTAL ---
        if (imagePif.getWidth() < imagePif.getLargeurImage()) {
            // Le X maximum est 0 (le bord gauche de l'image touche le bord gauche de la fenetre)
            if (nouveauX > 0) nouveauX = 0;
            
            // Le X minimum est (largeurFenetre - largeurImage) -> bord droit contre bord droit
            int minX = imagePif.getWidth() - imagePif.getLargeurImage();
            if (nouveauX < minX) nouveauX = minX;
            
            imagePif.setPosX(nouveauX);
        }

        // --- VERTICAL ---
        if (imagePif.getHeight() < imagePif.getHauteurImage()) {
            // Pareil pour Y
            if (nouveauY > 0) nouveauY = 0;

            int minY = imagePif.getHeight() - imagePif.getHauteurImage();
            if (nouveauY < minY) nouveauY = minY;

            imagePif.setPosY(nouveauY);
        }

        // 4. Mise à jour pour la suite
        ancienneSourisX = e.getX();
        ancienneSourisY = e.getY();

        imagePif.repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }
}