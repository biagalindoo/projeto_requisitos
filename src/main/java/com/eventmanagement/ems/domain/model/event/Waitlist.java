package com.eventmanagement.ems.domain.model.event;

import java.time.LocalDateTime;
import java.util.UUID;

public class Waitlist {

    private final UUID id;
    private final UUID eventId;
    private final UUID participantId;
    private final LocalDateTime requestDate;
    private boolean isNotified;
    private LocalDateTime notificationDate;

    public Waitlist(UUID eventId, UUID participantId) {
        if (eventId == null || participantId == null) {
            throw new IllegalArgumentException("Event and Participant are required");
        }
        this.id = UUID.randomUUID();
        this.eventId = eventId;
        this.participantId = participantId;
        this.requestDate = LocalDateTime.now();
        this.isNotified = false;
    }

    public void markAsNotified() {
        if (this.isNotified) {
            throw new IllegalStateException("Participant is already notified");
        }
        this.isNotified = true;
        this.notificationDate = LocalDateTime.now();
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

    public LocalDateTime getRequestDate() {
        return requestDate;
    }

    public boolean isNotified() {
        return isNotified;
    }

    public LocalDateTime getNotificationDate() {
        return notificationDate;
    }
}
