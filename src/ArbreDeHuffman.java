package fr.iutfbleau.PIF;
import java.util.Queue;
import java.util.PriorityQueue;

/***
 * Classe représentant un arbre de Huffman construit à partir d'une file de priorité.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class ArbreDeHuffman {

	/***
	 * La racine de l'arbre
	 */
	private Noeud racine;


	/***
	 * Constructeur qui crée l'arbre de Huffman à partir d'une file de priorité.
	 * 
	 * @param fileDePriorite la file de priorité contenant les noeuds à partir desquels construire l'arbre
	 */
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

	/***
	 * Renvoie la racine de l'arbre de Huffman.
	 * 
	 * @return la racine de l'arbre de Huffman
	 */
	public Noeud getRacine() {
		return this.racine;
	} 


}