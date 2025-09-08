package com.example.demo.observer;

import com.example.demo.events.Event;
import com.example.demo.model.Order;
import org.springframework.stereotype.Component;

@Component
public class LoggerObserver implements OrderObserver {

    @Override
    public void update(Order order, Event event) {
        System.out.println("LOG: Event " + event.getEventType() + " processed for order " +
                order.getOrderId() + ", new status: " + order.getStatus());
    }
}
