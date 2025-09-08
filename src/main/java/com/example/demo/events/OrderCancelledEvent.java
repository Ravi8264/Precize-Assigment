package com.example.demo.events;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class OrderCancelledEvent extends Event {
    @JsonProperty("orderId")
    private String orderId;

    @JsonProperty("reason")
    private String reason;

    public OrderCancelledEvent() {
        super(null, "OrderCancelled");
    }

    public OrderCancelledEvent(String eventId, LocalDateTime timestamp, String orderId, String reason) {
        super(eventId, "OrderCancelled");
        this.orderId = orderId;
        this.reason = reason;
        this.timestamp = timestamp;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
