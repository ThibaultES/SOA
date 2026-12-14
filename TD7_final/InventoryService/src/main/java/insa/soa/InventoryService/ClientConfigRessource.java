package insa.soa.InventoryService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientConfigRessource {

    @Value("${server.port}")
    private String serverPort;
    @Value("${db.connection}")
    private String typeConnectionDeDB;
    @Value("${db.host}")
    private String dbHost;
    @Value("${db.port}")
    private String dbPort;

    @GetMapping("/serverPort")
    public String getServerPort() { 
        return serverPort;
    }
    
    @GetMapping("/typeConnectionDeDB")
    public String getTypeConnectionDeDB() {
        return typeConnectionDeDB;
    }

    @GetMapping("/dbHost")
    public String getDbHost() {
        return dbHost;
    }

    @GetMapping("/dbPort")
    public String getDbPort() {
        return dbPort;
    }
}