package com.votrenom.stadium.repository;

import com.votrenom.stadium.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}


