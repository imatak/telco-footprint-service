# Telco Address & Services API

A Spring Boot REST API for managing addresses and their available services (Internet, Telefon, Televizija, etc.). The application demonstrates clean JPA relationships, cascading persistence, and OpenAPI documentation.

---

## Tech Stack

- Java 25
- Spring Boot 4.x
- Spring Web (REST API)
- Spring Data JPA
- Spring Security (Basic Auth)
- Hibernate
- H2
- Springdoc OpenAPI (Swagger UI)
- Docker (optional)

---

## Domain Model

### Address
Represents a physical location.

### Service
Represents a service available at an address (Internet, Telefon, Televizija, etc.).

### Relationship

Address 1 ──── * Service

```java
@OneToMany(
    mappedBy = "address",
    cascade = CascadeType.ALL,
    orphanRemoval = true
)
private List<ServiceEntity> services = new ArrayList<>();
```

## Security

- HTTP Basic Authentication.  
- Swagger & OpenAPI endpoints are publicly accessible.  

Default credentials:
- Username: user
- Password: password


Public endpoints:
- `/swagger-ui/**`
- `/v3/api-docs/**`

All other endpoints require authentication.

---

## API Endpoints

- `GET /api/addresses` - List all addresses
- `GET /api/addresses/{id}` - Get address by ID
- `POST /api/addresses` - Create a new address with services
- `PUT /api/addresses/{id}` - Update address
- `DELETE /api/addresses/{id}` - Delete address
- `GET /api/addresses/search?city={city}` - Search addresses by city
- `GET /api/services` - List all services
- `POST /api/services` - Create a service (if needed separately)

Example JSON for creating an address:

```json
{
  "streetNo": "2",
  "street": "Brnčičeva ulica",
  "city": "Ljubljana",
  "post": "Ljubljana",
  "postNo": 1000,
  "services": [
    { "service": "Internet", "value": false, "comment": "" },
    { "service": "Telefon", "value": false, "comment": "Morbi volutpat sapien" },
    { "service": "Televizija", "value": false, "comment": "" }
  ]
}
```

## Running the Application
Build & Run
```
mvn clean spring-boot:run
```
or
```
mvn clean package
java -jar target/telco-api.jar
```

## Docker

Build the Docker image:
```
docker build -t telco-api .
```

Run the container:
```
docker run -p 8080:8080 telco-api
```

Now the API is accessible at http://localhost:8080