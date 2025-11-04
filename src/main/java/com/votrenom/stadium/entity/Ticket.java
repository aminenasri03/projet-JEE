package com.votrenom.stadium.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true, nullable = false, length = 64)
    private String numeroTicket;

    @NotBlank
    @Size(max = 40)
    private String categorie; // e.g., VIP, Standard

    @NotNull
    @Positive
    private Double prix;

    @NotBlank
    @Size(max = 20)
    private String statut; // DISPONIBLE, RESERVE, VENDU

    @ManyToOne(optional = false)
    private Event event;

    @ManyToOne
    private Client client;
}


