package com.example.demo.service;

import com.example.demo.events.*;
import com.example.demo.model.Order;
import com.example.demo.model.OrderStatus;
import com.example.demo.observer.OrderObserver;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EventProcessor {
    private Map<String, Order> orders;
    private List<OrderObserver> observers;
    private ObjectMapper objectMapper;

    @Autowired
    public EventProcessor(List<OrderObserver> observers) {
        this.orders = new HashMap<>();
        this.observers = observers;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    public void processEvent(Event event) {
        try {
            Order order = null;
            if (event instanceof OrderCreatedEvent) {
                OrderCreatedEvent oce = (OrderCreatedEvent) event;
                order = new Order(oce.getOrderId(), oce.getCustomerId(),
                        oce.getItems(), oce.getTotalAmount());
                orders.put(order.getOrderId(), order);
            } else if (event instanceof PaymentReceivedEvent) {
                PaymentReceivedEvent pre = (PaymentReceivedEvent) event;
                order = orders.get(pre.getOrderId());
                if (order != null) {
                    if (pre.getAmountPaid() >= order.getTotalAmount()) {
                        order.setStatus(OrderStatus.PAID);
                    } else {
                        order.setStatus(OrderStatus.PARTIALLY_PAID);
                    }
                }
            } else if (event instanceof ShippingScheduledEvent) {
                ShippingScheduledEvent sse = (ShippingScheduledEvent) event;
                order = orders.get(sse.getOrderId());
                if (order != null) {
                    order.setStatus(OrderStatus.SHIPPED);
                }
            } else if (event instanceof OrderCancelledEvent) {
                OrderCancelledEvent oce = (OrderCancelledEvent) event;
                order = orders.get(oce.getOrderId());
                if (order != null) {
                    order.setStatus(OrderStatus.CANCELLED);
                }
            } else {
                System.out.println("Warning: Unknown event type: " + event.getEventType());
                return;
            }

            if (order != null) {
                order.addEvent(event);
                notifyObservers(order, event);
            }
        } catch (Exception e) {
            System.out.println("Error processing event: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void notifyObservers(Order order, Event event) {
        for (OrderObserver observer : observers) {
            observer.update(order, event);
        }
    }

    // JSON parsing and event ingestion
    public void processEventsFromFile(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                Event event = parseJsonEvent(line);
                if (event != null) {
                    processEvent(event);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading event file: " + e.getMessage());
        }
    }

    private Event parseJsonEvent(String json) {
        try {
            // Parse the JSON to get event type first
            com.fasterxml.jackson.databind.JsonNode jsonNode = objectMapper.readTree(json);
            String eventType = jsonNode.get("eventType").asText();

            switch (eventType) {
                case "OrderCreated":
                    return objectMapper.readValue(json, OrderCreatedEvent.class);
                case "PaymentReceived":
                    return objectMapper.readValue(json, PaymentReceivedEvent.class);
                case "ShippingScheduled":
                    return objectMapper.readValue(json, ShippingScheduledEvent.class);
                case "OrderCancelled":
                    return objectMapper.readValue(json, OrderCancelledEvent.class);
                default:
                    System.out.println("Warning: Unsupported event type: " + eventType);
                    return null;
            }
        } catch (Exception e) {
            System.out.println("Error parsing JSON: " + e.getMessage());
            System.out.println("JSON: " + json);
            return null;
        }
    }

    public Map<String, Order> getOrders() {
        return orders;
    }

    public Order getOrder(String orderId) {
        return orders.get(orderId);
    }

    public void processEventFromJson(String jsonEvent) {
        Event event = parseJsonEvent(jsonEvent);
        if (event != null) {
            processEvent(event);
        }
    }
}