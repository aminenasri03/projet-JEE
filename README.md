# Stadium Ticketing API

API REST Spring Boot 3 pour gérer les événements, les clients et les tickets (réservation/annulation).

## Démarrage

- Prérequis : Java 17+, Maven
- Lancement : `mvn spring-boot:run`
- Base de données : H2 en mémoire (console : `/h2-console`)
- Documentation OpenAPI (Swagger UI) : `/swagger-ui/index.html`

## Endpoints clés

- Événements : `GET/POST/PUT/DELETE /api/events`, `GET /api/events/{id}`
- Clients : `GET/POST/PUT/DELETE /api/clients`, `GET /api/clients/{id}`
- Tickets :
  - `GET /api/tickets`
  - `GET /api/tickets/event/{eventId}`
  - `POST /api/tickets/reserver` corps :

```json
{
  "eventId": 1,
  "clientId": 1,
  "categorie": "VIP"
}
```

  - `PUT /api/tickets/annuler/{ticketId}`

## Règles métier

- Capacité vérifiée avant la réservation
- Prix calculé : Standard = base, PREMIUM = 1,5×, VIP = 2×
- Annulation interdite pour un ticket vendu
- Validation via Bean Validation et gestion centralisée des erreurs


