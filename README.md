# Hotel Booking Aplikacija

## Članovi tima
- Amina Bajramović
- Hana Grabus

## Opis aplikacije
Jednostavna Spring Boot MVC aplikacija za pregled hotela i soba. Aplikacija koristi Thymeleaf za prikaz podataka i radi sa in-memory podacima bez baze podataka.

## Opis modela i relacije

### Model: Hotel
**Atributi:**
- `id` (Long) - Jedinstveni identifikator hotela
- `naziv` (String) - Naziv hotela
- `adresa` (String) - Adresa hotela
- `brojZvjezdica` (int) - Broj zvjezdica hotela (1-5)
- `grad` (String) - Grad u kojem se nalazi hotel

### Model: Room (Soba)
**Atributi:**
- `id` (Long) - Jedinstveni identifikator sobe
- `brojSobe` (String) - Broj sobe (npr. "101", "205")
- `tipSobe` (String) - Tip sobe (Jednokrevetna, Dvokrevetna, Apartman)
- `cijena` (double) - Cijena sobe po noći u KM
- `kapacitet` (int) - Broj osoba koje mogu boraviti u sobi
- `hotelId` (Long) - ID hotela kojem soba pripada (strani ključ)

### Relacija: 1:N (Jedan-prema-Više)
- **Jedan Hotel** može imati **više Soba**
- **Jedna Soba** pripada **jednom Hotelu**
- Relacija je implementirana kroz `hotelId` atribut u Room klasi

## Funkcionalnosti

### GET Rute:
1. `/hotels` - Prikazuje listu svih hotela
2. `/rooms` - Prikazuje listu svih soba
3. `/room/{id}` - Prikazuje detalje specifične sobe po ID-u, uključujući informacije o hotelu

## Pokretanje aplikacije
1. Otvorite projekat u IntelliJ IDEA
2. Pokrenite `HotelBookingApplication.java`
3. Otvorite browser na `http://localhost:8080/hotels`

## Tehnologije
- Spring Boot 3.2.0
- Thymeleaf
- Java 17
- Maven
