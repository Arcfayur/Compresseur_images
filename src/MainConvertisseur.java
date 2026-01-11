package fr.iutfbleau.PIF;
import java.util.Arrays;


/***
 * Classe principale du convertisseur d'images vers le format PIF.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class MainConvertisseur {

	/***
	 * Méthode principale du convertisseur.
	 * 
	 * @param args les arguments de la ligne de commande
	 */
	public static void main(String[] args) {
		FenetreConvertisseur fenetre = null;
		if (args.length >= 2) {
			fenetre = new FenetreConvertisseur(args[0], args[1]);
        } else if (args.length == 1) {
			fenetre = new FenetreConvertisseur(args[0]);
        } else {
            fenetre = new FenetreConvertisseur();
        }
		fenetre.setVisible(true);
	}

}