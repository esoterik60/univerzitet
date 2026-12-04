package com.univerzitet.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "studenti")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ime;

    @ElementCollection
    @CollectionTable(name = "ocene", joinColumns = @JoinColumn(name = "student_id"))
    @Column(name = "ocena")
    private List<Double> ocene = new ArrayList<>();

    private int brojGodina;

    @ManyToOne
    @JoinColumn(name = "smer_id")
    private Smer smer;

    public Student() {
    }

    public Student(String ime, List<Double> ocene, int brojGodina) {
        this.ime = ime;
        this.ocene = ocene != null ? new ArrayList<>(ocene) : new ArrayList<>();
        this.brojGodina = brojGodina;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public List<Double> getOcene() {
        return ocene;
    }

    public void setOcene(List<Double> ocene) {
        this.ocene = ocene;
    }

    public int getBrojGodina() {
        return brojGodina;
    }

    public void setBrojGodina(int brojGodina) {
        this.brojGodina = brojGodina;
    }

    public Smer getSmer() {
        return smer;
    }

    public void setSmer(Smer smer) {
        this.smer = smer;
    }

    public double prosek() {
        if (ocene == null || ocene.isEmpty()) {
            return 0.0;
        }
        double suma = 0.0;
        for (Double ocena : ocene) {
            suma += ocena;
        }
        return suma / ocene.size();
    }
}
