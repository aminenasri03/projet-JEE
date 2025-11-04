package com.votrenom.stadium.service;

import com.votrenom.stadium.entity.Event;
import com.votrenom.stadium.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> findAll() { return eventRepository.findAll(); }
    public Event findById(Long id) { return eventRepository.findById(id).orElseThrow(() -> new RuntimeException("Event not found")); }
    public Event create(Event event) { return eventRepository.save(event); }
    public Event update(Long id, Event event) {
        Event existing = findById(id);
        existing.setNom(event.getNom());
        existing.setDate(event.getDate());
        existing.setDescription(event.getDescription());
        existing.setPrixBase(event.getPrixBase());
        existing.setCapaciteMax(event.getCapaciteMax());
        return eventRepository.save(existing);
    }
    public void delete(Long id) { eventRepository.deleteById(id); }
}


