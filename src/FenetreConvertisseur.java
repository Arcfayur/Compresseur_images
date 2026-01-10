package fr.iutfbleau.PIF;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class FenetreConvertisseur extends JFrame {

    private String sortie;

    public FenetreConvertisseur(String nomFichier) {
        this.setSize(500, 400);
        this.setLocation(100, 100);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BufferedImage image = null;
        try {
            image = ImageIO.read(new File(nomFichier));
            if (image == null) {
                System.err.println("Format d'image non supporté.");
                System.exit(1);
            } 
        } catch (IOException e) {
            System.err.println("Erreur de lecture.");
            System.exit(1);
        }

        FilesDePriorite files = new FilesDePriorite(image);

		ArbreDeHuffman arbreRouge = new ArbreDeHuffman(files.getQueueRouge());
        ArbreDeHuffman arbreVert = new ArbreDeHuffman(files.getQueueVert());
        ArbreDeHuffman arbreBleu = new ArbreDeHuffman(files.getQueueBleu());

		TableDeCodes tableRouge = new TableDeCodes(arbreRouge);
        TableDeCodes tableVert = new TableDeCodes(arbreVert);
        TableDeCodes tableBleu = new TableDeCodes(arbreBleu);

		TableDeCodesCanonique tableRougeCanonique = new TableDeCodesCanonique(tableRouge);
        TableDeCodesCanonique tableVertCanonique = new TableDeCodesCanonique(tableVert);
        TableDeCodesCanonique tableBleuCanonique = new TableDeCodesCanonique(tableBleu);
        
    }
}