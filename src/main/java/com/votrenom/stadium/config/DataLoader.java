package com.votrenom.stadium.config;

import com.votrenom.stadium.entity.Client;
import com.votrenom.stadium.entity.Event;
import com.votrenom.stadium.repository.ClientRepository;
import com.votrenom.stadium.repository.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner seed(EventRepository eventRepository, ClientRepository clientRepository) {
        return args -> {
            if (eventRepository.count() == 0) {
                eventRepository.save(Event.builder()
                        .nom("Match de Football")
                        .date(LocalDateTime.now().plusDays(7))
                        .description("Equipe A vs Equipe B")
                        .prixBase(50.0)
                        .capaciteMax(1000)
                        .build());
                eventRepository.save(Event.builder()
                        .nom("Concert Pop")
                        .date(LocalDateTime.now().plusDays(14))
                        .description("Star internationale")
                        .prixBase(70.0)
                        .capaciteMax(500)
                        .build());
            }
            if (clientRepository.count() == 0) {
                clientRepository.save(Client.builder()
                        .nom("Alice")
                        .email("alice@example.com")
                        .telephone("0600000001")
                        .dateInscription(LocalDate.now())
                        .build());
                clientRepository.save(Client.builder()
                        .nom("Bob")
                        .email("bob@example.com")
                        .telephone("0600000002")
                        .dateInscription(LocalDate.now())
                        .build());
            }
        };
    }
}


