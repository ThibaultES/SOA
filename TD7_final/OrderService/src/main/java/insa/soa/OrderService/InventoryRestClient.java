package insa.soa.OrderService;

import java.util.Map;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public class InventoryRestClient {
    private static final String INVENTORY_URL = "http://localhost:8080/InventoryService";

    public int getQuantity(String nom) {
        Client client = ClientBuilder.newClient();
        try {
            Response response = client
                    .target(INVENTORY_URL + "/inventory/quantity/" + nom)
                    .request()
                    .get();

            try {
                if (response.getStatus() != 200) {
                    throw new IllegalStateException(
                            "InventoryService a répondu avec le statut " + response.getStatus());
                }
                return Integer.parseInt(response.readEntity(String.class));
            } finally {
                response.close();
            }
        } finally {
            client.close();
        }
    }

    public void removeQuantity(String nom, int quantite) {
        Client client = ClientBuilder.newClient();
        try {
            Response response = client
                    .target(INVENTORY_URL + "/inventory/remove")
                    .request(MediaType.APPLICATION_JSON)
                    .put(Entity.entity(
                            Map.of("nom", nom, "quantite", Integer.toString(quantite)),
                            MediaType.APPLICATION_JSON_TYPE));

            try {
                if (response.getStatus() != 200) {
                    throw new IllegalStateException(
                            "InventoryService a répondu avec le statut " + response.getStatus());
                }
            } finally {
                response.close();
            }
        } finally {
            client.close();
        }
    }
}