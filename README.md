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
- 
<img width="1096" height="540" alt="Snimka zaslona 2025-10-29 144027" src="https://github.com/user-attachments/assets/0fe70ab1-fc3d-4725-bd74-6b6ce555a8f8" />
<img width="1218" height="701" alt="Snimka zaslona 2025-10-29 144034" src="https://github.com/user-attachments/assets/06387b9c-886b-436f-ab91-19d3c1064fa7" />
<img width="826" height="823" alt="Snimka zaslona 2025-10-29 144046" src="https://github.com/user-attachments/assets/76f76921-3242-4586-bda9-102f65df733c" />
