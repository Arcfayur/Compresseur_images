package fr.iutfbleau.PIF;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;


/***
 * Classe représentant une table de codes canoniques de Huffman.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class TableDeCodesCanonique {


	/***
	 * La table de codes originale
	 */
	private TableDeCodes tableOriginale;

	/***
	 * La table de codes canoniques
	 */
	private EntreeDeTableCanonique[] tableCanonique;



	/***
	 * Constructeur qui crée la table de codes canoniques à partir d'une table de codes initiale.
	 * 
	 * @param tableOriginale la table de codes initiale
	 */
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


	/***
	 * Trie la table de codes canoniques par longueur de code.
	 */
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


	/***
	 * Trie la table de codes canoniques par valeur croissante pour les codes de même longueur.
	 */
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


	/***
	 * Trie la table de codes canoniques par longueur de code puis par valeur croissante.
	 */
	private void trier() {
		this.triParLongueurCode();
		this.triParValeur();

	}


	/***
	 * Affecte de nouveaux codes binaires canoniques à la table de codes.
	 */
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


	/***
	 * Renvoie la table de codes canoniques sous forme de tableau d'entrées.
	 * 
	 * @return la table de codes canoniques
	 */
	public EntreeDeTableCanonique[] getCodesCanoniques() {
		return this.tableCanonique;
	}


	/***
	 * Renvoie la table de codes canoniques sous forme de tableau de chaines de caractères.
	 * 
	 * @return la table de codes canoniques
	 */
	public String[] getCodesCanoniquesString() {
		String[] aRenvoyer = new String[256];
		Arrays.fill(aRenvoyer, "0");

		for (EntreeDeTableCanonique e : this.tableCanonique) {
			aRenvoyer[e.getValeur()] = e.getCode();
		}

		return aRenvoyer;
  	}


}

