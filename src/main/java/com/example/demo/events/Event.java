package com.example.demo.events;

import java.time.LocalDateTime;

// hatchling: This code includes observer pattern and event processing
public abstract class Event {
    protected String eventId;
    protected LocalDateTime timestamp;
    protected String eventType;

    public Event() {
        this.timestamp = LocalDateTime.now();
    }

    public Event(String eventId, String eventType) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.timestamp = LocalDateTime.now();
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
}