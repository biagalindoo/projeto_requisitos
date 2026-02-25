package com.eventmanagement.ems.domain.repository;

import java.util.Optional;
import java.util.UUID;
import java.util.List;
import com.eventmanagement.ems.domain.model.registration.Registration;

public interface RegistrationRepository {
    void save(Registration registration);

    Optional<Registration> findById(UUID id);

    List<Registration> findByEventId(UUID eventId);

    int countByEventIdAndStatusConfirmed(UUID eventId);

    int countByLotIdAndStatusConfirmed(UUID lotId);
}
