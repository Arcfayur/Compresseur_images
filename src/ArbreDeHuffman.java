package fr.iutfbleau.PIF;
import java.util.Queue;
import java.util.PriorityQueue;


public class ArbreDeHuffman {


	private Noeud racine;


	public ArbreDeHuffman(PriorityQueue fileDePriorite) {

		Noeud n1 = (Noeud) fileDePriorite.poll();
		Noeud n2 = (Noeud) fileDePriorite.poll();

		while (n2 != null) {
			Noeud noeudSomme = new Noeud(n1.getFrequence() + n2.getFrequence());

			noeudSomme.setFilsDroit(n1);
			noeudSomme.setFilsGauche(n2);

			fileDePriorite.add(noeudSomme);

			n1 = (Noeud) fileDePriorite.poll();
			n2 = (Noeud) fileDePriorite.poll();
		}

		this.racine = n1;

	}


	public Noeud getRacine() {
		return this.racine;
	} 


}