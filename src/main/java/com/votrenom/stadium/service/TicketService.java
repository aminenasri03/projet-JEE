package com.votrenom.stadium.service;

import com.votrenom.stadium.entity.Client;
import com.votrenom.stadium.entity.Event;
import com.votrenom.stadium.entity.Ticket;
import com.votrenom.stadium.repository.ClientRepository;
import com.votrenom.stadium.repository.EventRepository;
import com.votrenom.stadium.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;
    private final EventRepository eventRepository;
    private final ClientRepository clientRepository;

    public TicketService(TicketRepository ticketRepository, EventRepository eventRepository, ClientRepository clientRepository) {
        this.ticketRepository = ticketRepository;
        this.eventRepository = eventRepository;
        this.clientRepository = clientRepository;
    }

    public List<Ticket> findAll() { return ticketRepository.findAll(); }
    public List<Ticket> findByEvent(Long eventId) { return ticketRepository.findByEvent_Id(eventId); }
    public Ticket findById(Long id) { return ticketRepository.findById(id).orElseThrow(() -> new RuntimeException("Ticket not found")); }

    @Transactional
    public Ticket reserver(Long eventId, Long clientId, String categorie) {
        Event event = eventRepository.findById(eventId).orElseThrow(() -> new RuntimeException("Event not found"));
        Client client = clientRepository.findById(clientId).orElseThrow(() -> new RuntimeException("Client not found"));

        long dejaPris = ticketRepository.countByEvent_IdAndStatutIn(eventId, List.of("RESERVE", "VENDU"));
        if (dejaPris >= event.getCapaciteMax()) {
            throw new RuntimeException("Capacité atteinte pour cet événement");
        }

        double prix = calculerPrix(event.getPrixBase(), categorie);
        Ticket ticket = Ticket.builder()
                .numeroTicket(generateNumero())
                .categorie(categorie)
                .prix(prix)
                .statut("RESERVE")
                .event(event)
                .client(client)
                .build();
        return ticketRepository.save(ticket);
    }

    @Transactional
    public Ticket annuler(Long ticketId) {
        Ticket ticket = findById(ticketId);
        if ("VENDU".equalsIgnoreCase(ticket.getStatut())) {
            throw new RuntimeException("Impossible d'annuler un ticket vendu");
        }
        ticket.setStatut("DISPONIBLE");
        ticket.setClient(null);
        return ticketRepository.save(ticket);
    }

    private static String generateNumero() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
    }

    private static double calculerPrix(double prixBase, String categorie) {
        String cat = categorie == null ? "" : categorie.trim().toUpperCase();
        if ("VIP".equals(cat)) {
            return prixBase * 2.0;
        } else if ("PREMIUM".equals(cat)) {
            return prixBase * 1.5;
        } else {
            return prixBase;
        }
    }
}


