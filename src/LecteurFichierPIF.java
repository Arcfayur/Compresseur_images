package fr.iutfbleau.PIF;

import java.awt.image.BufferedImage;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.awt.Color;
import java.nio.Buffer;


/***
 * Classe permettant de lire un fichier au format PIF et de reconstituer l'image originale.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class LecteurFichierPIF {

    /***
     * Méthode statique qui lit un fichier PIF et en reconstitue l'image.
     * 
     * @param nomFichier le nom du fichier PIF à lire
     * @return l'image reconstituée
     */
    @SuppressWarnings("unchecked") // Pour le tableau de Map
    public static BufferedImage lireFichierPIF(String nomFichier) {

        BufferedImage image = null;
        if (!nomFichier.endsWith(".pif")) {
            System.err.println("Le fichier spécifié n'est pas un fichier .pif");
        }

        try {
            DataInputStream flux = new DataInputStream(new FileInputStream(nomFichier));

            try {
                // on lit d'abord la largeur et la hauteur de l'image
                short largeur = flux.readShort();
                short hauteur = flux.readShort();

                byte[] longueursRouge = new byte[256];
                byte[] longueursVert = new byte[256];
                byte[] longueursBleu = new byte[256];

                // on lit les tables de longueurs de codes canoniques pour chaque composante
                for (int i = 0; i < 256; i++) {
                    longueursRouge[i] = flux.readByte();
                }

                for (int i = 0; i < 256; i++) {
                    longueursVert[i] = flux.readByte();
                }

                for (int i = 0; i < 256; i++) {
                    longueursBleu[i] = flux.readByte();
                }

                image = new BufferedImage(largeur, hauteur, BufferedImage.TYPE_INT_RGB);

                // on reconstitue les tables de codes canoniques
                Map<String, Integer> tableRouge = LecteurFichierPIF.reconstruireTableCodesCanonique(longueursRouge);
                Map<String, Integer> tableVert = LecteurFichierPIF.reconstruireTableCodesCanonique(longueursVert);
                Map<String, Integer> tableBleu = LecteurFichierPIF.reconstruireTableCodesCanonique(longueursBleu);

                byte[] tamponComplet = new byte[100000]; // on lit par blocs de 100000 octets
                int tailleTampon = flux.read(tamponComplet); 
                int indiceTampon = 0;  
                int bitsRestants = 8;
                int tampon = indiceTampon < tailleTampon ? tamponComplet[indiceTampon++] & 0xFF : 0; // "sous" tampon qui stocke un seul octet

                for (int y = 0; y < hauteur; y++) {
                    for (int x = 0; x < largeur; x++) {
                        int[] rgb = new int[3];
                        Map<String,Integer>[] tables = new Map[]{tableRouge, tableVert, tableBleu};

                        for (int c = 0; c < 3; c++) {
                            String codeActuel = "";
                            while (tables[c].get(codeActuel) == null) {
                                if (bitsRestants == 0) {
                                    if (indiceTampon >= tailleTampon) {
                                        tailleTampon = flux.read(tamponComplet);
                                        indiceTampon = 0;
                                        if (tailleTampon == -1) {
                                            throw new IOException("Fin de fichier inattendue");
                                        } 
                                    }
                                    tampon = tamponComplet[indiceTampon++] & 0xFF;
                                    bitsRestants = 8;
                                }
                                bitsRestants--;
                                int bit = (tampon >> bitsRestants) & 1;
                                codeActuel += bit;
                            }
                            rgb[c] = tables[c].get(codeActuel);
                        }

                        Color couleurPixel = new Color(rgb[0], rgb[1], rgb[2]);
                        image.setRGB(x, y, couleurPixel.getRGB());
                    }
                }

                try {
                    flux.close();
                } catch (IOException e3) {
                    System.err.println("Erreur de fermeture du fichier.");
                    System.exit(1);
                }
            } catch (IOException e2) {
                System.err.println("Erreur de lecture du fichier.");
                System.exit(1);
            }
        } catch (IOException e) {
            System.err.println("Erreur d'ouverture du fichier.");
            System.exit(1);
        }

        return image;
    
    }


    /***
     * Méthode privée qui reconstitue une table de codes canoniques à partir d'un tableau de longueurs de codes.
     * 
     * @param longueurs le tableau des longueurs de codes
     * @return la table de codes canoniques
     */
    private static Map<String, Integer> reconstruireTableCodesCanonique(byte[] longueurs) {
        Map<String, Integer> table = new HashMap<>();
        
        List<EntreeDeTableCanonique> listeEntrees = new ArrayList<>();
        for (int i = 0; i < longueurs.length; i++) {
            if (longueurs[i] > 0) {
                listeEntrees.add(new EntreeDeTableCanonique(i, "" + longueurs[i]));
            }
        }
        
        EntreeDeTableCanonique[] entrees = listeEntrees.toArray(new EntreeDeTableCanonique[0]);

        if (entrees.length == 0) {
            return table;
        } 

        // tri des symboles par longueur de code
        int indiceMinimum;
        for (int i = 0; i < entrees.length - 1; i++) {
            indiceMinimum = i;
            for (int j = i + 1; j < entrees.length; j++) {
                if (Integer.parseInt(entrees[j].getCode()) < Integer.parseInt(entrees[indiceMinimum].getCode())) {
                    indiceMinimum = j;
                }
            }
            EntreeDeTableCanonique temp = entrees[indiceMinimum];
            entrees[indiceMinimum] = entrees[i];
            entrees[i] = temp;
        }

        // tri des symboles de même longueur par valeur croissante
        List<Integer> indices = new ArrayList<>();
        indices.add(0);
        int tailleCodeActuelle = Integer.parseInt(entrees[0].getCode());
        for (int i = 0; i < entrees.length; i++) {
            if (Integer.parseInt(entrees[i].getCode()) > tailleCodeActuelle) {
                tailleCodeActuelle = Integer.parseInt(entrees[i].getCode());
                indices.add(i);
            }
        }

        indices.add(entrees.length); 

        for (int i = 0; i < indices.size() - 1; i++) {
             Arrays.sort(entrees, indices.get(i), indices.get(i+1));
        }

        // affectation des codes binaires
        int code = 0;
        int longueurPrecedente = Integer.parseInt(entrees[0].getCode());

        for (int i = 0; i < entrees.length; i++) {
            int longueurActuelle = Integer.parseInt(entrees[i].getCode());

            code <<= (longueurActuelle - longueurPrecedente);

            String binaire = Integer.toBinaryString(code);

            while (binaire.length() < longueurActuelle) {
                binaire = "0" + binaire;
            }

            table.put(binaire, entrees[i].getValeur());

            code++;
            longueurPrecedente = longueurActuelle;
        }

        return table;
    }
}