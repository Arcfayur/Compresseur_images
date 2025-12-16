package fr.iutfbleau.PIF;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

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

		this.triParLongueurCode();
		for (EntreeDeTableCanonique entree : this.tableCanonique) {
			System.out.println(entree.toString());
		}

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
		// Conserve le tri fait par longueur de code
		List<Integer> indices = new ArrayList<>();	
	}

}