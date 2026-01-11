package fr.iutfbleau.PIF;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


/***
 * Contrôleur pour le bouton de compression dans la fenêtre de conversion.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class ControleurBoutonCompresser implements ActionListener {

    /***
     * le nom du fichier image à compresser
     */
    private String nomFichier;

    /***
     * la table de codes canoniques pour la composante rouge
     */
    private TableDeCodesCanonique tableRouge;

    /***
     * la table de codes canoniques pour la composante verte
     */
    private TableDeCodesCanonique tableVert;

    /***
     * la table de codes canoniques pour la composante bleue
     */
    private TableDeCodesCanonique tableBleu;

    /***
     * la fenêtre de conversion associée à ce contrôleur
     */
    private FenetreConvertisseur fenetre;

    /***
     * le nom du fichier de sortie
     */
    private String sortie;



    /***
     * Constructeur du contrôleur avec les paramètres nécessaires à la compression.
     * 
     * @param nomFichier le nom du fichier image à compresser
     * @param tableRouge la table de codes canoniques pour la composante rouge
     * @param tableVert la table de codes canoniques pour la composante verte
     * @param tableBleu la table de codes canoniques pour la composante bleue
     * @param fenetre la fenêtre de conversion associée
     * @param sortie le nom du fichier de sortie
     */
    public ControleurBoutonCompresser(String nomFichier, TableDeCodesCanonique tableRouge, TableDeCodesCanonique tableVert, TableDeCodesCanonique tableBleu, FenetreConvertisseur fenetre, String sortie) {
        this.nomFichier = nomFichier;
        this.tableRouge = tableRouge;
        this.tableVert = tableVert;
        this.tableBleu = tableBleu;
        this.fenetre = fenetre;
        this.sortie = sortie;
    }


    /***
     * Méthode appelée lorsque le bouton de compression est cliqué. Elle crée le fichier PIF en utilisant les tables de codes canoniques.
     * 
     * @param e l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (this.sortie == null) {
            CreateurFichierPIF.creerFichierPIF(this.nomFichier, this.tableRouge, this.tableVert, this.tableBleu, this.fenetre);
        } else {
            CreateurFichierPIF.creerFichierPIF(this.nomFichier, this.tableRouge, this.tableVert, this.tableBleu, this.sortie);
        }
        this.fenetre.dispose();
    }
}
