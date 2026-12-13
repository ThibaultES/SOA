package insa.soa.OrderService.model;

import java.util.ArrayList;

public class Client {

	private static int compteur = 0;
	
	private int id;
	private String nom;
	private ArrayList<Integer> commandes;
	
	public Client(String nom) {
		this.id = compteur;
		this.nom = nom;
		this.commandes = new ArrayList<>();
		Client.compteur++;
	}
	
	public static int nbClients() {
		return Client.compteur;
	}
	
	public int getId() {
		return this.id;
	}
	
	public String getNom() {
		return this.nom;
	}
	
	public void setNom(String nvNom) {
		this.nom = nvNom;
	}
	
	public ArrayList<Integer> getCommandes() {
		return commandes;
	}
	
	public void addCommande(int idCommande) {
		commandes.add(idCommande);
	}
	
	public int removeCommande(int idCommande) {
		for (int c : commandes) {
			if (c == idCommande) {
				commandes.remove(c);
				return c;
			}
		}
		return -1;
	}
}
