package com.votrenom.stadium.controller;

import com.votrenom.stadium.entity.Ticket;
import com.votrenom.stadium.service.TicketService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService ticketService;

    public TicketController(TicketService ticketService) { this.ticketService = ticketService; }

    @GetMapping
    public List<Ticket> list() { return ticketService.findAll(); }

    @GetMapping("/event/{eventId}")
    public List<Ticket> byEvent(@PathVariable Long eventId) { return ticketService.findByEvent(eventId); }

    public static class ReservationRequest {
        @NotNull
        private Long eventId;
        @NotNull
        private Long clientId;
        @NotBlank
        private String categorie;

        public Long getEventId() { return eventId; }
        public void setEventId(Long eventId) { this.eventId = eventId; }
        public Long getClientId() { return clientId; }
        public void setClientId(Long clientId) { this.clientId = clientId; }
        public String getCategorie() { return categorie; }
        public void setCategorie(String categorie) { this.categorie = categorie; }
    }

    @PostMapping("/reserver")
    @ResponseStatus(HttpStatus.CREATED)
    public Ticket reserver(@RequestBody ReservationRequest request) {
        return ticketService.reserver(request.getEventId(), request.getClientId(), request.getCategorie());
    }

    @PutMapping("/annuler/{ticketId}")
    public Ticket annuler(@PathVariable Long ticketId) { return ticketService.annuler(ticketId); }
}


