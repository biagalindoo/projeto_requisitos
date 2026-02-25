package com.eventmanagement.ems.domain.model.event;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Event {

    private final UUID id;
    private String name;
    private String description;
    private int capacity;
    private LocalDateTime date;
    private List<Lot> lots;

    public Event(String name, String description, int capacity, LocalDateTime date) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Event name cannot be empty");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Event capacity must be greater than zero");
        }
        this.id = UUID.randomUUID();
        this.name = name;
        this.description = description;
        this.capacity = capacity;
        this.date = date;
        this.lots = new ArrayList<>();
    }

    public void addLot(Lot lot) {
        if (lot == null) {
            throw new IllegalArgumentException("Lot cannot be null");
        }
        this.lots.add(lot);
    }

    public boolean hasAvailableCapacity(int currentRegistrationsCount) {
        return currentRegistrationsCount < this.capacity;
    }

    // Getters

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getCapacity() {
        return capacity;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public List<Lot> getLots() {
        return lots;
    }
}
