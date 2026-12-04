package com.univerzitet.model;

import jakarta.persistence.*;

@Entity
@Table(name = "predmeti")
public class Predmet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String naziv;
    private int brojPoena;
    private int godina;

    @ManyToOne
    @JoinColumn(name = "smer_id")
    private Smer smer;

    public Predmet() {
    }

    public Predmet(String naziv, int brojPoena, int godina) {
        this.naziv = naziv;
        this.brojPoena = brojPoena;
        this.godina = godina;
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

    public int getBrojPoena() {
        return brojPoena;
    }

    public void setBrojPoena(int brojPoena) {
        this.brojPoena = brojPoena;
    }

    public int getGodina() {
        return godina;
    }

    public void setGodina(int godina) {
        this.godina = godina;
    }

    public Smer getSmer() {
        return smer;
    }

    public void setSmer(Smer smer) {
        this.smer = smer;
    }

    public boolean isObavezan() {
        return brojPoena > 7;
    }
}
