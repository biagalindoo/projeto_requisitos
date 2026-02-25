package com.eventmanagement.ems.domain.repository;

import java.util.Optional;
import java.util.UUID;
import com.eventmanagement.ems.domain.model.event.Waitlist;

public interface WaitlistRepository {
    void save(Waitlist waitlist);

    Optional<Waitlist> findById(UUID id);
}
