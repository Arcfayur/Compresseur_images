package fr.iutfbleau.PIF;


public class EntreeDeTableCanonique {


	private int valeur;
	private String code;


	public EntreeDeTableCanonique(int valeur, String code) {
		this.valeur = valeur;
		this.code = code;
	}


	public int getValeur() {
		return this.valeur;
	}

	public String getCode() {
		return this.code;
	}

	public String toString() {
		return this.valeur + " : " + this.code;
	}

}
