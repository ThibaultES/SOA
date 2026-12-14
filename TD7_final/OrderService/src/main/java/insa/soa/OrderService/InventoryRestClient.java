package insa.soa.OrderService;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class InventoryRestClient {

	@Autowired
	private RestTemplate restTemplate;

    public int getQuantity(String nom) {
        Integer quantity = restTemplate.getForObject(
                "http://InventoryService/inventory/quantity/{nom}",
                Integer.class,
                nom
        );

        if (quantity == null) {
            throw new IllegalStateException("InventoryService n'a renvoyé aucune quantité");
        }
        return quantity;
    }

    public void removeQuantity(String nom, int quantite, int idCommande) {
        restTemplate.put(
                "http://InventoryService/inventory/remove",
                Map.of("nom", nom, "quantite", Integer.toString(quantite), "idCommande", idCommande)
        );
    }
}