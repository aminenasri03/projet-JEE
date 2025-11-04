package com.votrenom.stadium.repository;

import com.votrenom.stadium.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByEvent_Id(Long eventId);
    boolean existsByNumeroTicket(String numeroTicket);
    long countByEvent_IdAndStatutIn(Long eventId, Iterable<String> statuts);
}


