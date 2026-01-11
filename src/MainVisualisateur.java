package fr.iutfbleau.PIF;
import javax.swing.JFileChooser;
import java.awt.image.BufferedImage;


/***
 * Classe principale du visualisateur d'images PIF.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class MainVisualisateur {

    /***
     * Méthode principale du visualisateur.
     * 
     * @param args les arguments de la ligne de commande
     */
    public static void main(String[] args) {
        BufferedImage image = null;

        if (args.length == 0) {
            JFileChooser choixImage = new JFileChooser();
            int choix = choixImage.showOpenDialog(null);
            if (choix == JFileChooser.APPROVE_OPTION) {
                image = LecteurFichierPIF.lireFichierPIF(choixImage.getSelectedFile().getAbsolutePath());
            }
        } else {
            image = LecteurFichierPIF.lireFichierPIF(args[0]);
        }

        FenetreVisualisateur fenetre = new FenetreVisualisateur(image);
        fenetre.setVisible(true);
    }
}
