package fr.iutfbleau.PIF;
import java.util.Arrays;
import java.awt.Color;
import java.awt.image.BufferedImage;


public class TableDeFrequences {


	private int[] frequencesRouge;
	private int[] frequencesVert;
	private int[] frequencesBleu;


	public TableDeFrequences() {
		this.frequencesRouge = new int[256];
		this.frequencesVert = new int[256];
		this.frequencesBleu = new int[256];

		Arrays.fill(this.frequencesRouge, 0);
		Arrays.fill(this.frequencesVert, 0);
		Arrays.fill(this.frequencesBleu, 0);
	}
	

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


	public int[] getTableDeFrequencesRouge() {
		return this.frequencesRouge;
	}


	public int[] getTableDeFrequencesVert() {
		return this.frequencesVert;
	}


	public int[] getTableDeFrequencesBleu() {
		return this.frequencesBleu;
	}

	
}