
Une application Spring Boot pour gérer des films, les utilisateurs, les salles, les séances, les réservations et les cartes de fidélité.

- Consulter la liste des films.
- Réserver des places de cinéma pour ces films.
- Acheter une carte de fidélité donnant droit à des réductions.
- Lesproducteurs/distributeurs peuvent ajouter de nouveaux films.
- L’administrateur peut ajouter des salles de projection.
- Chat pour Consulter les film

Endpoints:

Films
GET /films → get movies
GET /films/{id} → get movie by id
POST /films/create → create 

User
POST /users/create → create a new user
GET /users/{id} → get user by id

Seances
GET /seances → get seances
GET /seances/{id} → seances by id
POST /seances/create → create seances

Reservations
GET /reservations → get reservation
GET /reservations/{id} → get reservation by id
POST /reservations/create → create reservation

CarteFidelite
POST /cartes/buy?userId={id}&reduction={descuento} → create card of disccounts
