package com.example.hotelbooking.model;

public class Room {
    
    private Long id;
    private String brojSobe;
    private String tipSobe;
    private double cijena;
    private int kapacitet;
    private Long hotelId;

    public Room() {
    }

    public Room(Long id, String brojSobe, String tipSobe, double cijena, int kapacitet, Long hotelId) {
        this.id = id;
        this.brojSobe = brojSobe;
        this.tipSobe = tipSobe;
        this.cijena = cijena;
        this.kapacitet = kapacitet;
        this.hotelId = hotelId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrojSobe() {
        return brojSobe;
    }

    public void setBrojSobe(String brojSobe) {
        this.brojSobe = brojSobe;
    }

    public String getTipSobe() {
        return tipSobe;
    }

    public void setTipSobe(String tipSobe) {
        this.tipSobe = tipSobe;
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
    }

    public int getKapacitet() {
        return kapacitet;
    }

    public void setKapacitet(int kapacitet) {
        this.kapacitet = kapacitet;
    }

    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long hotelId) {
        this.hotelId = hotelId;
    }
}
