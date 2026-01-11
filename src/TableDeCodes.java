package fr.iutfbleau.PIF;
import java.awt.*;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;

/***
 * Classe représentant une table de codes de Huffman.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class TableDeCodes {

	/***
	 * La table de codes
	 */
	private Map<Integer, String> table;

	/***
	 * L'arbre de Huffman
	 */
	private ArbreDeHuffman arbre;



	/***
	 * Constructeur qui crée la table de codes à partir d'un arbre de Huffman.
	 * 
	 * @param arbre l'arbre de Huffman à partir duquel créer la table de codes
	 */
	public TableDeCodes(ArbreDeHuffman arbre) {
		this.table = new HashMap<Integer, String>();

		this.creerTable(arbre.getRacine(), new String(""));
		//System.out.println(this.table.toString());
	}


	/***
	 * Méthode récursive qui remplit la table de codes en parcourant l'arbre de Huffman.
	 * 
	 * @param racine le noeud courant de l'arbre
	 * @param codeAAjouter le code binaire à ajouter pour ce noeud
	 */
	private void creerTable(Noeud racine, String codeAAjouter) {

		if (racine.getFilsGauche() == null && racine.getFilsDroit() == null) {
			this.table.put(racine.getValeur(), codeAAjouter);
		} else {

			if (racine.getFilsGauche() != null) {
				this.creerTable(racine.getFilsGauche(), codeAAjouter + "0");
			}
			
			if (racine.getFilsDroit() != null) {
				this.creerTable(racine.getFilsDroit(), codeAAjouter + "1");
			}
		}
	}


	/***
	 * Renvoie la table de codes.
	 * 
	 * @return la table de codes
	 */
	public Map<Integer, String> getTable() {
		return this.table;
	}


	/***
	 * Renvoie la table de codes sous la forme d'un tableau de chaines de caractères.
	 * 
	 * @return la table de codes
	 */
	public String[] getCodesTable() {
		String[] aRenvoyer = new String[256];
		Arrays.fill(aRenvoyer, "0");

		for (int i = 0; i != 256; i++) {
			if (this.table.get(i) != null) {
				aRenvoyer[i] = this.table.get(i);
			}
		}

		return aRenvoyer;
	}


}