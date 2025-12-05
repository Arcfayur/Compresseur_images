package fr.iutfbleau.PIF;
import java.awt.*;
import java.io.*;
import java.util.Arrays;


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
	

	public TableDeFrequences(String nomFichier) {
		this.frequencesRouge = new int[256];
		this.frequencesVert = new int[256];
		this.frequencesBleu = new int[256];

		Arrays.fill(this.frequencesRouge, 0);
		Arrays.fill(this.frequencesVert, 0);
		Arrays.fill(this.frequencesBleu, 0);

		try {
			int r,g,b;
			FileInputStream fichier = new FileInputStream(nomFichier);

			while(fichier.available() >= 3) {
				try {

					r = fichier.read();
					g = fichier.read();
					b = fichier.read();

					this.frequencesRouge[r]++;
					this.frequencesVert[g]++;
					this.frequencesBleu[b]++;

				} catch (IOException e2) {
					System.out.println("Erreur d'accès");
				}
			}

			try {
				fichier.close();
			} catch (IOException e3) {
				System.out.println("Erreur de fermeture");
			}
		} catch (IOException e1) {
			System.out.println("Erreur d'ouverture");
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