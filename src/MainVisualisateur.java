package fr.iutfbleau.PIF;

import javax.swing.JFileChooser;
import java.awt.image.BufferedImage;

public class MainVisualisateur {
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
