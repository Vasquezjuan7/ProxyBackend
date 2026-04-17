package com.ucc.monitoring.controller;

import com.ucc.monitoring.model.MetricsSummary;
import com.ucc.monitoring.model.ServiceLog;
import com.ucc.monitoring.repository.ServiceLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Controller to handle observability metrics and simulation.
 * Now powered by the H2 Database for real-time audit persistence.
 */
@RestController
@RequestMapping({"/api/metrics", "/metrics"})
@CrossOrigin(origins = "*")
public class MetricsController {

    @Autowired private ProxyController proxyController;
    @Autowired private ServiceLogRepository repository;

    @GetMapping("/summary")
    public MetricsSummary getSummary() {
        List<ServiceLog> logs = repository.findAll();
        Map<String, MetricsSummary.ServiceMetrics> serviceMap = new HashMap<>();

        String[] services = {"INVENTORY", "ORDERS", "PAYMENTS"};
        for (String svc : services) {
            List<ServiceLog> svcLogs = logs.stream()
                .filter(l -> l.getServiceId().equals(svc))
                .collect(Collectors.toList());

            int total = svcLogs.size();
            long errorCount = svcLogs.stream().filter(l -> l.getStatus().equals("ERROR")).count();
            double errorRate = total == 0 ? 0 : (double) errorCount / total * 100;
            long avgDuration = total == 0 ? 0 : (long) svcLogs.stream().mapToLong(ServiceLog::getDurationMs).average().orElse(0);

            serviceMap.put(svc, new MetricsSummary.ServiceMetrics(total, errorRate, avgDuration));
        }

        return new MetricsSummary(serviceMap);
    }

    @GetMapping("/logs")
    public List<ServiceLog> getLogs(
            @RequestParam(required = false) String service,
            @RequestParam(required = false) String status) {
        
        return repository.findAllByOrderByTimestampDesc().stream()
            .filter(l -> service == null || l.getServiceId().equalsIgnoreCase(service))
            .filter(l -> status == null || l.getStatus().equalsIgnoreCase(status))
            .collect(Collectors.toList());
    }

    @PostMapping("/simulate-load")
    public String simulateLoad() {
        String[] services = {"inventory", "orders", "payments"};
        String[] ops = {"query", "update", "delete", "process", "validate"};
        
        Random random = new Random();
        for (int i = 0; i < 50; i++) {
            String svc = services[random.nextInt(services.length)];
            String op = ops[random.nextInt(ops.length)];
            
            try {
                if (svc.equals("inventory")) proxyController.inventory(op, null);
                else if (svc.equals("orders")) proxyController.orders(op, null);
                else if (svc.equals("payments")) proxyController.payments(op, Map.of("amount", 100 + random.nextInt(1000)));
            } catch (Exception ignored) {}
        }
        return "Simulated 50 calls across all services. Check the H2 Console for DB verification.";
    }
}
