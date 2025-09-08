package com.example.demo.events;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class PaymentReceivedEvent extends Event {
    @JsonProperty("orderId")
    private String orderId;

    @JsonProperty("amountPaid")
    private double amountPaid;

    public PaymentReceivedEvent() {
        super(null, "PaymentReceived");
    }

    public PaymentReceivedEvent(String eventId, LocalDateTime timestamp, String orderId, double amountPaid) {
        super(eventId, "PaymentReceived");
        this.orderId = orderId;
        this.amountPaid = amountPaid;
        this.timestamp = timestamp;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }
}
