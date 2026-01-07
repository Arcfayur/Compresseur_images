package fr.iutfbleau.PIF;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class CreateurFichierPIF {

    public static void creerFichierPIF(String nomFichier) {
        try {
            BufferedImage image = ImageIO.read(new File(nomFichier));
            if (image == null) {
                System.err.println("Format d'image non supporté.");
                System.exit(1);
            } 
        } catch (IOException e) {
            System.err.println("Erreur de lecture.");
            System.exit(1);
        }

        FilesDePriorite files = new FilesDePriorite(nomFichier);

		ArbreDeHuffman arbreRouge = new ArbreDeHuffman(files.getQueueRouge());
        ArbreDeHuffman arbreVert = new ArbreDeHuffman(files.getQueueVert());
        ArbreDeHuffman arbreBleu = new ArbreDeHuffman(files.getQueueBleu());

		TableDeCodes tableRouge = new TableDeCodes(arbreRouge);
        TableDeCodes tableVert = new TableDeCodes(arbreVert);
        TableDeCodes tableBleu = new TableDeCodes(arbreBleu);

		TableDeCodesCanonique tableRougeCanonique = new TableDeCodesCanonique(tableRouge);
        TableDeCodesCanonique tableVertCanonique = new TableDeCodesCanonique(tableVert);
        TableDeCodesCanonique tableBleuCanonique = new TableDeCodesCanonique(tableBleu);

        System.out.println("Tables canoniques finies");
    }

    public static void creerFichierPIF() {

    }
}