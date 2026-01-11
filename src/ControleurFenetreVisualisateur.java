package fr.iutfbleau.PIF;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

/***
 * Contrôleur pour la fenêtre du visualisateur d'images PIF. Gère le déplacement de l'image via le glisser-déposer de la souris.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class ControleurFenetreVisualisateur implements MouseListener, MouseMotionListener {


    /***
     * L'image PIF affichée dans la fenêtre.
     */
    private JImagePIF imagePif;

    /***
     * Les anciennes coordonnées x de la souris lors du glisser-déposer.
     */
    private int ancienneSourisX;

    /***
     * Les anciennes coordonnées y de la souris lors du glisser-déposer.
     */
    private int ancienneSourisY;



    /***
     * Constructeur du contrôleur avec l'image PIF à contrôler.
     * 
     * @param imagePif l'image PIF à contrôler
     */
    public ControleurFenetreVisualisateur(JImagePIF imagePif) {
        this.imagePif = imagePif;
    }


    /***
     * Méthode appelée lorsque la souris est pressée. Enregistre les coordonnées initiales de la souris.
     * 
     * @param e l'événement de la souris
     */
    @Override
    public void mousePressed(MouseEvent e) {
        ancienneSourisX = e.getX();
        ancienneSourisY = e.getY();
    }


    /***
     * Méthode appelée lorsque la souris est déplacée avec le bouton enfoncé. Met à jour la position de l'image en fonction du déplacement de la souris.
     * 
     * @param e l'événement de la souris
     */
    @Override
    public void mouseDragged(MouseEvent e) {
        int deplacementX = e.getX() - ancienneSourisX;
        int deplacementY = e.getY() - ancienneSourisY;
        int nouveauX = imagePif.getPosX() + deplacementX;
        int nouveauY = imagePif.getPosY() + deplacementY;

        // limites pour ne pas dépasser les bords de l'image
        if (imagePif.getWidth() < imagePif.getLargeurImage()) {
            if (nouveauX > 0) {
                nouveauX = 0;
            }
            
            int minX = imagePif.getWidth() - imagePif.getLargeurImage();

            if (nouveauX < minX) {
                nouveauX = minX;
            } 
            
            imagePif.setPosX(nouveauX);
        }

        if (imagePif.getHeight() < imagePif.getHauteurImage()) {
            if (nouveauY > 0) {
                nouveauY = 0;
            }

            int minY = imagePif.getHeight() - imagePif.getHauteurImage();

            if (nouveauY < minY) {
                nouveauY = minY;
            }

            imagePif.setPosY(nouveauY);
        }

        ancienneSourisX = e.getX();
        ancienneSourisY = e.getY();

        imagePif.repaint();
    }


    /***
     * Méthode appelée lorsque la souris est relâchée. Non utilisée.
     * 
     * @param e l'événement de la souris
     */
    @Override
    public void mouseReleased(MouseEvent e) {
    }


    /***
     * Méthode appelée lorsque la souris est cliquée. Non utilisée.
     * 
     * @param e l'événement de la souris
     */
    @Override
    public void mouseClicked(MouseEvent e) {
    }


    /***
     * Méthode appelée lorsque la souris entre dans la zone de l'image. Non utilisée.
     * 
     * @param e l'événement de la souris
     */
    @Override
    public void mouseEntered(MouseEvent e) {
    }


    /***
     * Méthode appelée lorsque la souris sort de la zone de l'image. Non utilisée.
     * 
     * @param e l'événement de la souris
     */
    @Override
    public void mouseExited(MouseEvent e) {
    }


    /***
     * Méthode appelée lorsque la souris est déplacée sans bouton enfoncé. Non utilisée.
     * 
     * @param e l'événement de la souris
     */
    @Override
    public void mouseMoved(MouseEvent e) {
    }
}