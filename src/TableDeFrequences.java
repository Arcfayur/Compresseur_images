package fr.iutfbleau.PIF;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.Arrays;


/***
 * Classe représentant une table de fréquences pour chaque composante RGB d'une image.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class TableDeFrequences {

	/***
	 * Table de fréquences rouge
	 */
	private int[] frequencesRouge;

	/***
	 * Table de fréquences verte
	 */
	private int[] frequencesVert;

	/***
	 * Table de fréquences bleue
	 */
	private int[] frequencesBleu;



	/***
	 * Constructeur qui initialise les tables de fréquences à zéro.
	 */
	public TableDeFrequences() {
		this.frequencesRouge = new int[256];
		this.frequencesVert = new int[256];
		this.frequencesBleu = new int[256];

		Arrays.fill(this.frequencesRouge, 0);
		Arrays.fill(this.frequencesVert, 0);
		Arrays.fill(this.frequencesBleu, 0);
	}
	

	/***
	 * Constructeur qui remplit les tables de fréquences à partir d'une image.
	 * 
	 * @param image l'image à analyser
	 */
	public TableDeFrequences(BufferedImage image) {
		this.frequencesRouge = new int[256];
		this.frequencesVert = new int[256];
		this.frequencesBleu = new int[256];

		Arrays.fill(this.frequencesRouge, 0);
		Arrays.fill(this.frequencesVert, 0);
		Arrays.fill(this.frequencesBleu, 0);

		int longueurImage = image.getWidth();
		int hauteurImage = image.getHeight();

		for (int i = 0; i != longueurImage; i++) {
			for (int j = 0; j != hauteurImage; j++) {
				Color couleurPixel = new Color(image.getRGB(i, j));
				this.frequencesRouge[couleurPixel.getRed()]++;
				this.frequencesVert[couleurPixel.getGreen()]++;
				this.frequencesBleu[couleurPixel.getBlue()]++;
			}
		}
	}


	/***
	 * Renvoie une représentation textuelle de la table de fréquences.
	 * 
	 * @return une chaîne de caractères représentant la table de fréquences
	 */
	public String toString() {
		String aRenvoyer = "";

		aRenvoyer += "+--------+-----------+----------+----------+\n| Valeur | Rouge     | Vert     | Bleu     |\n+--------+-----------+----------+----------+\n";

		for (int i = 0; i != 256; i++) {
			aRenvoyer += "| " + i;

			for (int j = 0; j != (7 - (i + "").length()); j++) {
				aRenvoyer += " ";
			}

			aRenvoyer += "| " + this.frequencesRouge[i];

			for (int j = 0; j != (10 - (this.frequencesRouge[i] + "").length()); j++) {
				aRenvoyer += " ";
			}

			aRenvoyer += "| " + this.frequencesVert[i];

			for (int j = 0; j != (9 - (this.frequencesVert[i] + "").length()); j++) {
				aRenvoyer += " ";
			}

			aRenvoyer += "| " + this.frequencesBleu[i];

			for (int j = 0; j != (9 - (this.frequencesBleu[i] + "").length()); j++) {
				aRenvoyer += " ";
			}

			aRenvoyer += "|\n";
		}

		aRenvoyer += "+--------+-----------+----------+----------+\n";

		return aRenvoyer;
	}


	/***
	 * Renvoie la table de fréquences rouge.
	 * 
	 * @return la table de fréquences rouge
	 */
	public int[] getTableDeFrequencesRouge() {
		return this.frequencesRouge;
	}


	/***
	 * Renvoie la table de fréquences verte.
	 * 
	 * @return la table de fréquences verte
	 */
	public int[] getTableDeFrequencesVert() {
		return this.frequencesVert;
	}


	/***
	 * Renvoie la table de fréquences bleue.
	 * 
	 * @return la table de fréquences bleue
	 */
	public int[] getTableDeFrequencesBleu() {
		return this.frequencesBleu;
	}

	
}