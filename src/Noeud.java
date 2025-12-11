package fr.iutfbleau.PIF;

public class Noeud implements Comparable<Noeud> {


	private Integer valeur;
	private int frequence;
	private Noeud filsGauche;
	private Noeud filsDroit;


	public Noeud(int valeur, int frequence) {
		this.valeur = valeur;
		this.frequence = frequence;
	}


	public Noeud(int frequence) {
		this.frequence = frequence;
		this.valeur = null;
	}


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


	public String toString() {
		if (this.valeur == null) {
			return "_ :" + this.frequence; 
		}
		return this.valeur + " : " + this.frequence;
	}


	public Integer getValeur() {
		return this.valeur;
	}


	public int getFrequence() {
		return this.frequence;
	}
	

	public Noeud getFilsGauche() {
		return this.filsGauche;
	}


	public Noeud getFilsDroit() {
		return this.filsDroit;
	}


	public void setValeur(int nouvelleValeur) {
		this.valeur = nouvelleValeur;
	}


	public void setFrequence(int nouvelleFrequence) {
		this.frequence = nouvelleFrequence;
	}


	public void setFilsGauche(Noeud nouveauFilsGauche) {
		this.filsGauche = nouveauFilsGauche;
	}


	public void setFilsDroit(Noeud nouveauFilsDroit) {
		this.filsDroit = nouveauFilsDroit;
	}


} 