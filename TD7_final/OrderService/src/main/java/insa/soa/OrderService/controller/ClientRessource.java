package insa.soa.OrderService.controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import insa.soa.OrderService.model.Client;

@RestController
public class ClientRessource {
	
	private static ArrayList<Client> clientList = new ArrayList<Client>();
	
	public static ArrayList<Client> clientList() {
		return clientList;
	}

	@GetMapping("/clients")
	public ArrayList<Client> nbClients() {
		return clientList;
	}
	
	@GetMapping(value="/clients/{id}")
	public Client infosClient(@PathVariable int id) {
		for (Client c : clientList) {
			if (c.getId() == id) {
				return c;
			}
		}
		return null;
	}
	
	@PostMapping("/clients/add")
	public Client addClient(@RequestBody Client client) {
		clientList.add(client);
		return client;
	}
	
	@DeleteMapping(value="/clients/remove/{id}")
	public Client removeClient(@PathVariable int id) {
		for (Client c : clientList) {
			if (c.getId() == id) {
				clientList.remove(c);
				return c;
			}
		}
		return null;
	}
	
	@PutMapping("/clients/update/{id}")
	public Client updateClient(@PathVariable int id, @RequestBody Client nvClient) {
		for (Client c : clientList) {
			if (c.getId() == id) {
				c.setNom(nvClient.getNom());
				return c;
			}
		}
		return null;
	}
}
