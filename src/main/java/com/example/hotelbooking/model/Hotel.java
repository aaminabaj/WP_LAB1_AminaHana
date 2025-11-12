package com.example.hotelbooking.model;

public class Hotel {
    
    private Long id;
    private String naziv;
    private String adresa;
    private int brojZvjezdica;
    private String grad;

    public Hotel() {
    }

    public Hotel(Long id, String naziv, String adresa, int brojZvjezdica, String grad) {
        this.id = id;
        this.naziv = naziv;
        this.adresa = adresa;
        this.brojZvjezdica = brojZvjezdica;
        this.grad = grad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public int getBrojZvjezdica() {
        return brojZvjezdica;
    }

    public void setBrojZvjezdica(int brojZvjezdica) {
        this.brojZvjezdica = brojZvjezdica;
    }

    public String getGrad() {
        return grad;
    }

    public void setGrad(String grad) {
        this.grad = grad;
    }
}
