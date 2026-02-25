package com.eventmanagement.ems.domain.service;

import java.time.LocalDateTime;

import com.eventmanagement.ems.domain.exception.DomainException;
import com.eventmanagement.ems.domain.model.event.Event;
import com.eventmanagement.ems.domain.model.event.Lot;
import com.eventmanagement.ems.domain.model.event.Waitlist;
import com.eventmanagement.ems.domain.model.registration.Registration;
import com.eventmanagement.ems.domain.repository.EventRepository;
import com.eventmanagement.ems.domain.repository.RegistrationRepository;
import com.eventmanagement.ems.domain.repository.WaitlistRepository;

public class RegistrationDomainService {

    private final RegistrationRepository registrationRepository;
    private final EventRepository eventRepository;
    private final WaitlistRepository waitlistRepository;

    public RegistrationDomainService(
            RegistrationRepository registrationRepository,
            EventRepository eventRepository,
            WaitlistRepository waitlistRepository) {
        this.registrationRepository = registrationRepository;
        this.eventRepository = eventRepository;
        this.waitlistRepository = waitlistRepository;
    }

    public Registration registerParticipant(Event event, Lot currentLot, java.util.UUID participantId) {
        if (!event.getLots().contains(currentLot)) {
            throw new DomainException("Lot does not belong to the event.");
        }

        if (!currentLot.isAvailableAt(LocalDateTime.now())) {
            throw new DomainException("Lot is not available at the current time.");
        }

        int eventRegistrationsCount = registrationRepository.countByEventIdAndStatusConfirmed(event.getId());
        if (!event.hasAvailableCapacity(eventRegistrationsCount)) {
            throw new DomainException("Event has reached its maximum capacity. Cannot register.");
        }

        int lotRegistrationsCount = registrationRepository.countByLotIdAndStatusConfirmed(currentLot.getId());
        if (!currentLot.hasAvailableCapacity(lotRegistrationsCount)) {
            throw new DomainException("Lot has reached its maximum capacity. Cannot register.");
        }

        return new Registration(event.getId(), participantId, currentLot.getId(), currentLot.getPrice());
    }

    public Waitlist addToWaitlist(Event event, java.util.UUID participantId) {
        int eventRegistrationsCount = registrationRepository.countByEventIdAndStatusConfirmed(event.getId());
        if (event.hasAvailableCapacity(eventRegistrationsCount)) {
            throw new DomainException("Event still has capacity. Cannot add to waitlist.");
        }

        return new Waitlist(event.getId(), participantId);
    }
}
