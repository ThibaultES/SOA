package insa.soa.OrderService.controller;

import java.util.ArrayList;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import insa.soa.OrderService.InventoryRestClient;
import insa.soa.OrderService.model.Client;
import insa.soa.OrderService.model.Commande;

@RestController
public class Commanderessource {

	private static ArrayList<Commande> commandeList = new ArrayList<>();
	
	private final InventoryRestClient inventoryClient;

	public Commanderessource(InventoryRestClient inventoryClient) {
		this.inventoryClient = inventoryClient;
	}
	
	public static ArrayList<Commande> commandeList() {
		return commandeList;
	}
	
	private boolean existClient(int idClient) {
		for (Client c : ClientRessource.clientList()) {
			if (c.getId() == idClient) {
				return true;
			}
		}
		return false;
	}
	
	private Client findClient(int idClient) {
		for (Client c : ClientRessource.clientList()) {
			if (c.getId() == idClient) {
				return c;
			}
		}
		return null;
	}
	
	@GetMapping("/commandes")
	public ArrayList<Commande> showCommandes() {
		return commandeList;
	}
	
	@PostMapping(value="/commandes/add/{idClient}")
	public Commande addCommande(@PathVariable int idClient, @RequestBody Map<String,String> body) {
		Client client = findClient(idClient);
		if (client == null) return null;
		String nomObjet = body.get("objet");
		int stock = inventoryClient.getQuantity(nomObjet);
		if (stock < 1) return null;
		Commande commande = new Commande(nomObjet, idClient);
		inventoryClient.removeQuantity(nomObjet, 1, commande.getId());
		commandeList.add(commande);
		client.addCommande(commande.getId());
		return commande;
	}
	
	@GetMapping(value="/commandes/client/{idClient}")
	public ArrayList<Commande> commandesclient(@PathVariable int idClient) {
		if (existClient(idClient) == false) return null;
		ArrayList<Commande> commandesC = new ArrayList<>();
		for (Commande com : commandeList) {
			if (com.getIdClient() == idClient) {
				commandesC.add(com);
			}
		}
		return commandesC;
	}
	
	@DeleteMapping(value="/commandes/remove/{idCommande}")
	public Commande removeCommande(@PathVariable int idCommande) {
		for (Commande com : commandeList) {
			if (com.getId() == idCommande) {
				commandeList.remove(com);
				Client client = findClient(com.getIdClient());
				if (client != null) client.removeCommande(idCommande);
				return com;
			}
		}
		return null;
	}
	
	@PutMapping(value="/commandes/update/{idCommande}")
	public Commande updateCommande(@PathVariable int idCommande, @RequestBody Map<String,String> body) {
		for (Commande com : commandeList) {
			if (com.getId() == idCommande) {
				com.setObjet(body.get("objet"));
				return com;
			}
		}
		return null;
	}
	
	@GetMapping(value="/commandes/stock/{nomObjet}")
	public boolean isStock(@PathVariable String nomObjet) {
		int stock = inventoryClient.getQuantity(nomObjet);
		return stock > 0;
	}
}
