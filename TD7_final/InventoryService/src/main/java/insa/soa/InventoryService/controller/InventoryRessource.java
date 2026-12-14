package insa.soa.InventoryService.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import insa.soa.InventoryService.model.Objet;


@RestController
public class InventoryRessource {
	
	private class WaitingCommande {
		public int idCommande;
		public int quantite;
		public String nomObjet;
		
		public WaitingCommande(int idCommande, int quantite, String nomObjet) {
			this.idCommande = idCommande;
			this.quantite = quantite;
			this.nomObjet = nomObjet;
		}
	}
	
	private static ArrayList<WaitingCommande> waitingCommandes = new ArrayList<>();
	
	private static int remplirCommandesEnAttente(String nomObjet, int quantite) {
		int sum = 0;
		for (var c : waitingCommandes) {
			if (c.nomObjet.equals(nomObjet)) {
				if (quantite > 0) {
					if (quantite > c.quantite) {
						quantite -= c.quantite;
						sum += c.quantite;
						waitingCommandes.remove(c);
					}
					else {
						c.quantite -= quantite;
						sum += quantite;
						quantite = 0;
					}
				}
			}
		}
		return sum;
	}
	
	@GetMapping
	public String defaultPage() {
		return "Service d'inventaire";
	}

	public static ArrayList<Objet> inventory = new ArrayList<>();
	
	@GetMapping("/inventory")
	public ArrayList<Objet> getInventaire() {
		return inventory;
	}
	
	@GetMapping("/inventory/{nom}")
	public Objet getObjet(@PathVariable String nom) {
		for (Objet o : inventory) {
			if (o.getNom().equals(nom)) {
				return o;
			}
		}
		return null;
	}
	
	@GetMapping("/inventory/quantity/{nom}")
	public int getQuantity(@PathVariable String nom) {
		for (Objet o : inventory) {
			if (o.getNom().equals(nom)) {
				return o.getQuantite();
			}
		}
		return -1;
	}
	
	@PostMapping("/inventory/add")
	public Objet addObjet(@RequestBody Map<String,String> body) {
		for (Objet o : inventory) {
			String nom = body.get("nom");
			if (o.getNom().equals(nom)) {
				int quantite = o.getQuantite() + Integer.parseInt(body.get("quantite"));
				int enAttente = remplirCommandesEnAttente(nom, quantite);
				o.setQuantite(quantite - enAttente);
				return o;
			}
		}
		Objet nv_obj = new Objet(body.get("nom"), Integer.parseInt(body.get("quantite")));
		inventory.add(nv_obj);
		return nv_obj;
	}
	
	@PutMapping("/inventory/add")
	public Objet addQuantity(@RequestBody Map<String,String> body) {
		for (Objet o : inventory) {
			String nom = body.get("nom");
			if (o.getNom().equals(nom)) {
				int quantite = o.getQuantite() + Integer.parseInt(body.get("quantite"));
				int enAttente = remplirCommandesEnAttente(nom, quantite);
				o.setQuantite(quantite - enAttente);
				return o;
			}
		}
		return null;
	}
	
	@PutMapping("/inventory/remove") 
	public Objet removeQuantity(@RequestBody Map<String,String> body) {
		for (Objet o : inventory) {
			if (o.getNom().equals(body.get("nom"))) {
				int quantite = Integer.parseInt(body.get("quantite"));
				int idCommande = Integer.parseInt(body.get("idCommande"));
				String nomObjet = body.get("nomObjet");
				if (o.getQuantite() < quantite) {
					WaitingCommande wc = new WaitingCommande(idCommande, quantite, nomObjet);
					waitingCommandes.add(wc);
					o.setQuantite(0);
				}
				else {
					o.setQuantite(o.getQuantite() - Integer.parseInt(body.get("quantite")));
				}
				return o;
			}
		}
		
		WaitingCommande wc = new WaitingCommande(Integer.parseInt(body.get("idCommande")), Integer.parseInt(body.get("quantite")), body.get("nom"));
		waitingCommandes.add(wc);
		var map = new HashMap<String, String>();
		map.put("nom", body.get("nom"));
		map.put("quantite", "0");
		addObjet(map);
		return null;
	}
	
	@PutMapping("/inventory/changeQuantity") 
	public Objet updateQuantity( @RequestBody Map<String,String> body) {
		for (Objet o : inventory) {
			String nom = body.get("nom");
			if (o.getNom().equals(nom)) {
				int quantite = Integer.parseInt(body.get("quantite"));
				int enAttente = remplirCommandesEnAttente(nom, quantite);
				o.setQuantite(quantite - enAttente);
				return o;
			}
		}
		return null;
	}
	
	@DeleteMapping("/inventory/delete") 
	public Objet deleteObjet(@RequestBody Map<String,String> body) {
		for (Objet o : inventory) {
			if (o.getNom().equals(body.get("nom"))) {
				inventory.remove(o);
				return o;
			}
		}
		return null;
	}
	
	@PutMapping("/inventory/update/{nom}") 
	public Objet updateObjet(@PathVariable String nom, @RequestBody Map<String,String> body) {
		for (Objet o : inventory) {
			if (o.getNom().equals(nom)) {
				o.setNom(body.get("nom"));
				return o;
			}
		}
		return null;
	}
	
	@GetMapping("/inventory/CommandesEnAttente")
	public ArrayList<WaitingCommande> getWaitingCommandes() {
		return waitingCommandes;
	}
}
