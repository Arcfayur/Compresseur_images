package fr.iutfbleau.PIF;


public class EntreeDeTableCanonique implements Comparable<EntreeDeTableCanonique> {


	private int valeur;
	private String code;


	public EntreeDeTableCanonique(int valeur, String code) {
		this.valeur = valeur;
		this.code = code;
	}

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

	public int getValeur() {
		return this.valeur;
	}

	public String getCode() {
		return this.code;
	}

	public void setValeur(int valeur) {
		this.valeur = valeur;
	} 

	public void setCode(String code) {
		this.code = code;
	}

	public String toString() {
		return this.valeur + " : " + this.code;
	}

}
