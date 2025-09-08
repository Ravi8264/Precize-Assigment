package com.example.demo.controller;

import com.example.demo.model.Order;
import com.example.demo.service.EventProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private EventProcessor eventProcessor;

    @PostMapping("/process-event")
    public ResponseEntity<String> processEvent(@RequestBody String jsonEvent) {
        try {
            eventProcessor.processEventFromJson(jsonEvent);
            return ResponseEntity.ok("Event processed successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error processing event: " + e.getMessage());
        }
    }

    @PostMapping("/process-file")
    public ResponseEntity<String> processEventsFromFile(@RequestParam String filePath) {
        try {
            eventProcessor.processEventsFromFile(filePath);
            return ResponseEntity.ok("Events from file processed successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error processing file: " + e.getMessage());
        }
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrder(@PathVariable String orderId) {
        Order order = eventProcessor.getOrder(orderId);
        if (order != null) {
            return ResponseEntity.ok(order);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<Map<String, Order>> getAllOrders() {
        return ResponseEntity.ok(eventProcessor.getOrders());
    }
}