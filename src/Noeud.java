package fr.iutfbleau.PIF;


/***
 * Classe représentant un noeud dans un arbre de Huffman.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class Noeud implements Comparable<Noeud> {

	/***
	 * La valeur du noeud
	 */
	private Integer valeur;

	/***
	 * La fréquence du noeud
	 */
	private int frequence;

	/***
	 * Le fils gauche du noeud
	 */
	private Noeud filsGauche;

	/***
	 * Le fils droit du noeud
	 */
	private Noeud filsDroit;


	/***
	 * Constructeur qui permet de créer un noeud avec une valeur et une fréquence.
	 *  
	 * @param valeur la valeur du noeud
	 * @param frequence la fréquence du noeud
	 */
	public Noeud(int valeur, int frequence) {
		this.valeur = valeur;
		this.frequence = frequence;
	}

	/***
	 * Constructeur qui permet de créer un noeud avec seulement une fréquence.
	 * 
	 * @param frequence la fréquence du noeud
	 */
	public Noeud(int frequence) {
		this.frequence = frequence;
		this.valeur = null;
	}


	/***
	 * Compare ce noeud avec un autre noeud en fonction de leur fréquence.
	 * 
	 * @param deuxiemeNoeud le noeud à comparer
	 * @return un entier négatif, zéro ou positif si ce noeud est inféreur, égal ou supérieur au deuxième noeud
	 */
	@Override
	public int compareTo(Noeud deuxiemeNoeud) {
		if (this.frequence == deuxiemeNoeud.getFrequence()) {
			return 0;
		}
		if (this.frequence < deuxiemeNoeud.getFrequence()) {
			return -1;
		}
		return 1;
	}


	/***
	 * Renvoie une représentation textuelle du noeud.
	 * 
	 * @return une chaîne de caractères représentant le noeud
	 */
	@Override
	public String toString() {
		if (this.valeur == null) {
			return "_ :" + this.frequence; 
		}
		return this.valeur + " : " + this.frequence;
	}


	/***
	 * Renvoie la valeur du noeud.
	 * 
	 * @return la valeur du noeud
	 */
	public Integer getValeur() {
		return this.valeur;
	}


	/***
	 * Renvoie la fréquence du noeud.
	 * 
	 * @return la fréquence du noeud
	 */
	public int getFrequence() {
		return this.frequence;
	}

	
	/***
	 * Renvoie le fils gauche du noeud.
	 * 
	 * @return le fils gauche du noeud
	 */
	public Noeud getFilsGauche() {
		return this.filsGauche;
	}


	/***
	 * Renvoie le fils droit du noeud.
	 * 
	 * @return le fils droit du noeud
	 */
	public Noeud getFilsDroit() {
		return this.filsDroit;
	}


	/***
	 * Définit la valeur du noeud.
	 * 
	 * @param nouvelleValeur la nouvelle valeur du noeud
	 */
	public void setValeur(int nouvelleValeur) {
		this.valeur = nouvelleValeur;
	}


	/***
	 * Définit la fréquence du noeud.
	 * 
	 * @param nouvelleFrequence la nouvelle fréquence du noeud
	 */
	public void setFrequence(int nouvelleFrequence) {
		this.frequence = nouvelleFrequence;
	}


	/***
	 * Définit le fils gauche du noeud.
	 * 
	 * @param nouveauFilsGauche le nouveau fils gauche du noeud
	 */
	public void setFilsGauche(Noeud nouveauFilsGauche) {
		this.filsGauche = nouveauFilsGauche;
	}


	/***
	 * Définit le fils droit du noeud.
	 * 
	 * @param nouveauFilsDroit le nouveau fils droit du noeud
	 */
	public void setFilsDroit(Noeud nouveauFilsDroit) {
		this.filsDroit = nouveauFilsDroit;
	}


} 