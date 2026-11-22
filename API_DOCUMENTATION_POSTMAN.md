# 🚗 Car Rental API — Postman Documentation

**Base URL:** `http://localhost:8080`  
**Default Port:** `8080`  
**Content-Type:** `application/json`  
**Auth:** None (public API for demo purposes)

---

## 📦 How to Run the Application

### Option 1: With Docker (MySQL)

```bash
docker-compose up -d
./mvnw spring-boot:run
```

### Option 2: With local MySQL

1. Make sure MySQL is running on `localhost:3306`
2. Create database `demo_db` (or let Hibernate auto-create it)
3. Update `src/main/resources/application.properties` if your credentials differ

### Default DB config (`application.properties`)

| Property | Value |
|---|---|
| URL | `jdbc:mysql://localhost:3306/demo_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true` |
| Username | `root` |
| Password | `rootpassword` |
| Hibernate DDL | `update` |

---

## 🗺️ Endpoint Summary

| Resource | Base Path | Description |
|---|---|---|
| Agence | `/api/agences` | Rental agencies |
| Client | `/api/clients` | Customers |
| Vehicule | `/api/vehicules` | Vehicles |
| Paiement | `/api/paiements` | Payments |
| Reservation | `/api/reservations` | Bookings |
| Health | `/api/health` | Health & DB check |

---

## 🏢 Agence — `/api/agences`

### 1. List all agencies
**GET** `/api/agences`

**Response (200 OK):**
```json
[
  {
    "idAgence": 1,
    "nom": "Agence Centrale",
    "ville": "Tunis",
    "adresse": "12 Rue du Lac",
    "telephone": "71000000"
  }
]
```

---

### 2. Get agency by ID
**GET** `/api/agences/{id}`

**Path variable:** `id` (Long)

**Response (200 OK):**
```json
{
  "idAgence": 1,
  "nom": "Agence Centrale",
  "ville": "Tunis",
  "adresse": "12 Rue du Lac",
  "telephone": "71000000"
}
```

**Response (404 Not Found):** agency does not exist.

---

### 3. Find agencies by city
**GET** `/api/agences/ville/{ville}`

**Path variable:** `ville` (String)

**Response (200 OK):**
```json
[
  {
    "idAgence": 1,
    "nom": "Agence Centrale",
    "ville": "Tunis",
    "adresse": "12 Rue du Lac",
    "telephone": "71000000"
  }
]
```

---

### 4. Create agency
**POST** `/api/agences`

**Request body:**
```json
{
  "nom": "Agence Centrale",
  "ville": "Tunis",
  "adresse": "12 Rue du Lac",
  "telephone": "71000000"
}
```

**Response (201 Created):**
```json
{
  "idAgence": 1,
  "nom": "Agence Centrale",
  "ville": "Tunis",
  "adresse": "12 Rue du Lac",
  "telephone": "71000000"
}
```

---

### 5. Update agency
**PUT** `/api/agences/{id}`

**Path variable:** `id` (Long)

**Request body:**
```json
{
  "nom": "Agence Nord",
  "ville": "Sfax",
  "adresse": "Avenue 1",
  "telephone": "74000000"
}
```

**Response (200 OK):** updated agency DTO.

---

### 6. Delete agency
**DELETE** `/api/agences/{id}`

**Path variable:** `id` (Long)

**Response (204 No Content):** successfully deleted.  
**Response (404 Not Found):** agency does not exist.

---

## 👤 Client — `/api/clients`

### 1. List all clients
**GET** `/api/clients`

**Response (200 OK):**
```json
[
  {
    "idClient": 1,
    "nom": "Ben Ali",
    "prenom": "Sami",
    "email": "sami@example.com",
    "telephone": "22111222",
    "numPermis": "TN-123",
    "dateInscription": "2026-01-15"
  }
]
```

---

### 2. Get client by ID
**GET** `/api/clients/{id}`

**Path variable:** `id` (Long)

**Response (200 OK):** client DTO.  
**Response (404 Not Found):** client does not exist.

---

### 3. Find clients by email
**GET** `/api/clients/email/{email}`

**Path variable:** `email` (String)

**Response (200 OK):** list of matching clients.

---

### 4. Create client
**POST** `/api/clients`

**Request body:**
```json
{
  "nom": "Ben Ali",
  "prenom": "Sami",
  "email": "sami@example.com",
  "telephone": "22111222",
  "numPermis": "TN-123",
  "dateInscription": "2026-01-15"
}
```

**Response (201 Created):** created client DTO.

---

### 5. Update client
**PUT** `/api/clients/{id}`

**Path variable:** `id` (Long)

**Request body:** same fields as create.

**Response (200 OK):** updated client DTO.

---

### 6. Delete client
**DELETE** `/api/clients/{id}`

**Path variable:** `id` (Long)

**Response (204 No Content).**

---

## 🚙 Vehicule — `/api/vehicules`

### 1. List all vehicles
**GET** `/api/vehicules`

**Response (200 OK):** list of vehicle DTOs.

---

### 2. Get vehicle by ID
**GET** `/api/vehicules/{id}`

**Path variable:** `id` (Long)

**Response (200 OK):**
```json
{
  "idVehicule": 1,
  "immatriculation": "123 ABC 45",
  "marque": "Renault",
  "modele": "Clio",
  "categorie": "CITADINE",
  "tarifJournalier": 70.0,
  "statut": "DISPONIBLE",
  "agence": {
    "idAgence": 1,
    "nom": "Agence Centrale",
    "ville": "Tunis",
    "adresse": "12 Rue du Lac",
    "telephone": "71000000"
  }
}
```

---

### 3. Find vehicles by status
**GET** `/api/vehicules/statut/{statut}`

**Path variable:** `statut` — one of: `DISPONIBLE`, `LOUE`, `MAINTENANCE`

**Response (200 OK):** list of vehicles with that status.

---

### 4. Find vehicles by agency
**GET** `/api/vehicules/agence/{idAgence}`

**Path variable:** `idAgence` (Long)

**Response (200 OK):** list of vehicles belonging to that agency.

---

### 5. Create vehicle
**POST** `/api/vehicules`

**Request body:**
```json
{
  "immatriculation": "123 ABC 45",
  "marque": "Renault",
  "modele": "Clio",
  "categorie": "CITADINE",
  "tarifJournalier": 70.0,
  "statut": "DISPONIBLE",
  "agence": {
    "idAgence": 1
  }
}
```

**Response (201 Created):** created vehicle DTO.

---

### 6. Update vehicle
**PUT** `/api/vehicules/{id}`

**Path variable:** `id` (Long)

**Request body:** same fields as create.

**Response (200 OK):** updated vehicle DTO.

---

### 7. Delete vehicle
**DELETE** `/api/vehicules/{id}`

**Path variable:** `id` (Long)

**Response (204 No Content).**

---

## 💳 Paiement — `/api/paiements`

### 1. List all payments
**GET** `/api/paiements`

**Response (200 OK):** list of payment DTOs.

---

### 2. Get payment by ID
**GET** `/api/paiements/{id}`

**Path variable:** `id` (Long)

**Response (200 OK):**
```json
{
  "idPaiement": 1,
  "montant": 210.0,
  "datePaiement": "2026-03-10",
  "modePaiement": "CARTE"
}
```

---

### 3. Create payment
**POST** `/api/paiements`

**Request body:**
```json
{
  "montant": 210.0,
  "datePaiement": "2026-03-10",
  "modePaiement": "CARTE"
}
```

**Response (201 Created):** created payment DTO.

---

### 4. Update payment
**PUT** `/api/paiements/{id}`

**Path variable:** `id` (Long)

**Request body:** same fields as create.

**Response (200 OK):** updated payment DTO.

---

### 5. Delete payment
**DELETE** `/api/paiements/{id}`

**Path variable:** `id` (Long)

**Response (204 No Content).**

---

## 📅 Reservation — `/api/reservations`

### 1. List all reservations
**GET** `/api/reservations`

**Response (200 OK):** list of reservation DTOs (includes nested vehicle, client, contrat).

---

### 2. Get reservation by ID
**GET** `/api/reservations/{id}`

**Path variable:** `id` (Long)

**Response (200 OK):**
```json
{
  "idReservation": 1,
  "dateDebut": "2026-03-01",
  "dateFin": "2026-03-10",
  "statut": "EN_ATTENTE",
  "vehicule": {
    "idVehicule": 1,
    "immatriculation": "123 ABC 45",
    "marque": "Renault",
    "modele": "Clio",
    "categorie": "CITADINE",
    "tarifJournalier": 70.0,
    "statut": "DISPONIBLE",
    "agence": { "idAgence": 1, "nom": "Agence Centrale", "ville": "Tunis", "adresse": "12 Rue du Lac", "telephone": "71000000" }
  },
  "client": {
    "idClient": 1,
    "nom": "Ben Ali",
    "prenom": "Sami",
    "email": "sami@example.com",
    "telephone": "22111222",
    "numPermis": "TN-123",
    "dateInscription": "2026-01-15"
  },
  "contrat": {
    "idContrat": 1,
    "dateSignature": "2026-03-01",
    "montantTotal": 700.0,
    "valide": true
  }
}
```

---

### 3. Find reservations by status
**GET** `/api/reservations/statut/{statut}`

**Path variable:** `statut` — one of: `EN_ATTENTE`, `CONFIRMEE`, `ANNULEE`, `TERMINEE`

**Response (200 OK):** list of reservations with that status.

---

### 4. Find reservations by client
**GET** `/api/reservations/client/{idClient}`

**Path variable:** `idClient` (Long)

**Response (200 OK):** list of reservations for that client.

---

### 5. Find reservations by vehicle
**GET** `/api/reservations/vehicule/{idVehicule}`

**Path variable:** `idVehicule` (Long)

**Response (200 OK):** list of reservations for that vehicle.

---

### 6. Create reservation
**POST** `/api/reservations`

**Request body:**
```json
{
  "dateDebut": "2026-03-01",
  "dateFin": "2026-03-10",
  "statut": "EN_ATTENTE",
  "vehicule": {
    "idVehicule": 1
  },
  "client": {
    "idClient": 1
  }
}
```

**Response (201 Created):** created reservation DTO.

> ⚠️ If you reference a non-existent vehicle or client ID, you will get **404 Not Found**.

---

### 7. Update reservation
**PUT** `/api/reservations/{id}`

**Path variable:** `id` (Long)

**Request body:**
```json
{
  "dateDebut": "2026-03-02",
  "dateFin": "2026-03-10",
  "statut": "CONFIRMEE"
}
```

> 💡 When updating, omit `vehicule` / `client` nested objects to preserve existing links. Including them with valid IDs will re-link.

**Response (200 OK):** updated reservation DTO.

---

### 8. Delete reservation
**DELETE** `/api/reservations/{id}`

**Path variable:** `id` (Long)

**Response (204 No Content).**

---

## ❤️ Health — `/api/health`

### 1. Health check
**GET** `/api/health`

**Response (200 OK):**
```json
{
  "status": "UP",
  "database": "UP"
}
```

If the database is down, `"database": "DOWN"`.

---

## ❌ Error Responses

All errors return a JSON body like:

```json
{
  "timestamp": "2026-10-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "..."
}
```

| Status | Meaning |
|---|---|
| 200 | OK |
| 201 | Created |
| 204 | No Content (successful delete) |
| 400 | Bad Request (malformed body, invalid enum, type mismatch) |
| 404 | Not Found (resource or referenced ID does not exist) |
| 409 | Conflict (data integrity violation, e.g. deleting a referenced record) |
| 500 | Internal Server Error |

---

## 📋 DTO Schemas (Request / Response Bodies)

### AgenceDTO

| Field | Type | Required | Description |
|---|---|---|---|
| idAgence | Long | No (read-only) | Agency ID |
| nom | String | Yes | Agency name |
| ville | String | Yes | City |
| adresse | String | No | Address |
| telephone | String | No | Phone number |

### ClientDTO

| Field | Type | Required | Description |
|---|---|---|---|
| idClient | Long | No (read-only) | Client ID |
| nom | String | Yes | Last name |
| prenom | String | Yes | First name |
| email | String | Yes | Email address |
| telephone | String | No | Phone number |
| numPermis | String | No | Driver's license number |
| dateInscription | LocalDate | No | Registration date (ISO-8601: `yyyy-MM-dd`) |

### VehiculeDTO

| Field | Type | Required | Description |
|---|---|---|---|
| idVehicule | Long | No (read-only) | Vehicle ID |
| immatriculation | String | Yes | License plate |
| marque | String | Yes | Brand |
| modele | String | Yes | Model |
| categorie | CategorieVehicule | Yes | See enum values below |
| tarifJournalier | BigDecimal | Yes | Daily rate |
| statut | StatutVehicule | Yes | See enum values below |
| agence | AgenceDTO (partial) | Yes | At minimum `{ "idAgence": 1 }` |

### PaiementDTO

| Field | Type | Required | Description |
|---|---|---|---|
| idPaiement | Long | No (read-only) | Payment ID |
| montant | BigDecimal | Yes | Amount |
| datePaiement | LocalDate | Yes | Payment date (ISO-8601) |
| modePaiement | ModePaiement | Yes | See enum values below |

### ReservationDTO

| Field | Type | Required | Description |
|---|---|---|---|
| idReservation | Long | No (read-only) | Reservation ID |
| dateDebut | LocalDate | Yes | Start date |
| dateFin | LocalDate | Yes | End date |
| statut | StatutReservation | Yes | See enum values below |
| vehicule | VehiculeDTO (partial) | Yes | At minimum `{ "idVehicule": 1 }` |
| client | ClientDTO (partial) | Yes | At minimum `{ "idClient": 1 }` |
| contrat | ContratDTO (partial) | No | Nested contract summary |

### ContratDTO

| Field | Type | Required | Description |
|---|---|---|---|
| idContrat | Long | No (read-only) | Contract ID |
| dateSignature | LocalDate | No | Signature date |
| montantTotal | BigDecimal | No | Total amount |
| valide | Boolean | No | Is contract valid |

---

## 🔢 Enum Values

### CategorieVehicule
`CITADINE`, `BERLINE`, `SUV`, `UTILITAIRE`

### StatutVehicule
`DISPONIBLE`, `LOUE`, `MAINTENANCE`

### ModePaiement
`CARTE`, `ESPECES`, `VIREMENT`

### StatutReservation
`EN_ATTENTE`, `CONFIRMEE`, `ANNULEE`, `TERMINEE`

> 💡 In JSON request bodies, pass enum values as **uppercase strings** (e.g. `"CITADINE"`, `"CARTE"`).

---

## 🧪 Postman Testing Guide

### Quick start checklist

1. **Start the app:** `./mvnw spring-boot:run`
2. **Create an Environment** in Postman with variable `base_url` = `http://localhost:8080`
3. **Use raw JSON** body with `Content-Type: application/json` for all POST/PUT requests
4. **Dates** must be in ISO-8601 format: `"2026-03-01"`
5. **Enums** must be uppercase strings

### Suggested test order

1. `GET /api/health` — verify app & DB are up
2. `POST /api/agences` — create an agency (note the `idAgence`)
3. `POST /api/clients` — create a client (note the `idClient`)
4. `POST /api/vehicules` — create a vehicle using the agency ID (note the `idVehicule`)
5. `POST /api/reservations` — create a reservation using vehicle & client IDs
6. `POST /api/paiements` — create a payment
7. Test `GET /{id}` list/fetch-by endpoints for each resource
8. Test `PUT /{id}` updates
9. Test `DELETE /{id}` deletes

### Example Postman Pre-request / Test snippets

**Set environment variable from response body:**
```javascript
pm.environment.set("agenceId", pm.response.json().idAgence);
pm.environment.set("clientId", pm.response.json().idClient);
pm.environment.set("vehiculeId", pm.response.json().idVehicule);
pm.environment.set("reservationId", pm.response.json().idReservation);
pm.environment.set("paiementId", pm.response.json().idPaiement);
```

**Assert status 201 on create:**
```javascript
pm.test("Status is 201", () => {
  pm.response.to.have.status(201);
});
```

**Assert JSON field exists:**
```javascript
pm.test("Has idAgence", () => {
  pm.expect(pm.response.json()).to.have.property("idAgence");
});
```

---

## 📁 Project Structure

```
src/main/java/com/example/demo/
├── controller/
│   ├── AgenceController.java       -> /api/agences
│   ├── ClientController.java       -> /api/clients
│   ├── VehiculeController.java     -> /api/vehicules
│   ├── PaiementController.java     -> /api/paiements
│   ├── ReservationController.java  -> /api/reservations
│   ├── HealthController.java       -> /api/health
│   └── GlobalExceptionHandler.java -> global error handling
├── dto/                            -> Request/Response DTOs
├── entity/                         -> JPA entities
├── enums/                          -> CategorieVehicule, ModePaiement, StatutReservation, StatutVehicule, ...
├── exception/
├── repository/
└── service/
```

---

**Generated:** 2026-10-23  
**Spring Boot version:** 3.2.3  
**Java version:** 21
