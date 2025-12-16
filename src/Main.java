package fr.iutfbleau.PIF;

public class Main {

	public static void main(String[] args) {
		FilesDePriorite files = new FilesDePriorite(args[0]);
		ArbreDeHuffman arbreRouge = new ArbreDeHuffman(files.getQueueRouge());
		TableDeCodes tableRouge = new TableDeCodes(arbreRouge);
		TableDeCodesCanonique tableRougeCanonique = new TableDeCodesCanonique(tableRouge);
	}

}