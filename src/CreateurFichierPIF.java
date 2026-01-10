package fr.iutfbleau.PIF;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.JFileChooser;


public class CreateurFichierPIF {

    public static void creerFichierPIF(String nomFichier, String sortie) {
        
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

        System.out.println("Tables canoniques prêtes.");
        System.out.println("Création du fichier...");

        try {
            File fichier = new File(nomFichier);
            DataOutputStream flux = new DataOutputStream(new FileOutputStream(sortie + fichier.getName().split("\\.")[0] + ".pif"));

            try {
                flux.writeShort((short) image.getWidth());
                flux.writeShort((short) image.getHeight());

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
                longueurs = new byte[256];

                for (EntreeDeTableCanonique e : entreesVertes) {
                    longueurs[e.getValeur()] = (byte) e.getCode().length();
                }

                for (int i = 0; i < 256; i++) {
                    flux.writeByte(longueurs[i]);
                }

                // Remplissage table canonique bleue
                longueurs = new byte[256];

                for (EntreeDeTableCanonique e : entreesBleues) {
                    longueurs[e.getValeur()] = (byte) e.getCode().length();
                }

                for (int i = 0; i < 256; i++) {
                    flux.writeByte(longueurs[i]);
                }

                // Remplissage des pixels
                Map<Integer, String> dictRouge = new HashMap<>();
                Map<Integer, String> dictVert = new HashMap<>();
                Map<Integer, String> dictBleu = new HashMap<>();

                for (EntreeDeTableCanonique e : entreesRouges) {
                    dictRouge.put(e.getValeur(), e.getCode());
                }

                for (EntreeDeTableCanonique e : entreesVertes) {
                    dictVert.put(e.getValeur(), e.getCode());
                }

                for (EntreeDeTableCanonique e : entreesBleues) {
                    dictBleu.put(e.getValeur(), e.getCode());
                }

                int longueurImage = image.getWidth();
                int hauteurImage = image.getHeight();

                int tampon = 0;
                int nbBits = 0;
                byte[] tamponOctets = new byte[100000];
                int indice = 0;

                for (int i = 0; i < hauteurImage; i++) {
                    for (int j = 0; j < longueurImage; j++) {
                        Color pixel = new Color(image.getRGB(j, i));

                        String[] codes = {dictRouge.get(pixel.getRed()), dictVert.get(pixel.getGreen()), dictBleu.get(pixel.getBlue())};

                        for (String code : codes) {
                            for (int k = 0; k < code.length(); k++) {
                                tampon <<= 1; // on décale d'un bit
                                // et on ajoute 0 ou 1 en fonction du code canonique
                                if (code.charAt(k) == '1') {
                                    tampon |= 1;
                                } else {
                                    tampon |= 0;
                                }

                                nbBits++;

                                // si on a 8 bits, on ajoute au tableau de tampons
                                if (nbBits == 8) {
                                    // si le tableau est plein, on double sa taille
                                    if (indice == tamponOctets.length) {
                                        tamponOctets = Arrays.copyOf(tamponOctets, tamponOctets.length * 2);
                                    }

                                    tamponOctets[indice++] = (byte) tampon;
                                    tampon = 0;
                                    nbBits = 0;
                                }
                            }
                        }
                    }
                }

                // si il reste des bits à écrire, on les ajoute 
                if (nbBits > 0) {
                    tampon <<= (8 - nbBits);
                    if (indice == tamponOctets.length) {
                        tamponOctets = Arrays.copyOf(tamponOctets, tamponOctets.length * 2);
                    }
                    tamponOctets[indice++] = (byte) tampon;
                }

                flux.write(tamponOctets, 0, indice);
                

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

        System.out.println("Fichier converti.");

    }


    public static void creerFichierPIF(String nomFichier) {
        JFileChooser choixSortie = new JFileChooser();
        int sortie = choixSortie.showOpenDialog(null); 

        if (sortie == JFileChooser.APPROVE_OPTION) {
            CreateurFichierPIF.creerFichierPIF(choixSortie.getSelectedFile().getPath(), choixSortie.getSelectedFile().getPath());
        }
    }


    public static void creerFichierPIF() {
        JFileChooser choixImage = new JFileChooser();
        int imageChoisie = choixImage.showOpenDialog(null);

        JFileChooser choixSortie = new JFileChooser();
        int sortie = choixSortie.showOpenDialog(null); 

        if (imageChoisie == JFileChooser.APPROVE_OPTION) {
            if (sortie == JFileChooser.APPROVE_OPTION) {
                CreateurFichierPIF.creerFichierPIF(choixImage.getSelectedFile().getPath(), choixSortie.getSelectedFile().getPath());
            }
        }
    }

}