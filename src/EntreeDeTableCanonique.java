package fr.iutfbleau.PIF;

/***
 * Classe représentant une entrée (un duo "valeur : code") dans une table de codes canoniques.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class EntreeDeTableCanonique implements Comparable<EntreeDeTableCanonique> {

	/***
	 * La valeur liée à cette entrée
	 */
	private int valeur;

	/***
	 * Le code lié à cette entrée
	 */
	private String code;


	/***
	 * Constructeur qui crée une entrée de table canonique avec une valeur et un code donnés.
	 * 
	 * @param valeur la valeur de cette entrée
	 * @param code le code de cette entrée
	 */
	public EntreeDeTableCanonique(int valeur, String code) {
		this.valeur = valeur;
		this.code = code;
	}

	/***
	 * Compare cette entrée avec une autre entrée en fonction de leur valeur.
	 * 
	 * @param deuxiemeEntree l'entrée à comparer
	 * @return un entier négatif, zéro ou positif si cette entrée est inféreure, égale ou supérieure à la deuxième entrée
	 */
	@Override
	public int compareTo(EntreeDeTableCanonique deuxiemeEntree) {
		if (this.getValeur() < deuxiemeEntree.getValeur()) {
			return -1;
		}
		if (this.getValeur() == deuxiemeEntree.getValeur()) {
			return 0;
		}
		else {
			return 1;
		}
	}


	/***
	 * Renvoie la valeur de cette entrée.
	 * 
	 * @return la valeur de cette entrée
	 */
	public int getValeur() {
		return this.valeur;
	}


	/***
	 * Renvoie le code de cette entrée.
	 * 
	 * @return le code de cette entrée
	 */
	public String getCode() {
		return this.code;
	}


	/***
	 * Modifie la valeur de cette entrée.
	 * 
	 * @param valeur la nouvelle valeur
	 */
	public void setValeur(int valeur) {
		this.valeur = valeur;
	} 


	/***
	 * Modifie le code de cette entrée.
	 * 
	 * @param code le nouveau code
	 */
	public void setCode(String code) {
		this.code = code;
	}


	/***
	 * Renvoie une représentation textuelle de cette entrée.
	 * 
	 * @return une chaîne de caractères représentant cette entrée
	 */
	public String toString() {
		return this.valeur + " : " + this.code;
	}

}
