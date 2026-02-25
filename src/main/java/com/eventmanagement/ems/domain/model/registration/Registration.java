package com.eventmanagement.ems.domain.model.registration;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Registration {

    private final UUID id;
    private final UUID eventId;
    private final UUID participantId;
    private final UUID lotId;

    private RegistrationStatus status;
    private BigDecimal amountToBePaid;
    private LocalDateTime registrationDate;
    private LocalDateTime confirmationDate;
    private LocalDateTime cancellationDate;

    public Registration(UUID eventId, UUID participantId, UUID lotId, BigDecimal amountToBePaid) {
        if (eventId == null || participantId == null || lotId == null) {
            throw new IllegalArgumentException("Event, Participant and Lot are required");
        }
        if (amountToBePaid == null || amountToBePaid.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be null or negative");
        }

        this.id = UUID.randomUUID();
        this.eventId = eventId;
        this.participantId = participantId;
        this.lotId = lotId;
        this.amountToBePaid = amountToBePaid;
        this.registrationDate = LocalDateTime.now();
        this.status = RegistrationStatus.PENDING;
    }

    public void confirm() {
        if (this.status == RegistrationStatus.CANCELED) {
            throw new IllegalStateException("Cannot confirm a canceled registration");
        }
        this.status = RegistrationStatus.CONFIRMED;
        this.confirmationDate = LocalDateTime.now();
    }

    public void cancel() {
        if (this.status == RegistrationStatus.CANCELED) {
            throw new IllegalStateException("Registration is already canceled");
        }
        this.status = RegistrationStatus.CANCELED;
        this.cancellationDate = LocalDateTime.now();
    }

    public void moveToWaitlist() {
        if (this.status != RegistrationStatus.PENDING) {
            throw new IllegalStateException("Can only move pending registrations to waitlist");
        }
        this.status = RegistrationStatus.WAITLIST;
    }

    // Getters

    public UUID getId() {
        return id;
    }

    public UUID getEventId() {
        return eventId;
    }

    public UUID getParticipantId() {
        return participantId;
    }

    public UUID getLotId() {
        return lotId;
    }

    public RegistrationStatus getStatus() {
        return status;
    }

    public BigDecimal getAmountToBePaid() {
        return amountToBePaid;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public LocalDateTime getConfirmationDate() {
        return confirmationDate;
    }

    public LocalDateTime getCancellationDate() {
        return cancellationDate;
    }
}
