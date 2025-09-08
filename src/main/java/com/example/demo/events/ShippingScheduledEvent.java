package com.example.demo.events;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class ShippingScheduledEvent extends Event {
    @JsonProperty("orderId")
    private String orderId;

    @JsonProperty("shippingDate")
    private LocalDateTime shippingDate;

    public ShippingScheduledEvent() {
        super(null, "ShippingScheduled");
    }

    public ShippingScheduledEvent(String eventId, LocalDateTime timestamp, String orderId, LocalDateTime shippingDate) {
        super(eventId, "ShippingScheduled");
        this.orderId = orderId;
        this.shippingDate = shippingDate;
        this.timestamp = timestamp;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public LocalDateTime getShippingDate() {
        return shippingDate;
    }

    public void setShippingDate(LocalDateTime shippingDate) {
        this.shippingDate = shippingDate;
    }
}
