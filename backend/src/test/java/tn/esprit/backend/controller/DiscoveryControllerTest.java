package tn.esprit.backend.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.cloud.client.DefaultServiceInstance;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

class DiscoveryControllerTest {

    @Test
    void servicesListsEveryRegisteredInstance() {
        DiscoveryClient client = mock(DiscoveryClient.class);
        List<ServiceInstance> backend = List.of(
                new DefaultServiceInstance("b1", "backend", "10.0.0.5", 8080, false),
                new DefaultServiceInstance("b2", "backend", "10.0.0.6", 8080, false));
        List<ServiceInstance> other = List.of(
                new DefaultServiceInstance("o1", "other", "10.0.0.7", 9090, false));
        when(client.getServices()).thenReturn(List.of("other", "backend"));
        when(client.getInstances("backend")).thenReturn(backend);
        when(client.getInstances("other")).thenReturn(other);

        Map<String, List<String>> result = new DiscoveryController(client).services();

        assertEquals(List.of("backend", "other"), List.copyOf(result.keySet()));
        assertEquals(List.of("http://10.0.0.5:8080", "http://10.0.0.6:8080"), result.get("backend"));
        assertEquals(List.of("http://10.0.0.7:9090"), result.get("other"));
    }

    @Test
    void servicesIsEmptyWhenNothingIsRegistered() {
        DiscoveryClient client = mock(DiscoveryClient.class);
        when(client.getServices()).thenReturn(List.of());

        assertTrue(new DiscoveryController(client).services().isEmpty());
    }
}
