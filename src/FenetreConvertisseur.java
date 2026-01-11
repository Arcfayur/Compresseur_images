package fr.iutfbleau.PIF;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;


/***
 * Classe représentant une fenêtre permettant de consulter les tables de fréquences, de codes initiaux et de codes canoniques
 * pour chaque composante RGB d'une image et de convertir cette image en fichier .pif.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class FenetreConvertisseur extends JFrame {

    /***
     * Constructeur qui crée une fenêtre de conversion pour une image donnée. La fenêtre affiche chaque table et un bouton pour compresser l'image,
     * ainsi qu'un affichage (réduit si besoin) de l'image à compresser.
     * 
     * @param nomFichier le nom du fichier d'entrée
     * @param sortie le nom du fichier de sortie
     */
    public FenetreConvertisseur(String nomFichier, String sortie) {

        if (nomFichier.equals("")) {
            JFileChooser choixFichier = new JFileChooser();
            int fichierChoisi = choixFichier.showOpenDialog(null);
            if (fichierChoisi == JFileChooser.APPROVE_OPTION) {
                nomFichier = choixFichier.getSelectedFile().getAbsolutePath();
            } else {
                System.exit(0);
            }
        }
        this.setSize(900, 730);
        this.setLocation(200, 200);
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

        this.setLayout(new BorderLayout());

        // IMAGE
        double ratioReduction = Math.min(600.0 / image.getWidth(), 250.0 / image.getHeight());
        Image imageReduite = image.getScaledInstance((int) (image.getWidth() * ratioReduction), (int) (image.getHeight() * ratioReduction), Image.SCALE_SMOOTH);
        JLabel labelImage = new JLabel(new ImageIcon(imageReduite));
        labelImage.setBorder(new EmptyBorder(40, 20, 20, 20));
        this.add(labelImage, BorderLayout.NORTH);

        // BOUTON COMPRESSION
        JPanel panneauCompresser = new JPanel();
        panneauCompresser.setLayout(new FlowLayout());
        JButton compresser = new JButton("Compresser");
        compresser.setFont(new Font("Arial", Font.PLAIN, 20));
        compresser.setFocusPainted(false);
        compresser.addActionListener(new ControleurBoutonCompresser(nomFichier, tableRougeCanonique, tableVertCanonique, tableBleuCanonique, this, sortie));
        panneauCompresser.add(compresser);
        this.add(panneauCompresser, BorderLayout.CENTER);

        // TABLES

        JPanel contenuTables = new JPanel(new GridLayout(1, 3, 10, 0));

        String[] titres = { "Table Rouge", "Table Vert", "Table Bleu" };
        TableDeFrequences frequences = files.getTableDeFrequences();
        int[][] tablesFrequences = { frequences.getTableDeFrequencesRouge(), frequences.getTableDeFrequencesVert(), frequences.getTableDeFrequencesBleu()};
        String[][] tablesInitiales = {tableRouge.getCodesTable(), tableVert.getCodesTable(), tableBleu.getCodesTable()};
        String[][] tablesCanoniques = {tableRougeCanonique.getCodesCanoniquesString(), tableVertCanonique.getCodesCanoniquesString(), tableBleuCanonique.getCodesCanoniquesString()};
        Color[] couleurs = { Color.RED, Color.GREEN, Color.BLUE};

        for (int j = 0; j < 3; j++) {
            JPanel panneau = new JPanel(new BorderLayout(0, 5));

            JLabel label = new JLabel(titres[j], JLabel.CENTER);
            label.setFont(new Font("Consolas", Font.BOLD, 18));
            label.setForeground(couleurs[j]);
            panneau.add(label, BorderLayout.NORTH);

            JPanel table = new JPanel(new GridLayout(257, 4));
            table.add(new JLabel("Valeur"));
            table.add(new JLabel("Fréquence"));
            table.add(new JLabel("Code Initial"));
            table.add(new JLabel("Code canonique"));
            for (int i = 0; i < 256; i++) {
                // valeurs
                JLabel valeur = new JLabel("" + i);
                valeur.setBorder(new LineBorder(new Color(125, 125, 125), 1));
                if (i % 2 == 1) {
                    valeur.setOpaque(true);
                    valeur.setBackground(new Color(230, 230, 230));
                }
                table.add(valeur);

                // fréquences
                JLabel frequence = new JLabel("" + tablesFrequences[j][i]);
                frequence.setBorder(new LineBorder(new Color(150, 150, 150), 1));
                if (i % 2 == 1) {
                    frequence.setOpaque(true);
                    frequence.setBackground(new Color(230, 230, 230));
                }
                table.add(frequence);

                // codes initiaux
                JLabel codeInitial = new JLabel("" + tablesInitiales[j][i]);
                codeInitial.setBorder(new LineBorder(new Color(150, 150, 150), 1)); 
                if (i % 2 == 1) {
                    codeInitial.setOpaque(true);
                    codeInitial.setBackground(new Color(230, 230, 230));
                }
                table.add(codeInitial);

                // codes canoniques
                JLabel codeCanonique = new JLabel("" + tablesCanoniques[j][i]);
                codeCanonique.setBorder(new LineBorder(new Color(150, 150, 150), 1)); 
                if (i % 2 == 1) {
                    codeCanonique.setOpaque(true);
                    codeCanonique.setBackground(new Color(230, 230, 230));
                }
                table.add(codeCanonique);

            }

            JScrollPane scroll = new JScrollPane(table, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            panneau.add(scroll, BorderLayout.CENTER);

            contenuTables.add(panneau);
        }

        JPanel panneauTablesGlobal = new JPanel(new BorderLayout());
        panneauTablesGlobal.add(contenuTables, BorderLayout.CENTER);
        panneauTablesGlobal.setPreferredSize(new Dimension(900, 300));
        this.add(panneauTablesGlobal, BorderLayout.SOUTH);
                
    }


    /***
     * Constructeur qui ouvre une fenêtre de conversion sans qu'un fichier de sortie ne soit spécifié.
     * 
     * @param nomFichier le nom du fichier d'entrée
     */
    public FenetreConvertisseur (String nomFichier) {
        this(nomFichier, null);
    }

    /***
     * Constructeur qui ouvre une fenêtre de conversion sans qu'aucun fichier d'entrée ni de sortie ne soit spécifié.
     */
    public FenetreConvertisseur() {
        this("");
    }
}