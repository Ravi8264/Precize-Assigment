package com.example.demo.observer;

import com.example.demo.events.Event;
import com.example.demo.model.Order;
import org.springframework.stereotype.Component;

@Component
public class AlertObserver implements OrderObserver {

    @Override
    public void update(Order order, Event event) {
        System.out.println("ALERT: Sending alert for Order " + order.getOrderId() +
                ": Status changed to " + order.getStatus());
    }
}
