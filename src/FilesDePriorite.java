package fr.iutfbleau.PIF;
import java.util.Queue;
import java.util.PriorityQueue;
import java.util.Arrays;
import java.awt.image.BufferedImage;

public class FilesDePriorite {
	
	private PriorityQueue<Noeud> queueRouge;
	private PriorityQueue<Noeud> queueVert;
	private PriorityQueue<Noeud> queueBleu;
	private TableDeFrequences table;


	public FilesDePriorite(BufferedImage image) {

		this.table = new TableDeFrequences(image);

		System.out.println(this.table);

		this.queueRouge = creerFileDePriorite(table.getTableDeFrequencesRouge());
		this.queueVert = creerFileDePriorite(table.getTableDeFrequencesVert());
		this.queueBleu = creerFileDePriorite(table.getTableDeFrequencesBleu());

	}


	private PriorityQueue<Noeud> creerFileDePriorite(int[] tableDeFrequences) {
		PriorityQueue<Noeud> fileDePriorite = new PriorityQueue<>();

		for (int i = 0; i != tableDeFrequences.length; i++) {
			if (tableDeFrequences[i] > 0) {
				fileDePriorite.add(new Noeud(i, tableDeFrequences[i]));
			}
		}

		return fileDePriorite;
	}


	public PriorityQueue<Noeud> getQueueRouge() {
		return this.queueRouge;
	}


	public PriorityQueue<Noeud> getQueueVert() {
		return this.queueVert;
	}


	public PriorityQueue<Noeud> getQueueBleu() {
		return this.queueBleu;
	}

	public TableDeFrequences getTableDeFrequences() {
		return this.table;
	}

}