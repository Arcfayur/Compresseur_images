package fr.iutfbleau.PIF;
import java.util.Queue;
import java.util.PriorityQueue;
import java.util.Arrays;
import java.awt.image.BufferedImage;


/***
 * Classe représentant les files de priorité pour chaque fréquence des composantes RGB d'une image.
 * 
 * @author Hicham Cherifi, Wael Atik, Lukas Simoes
 * @version 1.0
 */
public class FilesDePriorite {
	

	/***
	 * File de priorité pour la composante rouge
	 */
	private PriorityQueue<Noeud> queueRouge;


	/***
	 * File de priorité pour la composante verte
	 */
	private PriorityQueue<Noeud> queueVert;


	/***
	 * File de priorité pour la composante bleue
	 */
	private PriorityQueue<Noeud> queueBleu;


	/***
	 * Table de fréquences de toutes les composantes RGB
	 */
	private TableDeFrequences table;



	/***
	 * Constructeur qui crée les files de priorité à partir d'une image.
	 * 
	 * @param image l'image à partir de laquelle créer les files de priorité
	 */
	public FilesDePriorite(BufferedImage image) {

		this.table = new TableDeFrequences(image);

		//System.out.println(this.table);

		this.queueRouge = creerFileDePriorite(table.getTableDeFrequencesRouge());
		this.queueVert = creerFileDePriorite(table.getTableDeFrequencesVert());
		this.queueBleu = creerFileDePriorite(table.getTableDeFrequencesBleu());

	}


	/***
	 * Méthode privée qui crée une file de priorité à partir d'une table de fréquences.
	 * 
	 * @param tableDeFrequences la table de fréquences
	 * @return la file de priorité
	 */
	private PriorityQueue<Noeud> creerFileDePriorite(int[] tableDeFrequences) {
		PriorityQueue<Noeud> fileDePriorite = new PriorityQueue<>();

		for (int i = 0; i != tableDeFrequences.length; i++) {
			if (tableDeFrequences[i] > 0) {
				fileDePriorite.add(new Noeud(i, tableDeFrequences[i]));
			}
		}

		return fileDePriorite;
	}


	/***
	 * Renvoie la file de priorité pour la composante rouge.
	 * 
	 * @return la file de priorité rouge
	 */
	public PriorityQueue<Noeud> getQueueRouge() {
		return this.queueRouge;
	}


	/***
	 * Renvoie la file de priorité pour la composante verte.
	 * 
	 * @return la file de priorité verte
	 */
	public PriorityQueue<Noeud> getQueueVert() {
		return this.queueVert;
	}


	/***
	 * Renvoie la file de priorité pour la composante bleue.
	 * 
	 * @return la file de priorité bleue
	 */
	public PriorityQueue<Noeud> getQueueBleu() {
		return this.queueBleu;
	}


	/***
	 * Renvoie la table de fréquences.
	 * 
	 * @return la table de fréquences
	 */
	public TableDeFrequences getTableDeFrequences() {
		return this.table;
	}

}