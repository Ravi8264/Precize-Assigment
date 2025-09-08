package com.example.demo.runner;

import com.example.demo.service.EventProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class EventProcessorRunner implements CommandLineRunner {

    @Autowired
    private EventProcessor eventProcessor;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== Event-Driven Order Processing System Demo ===");
        System.out.println("Processing events from events.txt file...\n");

        // Process events from the sample file
        eventProcessor.processEventsFromFile("events.txt");

        System.out.println("\n=== Final Order Status ===");
        eventProcessor.getOrders().forEach((orderId, order) -> {
            System.out.println("Order " + orderId + ": " + order.getStatus() +
                    " (Total: $" + order.getTotalAmount() +
                    ", Events: " + order.getEventHistory().size() + ")");
        });

        System.out.println("\n=== Demo Complete ===");
        System.out.println("You can now test the REST API endpoints:");
        System.out.println("- POST /api/orders/process-event (with JSON event body)");
        System.out.println("- POST /api/orders/process-file?filePath=events.txt");
        System.out.println("- GET /api/orders/{orderId}");
        System.out.println("- GET /api/orders (all orders)");
    }
}