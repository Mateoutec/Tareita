# Fly Away Travel - Week 07 API

Proyecto Spring Boot hecho para cumplir el README y las slides del Lab 07.

## Requisitos cubiertos

- `POST /flights/create` sin protección: crea vuelo y devuelve solo `{ "id": "..." }`.
- `POST /users/register` sin protección: registra usuario y devuelve solo `{ "id": "..." }`.
- `POST /auth/login` sin protección: devuelve `{ "token": "<jwt>" }`.
- `GET /flights/search` protegido con JWT: busca por número de vuelo parcial, aerolínea parcial y rango de salida.
- `POST /flights/book` protegido con JWT: reserva asiento, no sobrevende, evita vuelos pasados/en tránsito y conflictos de horario.
- `GET /flight/book/{id}` protegido con JWT: devuelve la información de la reserva.
- `POST /flights/create-many` sin protección: crea varios vuelos.
- Evento de reserva: genera `flight_booking_email_${booking_id}.txt` en la carpeta desde donde corre la app.
- `DELETE /cleanup` sin protección: limpia BD y borra archivos `flight_booking_email_*.txt`.

## Cómo correr

```bash
mvn spring-boot:run
```

Luego, en otra terminal:

```bash
java -jar week07-tester.jar test -u http://localhost:8080 -n
```

Para que el tester encuentre el archivo de email, pon `week07-tester.jar` en la misma carpeta desde donde ejecutas `mvn spring-boot:run`.

## Ejemplos rápidos

Crear vuelo:

```bash
curl -X POST http://localhost:8080/flights/create \
  -H "Content-Type: application/json" \
  -d '{"airlineName":"LATAM","flightNumber":"LA123","estDepartureTime":"2030-05-01T04:05:00Z","estArrivalTime":"2030-05-01T06:05:00Z","availableSeats":2}'
```

Registrar usuario:

```bash
curl -X POST http://localhost:8080/users/register \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Joaquin","lastName":"Llallire","email":"joaquin@test.com","password":"Clave123"}'
```

Login:

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"joaquin@test.com","password":"Clave123"}'
```

Buscar vuelos, usando el token:

```bash
curl "http://localhost:8080/flights/search?flightNumber=LA&airlineName=LATAM&estDepartureTimeFrom=2030-05-01T00:00:00Z&estDepartureTimeTo=2030-05-02T00:00:00Z" \
  -H "Authorization: Bearer TOKEN_AQUI"
```

Reservar:

```bash
curl -X POST http://localhost:8080/flights/book \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer TOKEN_AQUI" \
  -d '{"flightId":1}'
```
