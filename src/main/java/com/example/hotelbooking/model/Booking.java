package com.example.hotelbooking.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "booking")
public class Booking {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, name = "ime_gosta", length = 100)
    private String imeGosta;
    
    @Column(nullable = false, name = "datum_pocetka")
    private LocalDate datumPocetka;
    
    @Column(nullable = false, name = "datum_zavrsetka")
    private LocalDate datumZavrsetka;
    
    @Column(nullable = false, name = "broj_gostiju")
    private int brojGostiju;
    
    @Column(nullable = false, name = "room_id")
    private Long roomId;

    public Booking() {
    }

    public Booking(Long id, String imeGosta, LocalDate datumPocetka, LocalDate datumZavrsetka, int brojGostiju, Long roomId) {
        this.id = id;
        this.imeGosta = imeGosta;
        this.datumPocetka = datumPocetka;
        this.datumZavrsetka = datumZavrsetka;
        this.brojGostiju = brojGostiju;
        this.roomId = roomId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImeGosta() {
        return imeGosta;
    }

    public void setImeGosta(String imeGosta) {
        this.imeGosta = imeGosta;
    }

    public LocalDate getDatumPocetka() {
        return datumPocetka;
    }

    public void setDatumPocetka(LocalDate datumPocetka) {
        this.datumPocetka = datumPocetka;
    }

    public LocalDate getDatumZavrsetka() {
        return datumZavrsetka;
    }

    public void setDatumZavrsetka(LocalDate datumZavrsetka) {
        this.datumZavrsetka = datumZavrsetka;
    }

    public int getBrojGostiju() {
        return brojGostiju;
    }

    public void setBrojGostiju(int brojGostiju) {
        this.brojGostiju = brojGostiju;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }
}
