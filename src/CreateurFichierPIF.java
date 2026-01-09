package fr.iutfbleau.PIF;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.swing.JFileChooser;
import java.io.FileOutputStream;
import java.io.DataOutputStream;


public class CreateurFichierPIF {

    public static void creerFichierPIF(String nomFichier) {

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

        System.out.println("Tables canoniques finies");
        System.out.println("Création du fichier");

        try {
            File fichier = new File(nomFichier);
            DataOutputStream flux = new DataOutputStream(new FileOutputStream(fichier.getName().split("\\.")[0] + ".pif"));

            try {
                flux.writeInt(image.getWidth());
                flux.writeInt(image.getHeight());

                EntreeDeTableCanonique[] entreesRouges = tableRougeCanonique.getCodesCanoniques();
                EntreeDeTableCanonique[] entreesVertes = tableVertCanonique.getCodesCanoniques();
                EntreeDeTableCanonique[] entreesBleues = tableBleuCanonique.getCodesCanoniques();

                byte[] longueurs = new byte[256];

                // Remplissage table canonique rouge
                for (EntreeDeTableCanonique e : entreesRouges) {
                    longueurs[e.getValeur()] = (byte) e.getCode().length();
                }

                for (int i = 0; i < 256; i++) {
                    flux.writeByte(longueurs[i]);
                }

                // Remplissage table canonique verte
                for (EntreeDeTableCanonique e : entreesVertes) {
                    longueurs[e.getValeur()] = (byte) e.getCode().length();
                }

                for (int i = 0; i < 256; i++) {
                    flux.writeByte(longueurs[i]);
                }

                // Remplissage table canonique bleue
                for (EntreeDeTableCanonique e : entreesBleues) {
                    longueurs[e.getValeur()] = (byte) e.getCode().length();
                }

                for (int i = 0; i < 256; i++) {
                    flux.writeByte(longueurs[i]);
                }
                

            } catch (IOException e2) {
                System.err.println("Erreur d'écriture du fichier.");
            }

            try {
                flux.close();
            } catch (IOException e3) {
                System.err.println("Erreur de fermeture du fichier.");
            }

        } catch (IOException e) {
            System.err.println("Erreur de création de fichier");
        }


    }

    public static void creerFichierPIF() {
        JFileChooser choixImage = new JFileChooser();
        int imageChoisie = choixImage.showOpenDialog(null);

        if (imageChoisie == JFileChooser.APPROVE_OPTION) {
            CreateurFichierPIF.creerFichierPIF(choixImage.getSelectedFile().getPath());
        }
    }
}