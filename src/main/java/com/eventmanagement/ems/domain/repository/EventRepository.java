package com.eventmanagement.ems.domain.repository;

import java.util.Optional;
import java.util.UUID;
import com.eventmanagement.ems.domain.model.event.Event;

public interface EventRepository {
    void save(Event event);

    Optional<Event> findById(UUID id);
    // Outros métodos conforme a necessidade
}
