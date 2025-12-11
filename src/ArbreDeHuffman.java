package fr.iutfbleau.PIF;
import java.util.Queue;
import java.util.PriorityQueue;


public class ArbreDeHuffman {


	private Noeud racine;


	public ArbreDeHuffman(PriorityQueue<Noeud> fileDePriorite) {

		while (fileDePriorite.size() > 1) {
			Noeud n1 = fileDePriorite.poll();
			Noeud n2 = fileDePriorite.poll();

			Noeud noeudSomme = new Noeud(n1.getFrequence() + n2.getFrequence());

			noeudSomme.setFilsGauche(n1);
			noeudSomme.setFilsDroit(n2);

			fileDePriorite.add(noeudSomme);
		}

		this.racine = fileDePriorite.poll();

	}


	public Noeud getRacine() {
		return this.racine;
	} 


}