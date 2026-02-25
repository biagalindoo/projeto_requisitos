package com.eventmanagement.ems.domain.model.event;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Lot {

    private final UUID id;
    private String name;
    private BigDecimal price;
    private int capacity;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public Lot(String name, BigDecimal price, int capacity, LocalDateTime startDate, LocalDateTime endDate) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Lot name cannot be empty");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Lot price cannot be negative");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
        this.id = UUID.randomUUID();
        this.name = name;
        this.price = price;
        this.capacity = capacity;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public boolean isAvailableAt(LocalDateTime time) {
        return !time.isBefore(startDate) && !time.isAfter(endDate);
    }

    public boolean hasAvailableCapacity(int currentLotRegistrationsCount) {
        return currentLotRegistrationsCount < this.capacity;
    }

    // Getters

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getCapacity() {
        return capacity;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }
}
