package com.univerzitet.repository;

import com.univerzitet.model.Predmet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PredmetRepository extends JpaRepository<Predmet, Long> {

    List<Predmet> findBySmerId(Long smerId);

    List<Predmet> findByGodina(int godina);

    @Query("SELECT p FROM Predmet p WHERE p.brojPoena > 7")
    List<Predmet> findObavezni();

    @Query("SELECT p FROM Predmet p WHERE LOWER(p.naziv) LIKE LOWER(CONCAT('%', :naziv, '%'))")
    List<Predmet> searchByNaziv(String naziv);
}
