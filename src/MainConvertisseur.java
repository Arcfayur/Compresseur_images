package fr.iutfbleau.PIF;
import java.util.Arrays;

public class MainConvertisseur {

	public static void main(String[] args) {
		if (args.length > 0) {
			CreateurFichierPIF.creerFichierPIF(args[0]);
		} else {
			CreateurFichierPIF.creerFichierPIF();
		}
	}

}