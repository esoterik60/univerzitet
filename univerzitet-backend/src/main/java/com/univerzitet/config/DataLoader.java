package com.univerzitet.config;

import com.univerzitet.model.*;
import com.univerzitet.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private DepartmanRepository departmanRepository;

    @Autowired
    private SmerRepository smerRepository;

    @Autowired
    private PredmetRepository predmetRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public void run(String... args) throws Exception {
        // Kreiranje departmana
        Departman matematika = new Departman("PMF - Matematika");
        Departman biologija = new Departman("PMF - Biologija");
        Departman fon = new Departman("FON");

        departmanRepository.saveAll(Arrays.asList(matematika, biologija, fon));

        // Kreiranje smerova
        Smer smerIT = new Smer("Informacione tehnologije");
        smerIT.setDepartman(matematika);

        Smer smerMat = new Smer("Primenjena matematika");
        smerMat.setDepartman(matematika);

        Smer smerBio = new Smer("Molekularna biologija");
        smerBio.setDepartman(biologija);

        smerRepository.saveAll(Arrays.asList(smerIT, smerMat, smerBio));

        // Kreiranje predmeta
        Predmet p1 = new Predmet("Matematika 1", 8, 1);
        p1.setSmer(smerIT);

        Predmet p2 = new Predmet("Fizika", 6, 1);
        p2.setSmer(smerIT);

        Predmet p3 = new Predmet("Programiranje", 9, 1);
        p3.setSmer(smerIT);

        Predmet p4 = new Predmet("Engleski", 2, 1);
        p4.setSmer(smerIT);

        Predmet p5 = new Predmet("Baze podataka", 8, 2);
        p5.setSmer(smerMat);

        Predmet p6 = new Predmet("Algoritmi", 10, 2);
        p6.setSmer(smerIT);

        Predmet p7 = new Predmet("Web programiranje", 7, 2);
        p7.setSmer(smerIT);

        predmetRepository.saveAll(Arrays.asList(p1, p2, p3, p4, p5, p6, p7));

        // Kreiranje studenata
        Student s1 = new Student("Marko Marković", Arrays.asList(9.0, 8.0, 10.0), 19);
        s1.setSmer(smerIT);

        Student s2 = new Student("Jovana Jovanović", Arrays.asList(10.0, 10.0, 9.5), 20);
        s2.setSmer(smerMat);

        Student s3 = new Student("Petar Petrović", Arrays.asList(7.0, 6.5, 8.0), 19);
        s3.setSmer(smerIT);

        Student s4 = new Student("Ana Anić", Arrays.asList(9.5, 9.0, 10.0), 21);
        s4.setSmer(smerMat);

        Student s5 = new Student("Nikola Nikolić", Arrays.asList(8.0, 9.0, 8.5), 20);
        s5.setSmer(smerIT);

        Student s6 = new Student("Milica Milić", Arrays.asList(10.0, 9.5, 10.0), 19);
        s6.setSmer(smerBio);

        studentRepository.saveAll(Arrays.asList(s1, s2, s3, s4, s5, s6));

        System.out.println("✓ Podaci uspešno učitani u bazu!");
    }
}
