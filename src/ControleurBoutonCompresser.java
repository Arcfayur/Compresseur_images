package fr.iutfbleau.PIF;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControleurBoutonCompresser implements ActionListener {


    private String nomFichier;
    private TableDeCodesCanonique tableRouge;
    private TableDeCodesCanonique tableVert;
    private TableDeCodesCanonique tableBleu;
    private FenetreConvertisseur fenetre;
    private String sortie;

    public ControleurBoutonCompresser(String nomFichier, TableDeCodesCanonique tableRouge, TableDeCodesCanonique tableVert, TableDeCodesCanonique tableBleu, FenetreConvertisseur fenetre, String sortie) {
        this.nomFichier = nomFichier;
        this.tableRouge = tableRouge;
        this.tableVert = tableVert;
        this.tableBleu = tableBleu;
        this.fenetre = fenetre;
        this.sortie = sortie;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println(this.sortie);
        if (this.sortie == null) {
            CreateurFichierPIF.creerFichierPIF(this.nomFichier, this.tableRouge, this.tableVert, this.tableBleu, this.fenetre);
        } else {
            CreateurFichierPIF.creerFichierPIF(this.nomFichier, this.tableRouge, this.tableVert, this.tableBleu, this.sortie);
        }
        this.fenetre.dispose();
    }
}
