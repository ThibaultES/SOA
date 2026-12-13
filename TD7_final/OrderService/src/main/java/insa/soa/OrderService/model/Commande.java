package insa.soa.OrderService.model;

public class Commande {

	private static int compteur = 0;
	
	private int id;
	private String objet;
	private int idClient;
	
	public Commande(String objet, int idClient) {
		this.id = compteur;
		this.objet = objet;
		this.idClient = idClient;
		Commande.compteur++;
	}
	
	public static int nbClients() {
		return Commande.compteur;
	}
	
	public int getId() {
		return this.id;
	}
	
	public String getObjet() {
		return this.objet;
	}
	
	public void setObjet(String nvObjet) {
		this.objet = nvObjet;
	}
	
	public int getIdClient() {
		return this.idClient;
	}
}