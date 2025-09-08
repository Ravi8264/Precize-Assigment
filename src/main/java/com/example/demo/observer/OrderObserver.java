package com.example.demo.observer;

import com.example.demo.events.Event;
import com.example.demo.model.Order;

public interface OrderObserver {
    void update(Order order, Event event);
}