package com.univerzitet.repository;

import com.univerzitet.model.Smer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SmerRepository extends JpaRepository<Smer, Long> {

    List<Smer> findByDepartmanId(Long departmanId);

    @Query("SELECT s FROM Smer s WHERE LOWER(s.naziv) LIKE LOWER(CONCAT('%', :naziv, '%'))")
    List<Smer> searchByNaziv(String naziv);
}
