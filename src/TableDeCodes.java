package fr.iutfbleau.PIF;
import java.awt.*;
import java.util.Map;
import java.util.HashMap;


public class TableDeCodes {


	private Map<Integer, String> table;
	private ArbreDeHuffman arbre;


	public TableDeCodes(ArbreDeHuffman arbre) {
		this.table = new HashMap<Integer, String>();

		this.creerTable(arbre.getRacine(), new String(""));
		//System.out.println(this.table.toString());
	}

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

	public Map<Integer, String> getTable() {
		return this.table;
	}


}