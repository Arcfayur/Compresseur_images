package fr.iutfbleau.PIF;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class TableDeCodesCanonique {


	private TableDeCodes tableOriginale;
	private EntreeDeTableCanonique[] tableCanonique;


	public TableDeCodesCanonique(TableDeCodes tableOriginale) {
		this.tableOriginale = tableOriginale;
		this.tableCanonique = new EntreeDeTableCanonique[this.tableOriginale.getTable().size()];

		int i = 0;
		for (Map.Entry<Integer, String> entree : tableOriginale.getTable().entrySet()) {
			this.tableCanonique[i] = new EntreeDeTableCanonique(entree.getKey(), entree.getValue());
			i++;
		}

		this.trier();
		this.affecterNouveauxCodes();

		/* for (EntreeDeTableCanonique entree : this.tableCanonique) {
			System.out.println(entree.toString());
		} */

	}


	private void triParLongueurCode() {
		// Tri par sélection 
		int indiceMinimum;
		for (int i = 0; i != this.tableCanonique.length-1; i++) {
			indiceMinimum = i;
			for (int j = i+1; j != this.tableCanonique.length; j++) {
				if (this.tableCanonique[j].getCode().length() < this.tableCanonique[indiceMinimum].getCode().length()) {
					indiceMinimum = j;
				}
			}
			EntreeDeTableCanonique temp = this.tableCanonique[indiceMinimum];
			this.tableCanonique[indiceMinimum] = this.tableCanonique[i];
			this.tableCanonique[i] = temp;
		}
	}

	private void triParValeur() {
		// On stocke les indices du tableau à partir desquels la longueur du code augmente
		List<Integer> indices = new ArrayList<>();	
		indices.add(0);
		int tailleCodeActuelle = this.tableCanonique[0].getCode().length();
		for (int i = 0; i != this.tableCanonique.length; i++) {
			if (this.tableCanonique[i].getCode().length() > tailleCodeActuelle) {
				tailleCodeActuelle = this.tableCanonique[i].getCode().length();
				indices.add(i);
			}

		}

		for (int i = 0; i != indices.size()-1; i++) {
			Arrays.sort(this.tableCanonique, indices.get(i), indices.get(i+1));
		}
		Arrays.sort(this.tableCanonique, indices.get(indices.size()-1), this.tableCanonique.length);
	}

	private void trier() {
		this.triParLongueurCode();
		this.triParValeur();

	}

	private void affecterNouveauxCodes() {
		int code = 0;
		int longueurPrecedente = this.tableCanonique[0].getCode().length();

		for (int i = 0; i < this.tableCanonique.length; i++) {
			int longueurActuelle = this.tableCanonique[i].getCode().length();

			code <<= (longueurActuelle - longueurPrecedente);

			String binaire = Integer.toBinaryString(code);

			while (binaire.length() < longueurActuelle) {
				binaire = "0" + binaire;
			}

			this.tableCanonique[i].setCode(binaire);

			code++;
			longueurPrecedente = longueurActuelle;
		}
	}

	public EntreeDeTableCanonique[] getCodesCanoniques() {
		return this.tableCanonique;
	}

	public String[] getCodesCanoniquesString() {
		String[] aRenvoyer = new String[256];
		Arrays.fill(aRenvoyer, "0");

		for (EntreeDeTableCanonique e : this.tableCanonique) {
			aRenvoyer[e.getValeur()] = e.getCode();
		}

		return aRenvoyer;
  	}


}

