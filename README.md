# Hotel Booking Aplikacija

## Model
### Booking (JPA entitet - MySQL tabela)
- `id` - Long (Primary Key, AUTO_INCREMENT)
- `imeGosta` - String
- `datumPocetka` - LocalDate
- `datumZavrsetka` - LocalDate
- `brojGostiju` - int
- `roomId` - Long (referenca na hardcoded Room)

## Baza Podataka

Samo **booking** tabela u MySQL šemi `hotel_booking`:

\`\`\`sql
CREATE TABLE booking (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ime_gosta VARCHAR(100) NOT NULL,
    datum_pocetka DATE NOT NULL,
    datum_zavrsetka DATE NOT NULL,
    broj_gostiju INT NOT NULL,
    room_id BIGINT NOT NULL
);
\`\`\`

## Relacije

- **Room 1:N Booking** - Jedna soba ima više rezervacija (booking u bazi)

## Controlleri

- **BookingRestController** - REST API za JSON CRUD operacije




