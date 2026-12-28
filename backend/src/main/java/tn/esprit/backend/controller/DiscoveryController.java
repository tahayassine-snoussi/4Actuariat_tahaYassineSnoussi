package tn.esprit.backend.controller;

import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Shows what the Eureka registry knows: every registered service and the
 * addresses of its instances. Used to demonstrate service discovery.
 */
@RestController
@RequestMapping("/discovery")
public class DiscoveryController {

    private final DiscoveryClient discoveryClient;

    public DiscoveryController(DiscoveryClient discoveryClient) {
        this.discoveryClient = discoveryClient;
    }

    @GetMapping("/services")
    public Map<String, List<String>> services() {
        Map<String, List<String>> result = new TreeMap<>();
        for (String serviceId : discoveryClient.getServices()) {
            List<String> uris = discoveryClient.getInstances(serviceId).stream()
                    .map(instance -> instance.getUri().toString())
                    .toList();
            result.put(serviceId, uris);
        }
        return result;
    }
}
