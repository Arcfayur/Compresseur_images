package fr.iutfbleau.PIF;
import java.util.Arrays;

public class MainConvertisseur {

	public static void main(String[] args) {
		FenetreConvertisseur fenetre = null;
		if (args.length >= 2) {
			//fenetre = new FenetreConvertisseur(args[0], args[1]);
        } else if (args.length == 1) {
			fenetre = new FenetreConvertisseur(args[0]);
        } else {
            //fenetre = new FenetreConvertisseur();
        }
		fenetre.setVisible(true);
	}

}