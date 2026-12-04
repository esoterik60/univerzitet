package com.univerzitet.repository;

import com.univerzitet.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByBrojGodina(int brojGodina);

    List<Student> findBySmerId(Long smerId);

    @Query("SELECT s FROM Student s WHERE LOWER(s.ime) LIKE LOWER(CONCAT('%', :ime, '%'))")
    List<Student> searchByIme(String ime);
}
