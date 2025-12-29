# Medical Appointment Management System

Application web de gestion de rendez-vous médicaux développée avec **Spring Boot (Backend)** et **Angular (Frontend)**.

---

## Fonctionnalités

- Liste des médecins
- Consultation des créneaux disponibles
- Réservation d’un créneau par un patient
- API REST sécurisée avec CORS
- Architecture propre (DTO, Mapper, Service)

---

## Technologies

### Backend
- Java 17
- Spring Boot
- Spring Web
- Validation (Jakarta)
- Maven

### Frontend
- Angular 21
- Angular Material
- RxJS
- Standalone Components

---

## Structure du projet

# Medical Appointment Management System

Application web de gestion de rendez-vous médicaux développée avec **Spring Boot (Backend)** et **Angular (Frontend)**.

---

## Fonctionnalités

- Liste des médecins
- Consultation des créneaux disponibles
- Réservation d’un créneau par un patient
- API REST sécurisée avec CORS
- Architecture propre (DTO, Mapper, Service)

---

## Technologies

### Backend
- Java 17
- Spring Boot
- Spring Web
- Validation (Jakarta)
- Maven

### Frontend
- Angular 16+
- Angular Material
- RxJS
- Standalone Components

---

## Structure du projet

medical-appointment-system
├── backend → Spring Boot API
└── frontend → Angular Application


---

## Démarrer le Backend (Spring Boot)

### Prérequis
- Java 17+
- Maven

### Commandes
```bash
cd ..\cabinet-medical-backend
mvn clean install
mvn spring-boot:run

- URL Backend:

http://localhost:8080

- Endpoints disponibles:

GET /api/doctors
GET /api/doctors/{id}/slots
POST /api/appointments

---

## Démarrer le Frontend (Angular)

### Prérequis
- Node.js 18+
- Angular CLI

### Commandes
cd ..\cabinet-medical-frontend
npm install
ng serve

1- Ouvrir http://localhost:4200
2- Consulter la liste des médecins
3- Cliquer sur un médecin
4- Voir les créneaux disponibles
5- Saisir le nom du patient
6- Réserver un créneau

