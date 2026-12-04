package com.univerzitet.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "departmani")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tip_departmana")
public class Departman {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String naziv;

    @OneToMany(mappedBy = "departman", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Smer> smerovi = new ArrayList<>();

    public Departman() {
    }

    public Departman(String naziv) {
        this.naziv = naziv;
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

    public List<Smer> getSmerovi() {
        return smerovi;
    }

    public void setSmerovi(List<Smer> smerovi) {
        this.smerovi = smerovi;
    }
}
