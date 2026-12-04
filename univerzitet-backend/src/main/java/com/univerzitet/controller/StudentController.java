package com.univerzitet.controller;

import com.univerzitet.model.Student;
import com.univerzitet.repository.StudentRepository;
import com.univerzitet.repository.SmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/studenti")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SmerRepository smerRepository;

    @GetMapping
    public List<Student> getAllStudenti() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        if (student.getSmer() != null && student.getSmer().getId() != null) {
            smerRepository.findById(student.getSmer().getId())
                    .ifPresent(student::setSmer);
        }
        Student saved = studentRepository.save(student);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        return studentRepository.findById(id)
                .map(student -> {
                    student.setIme(studentDetails.getIme());
                    student.setOcene(studentDetails.getOcene());
                    student.setBrojGodina(studentDetails.getBrojGodina());
                    if (studentDetails.getSmer() != null && studentDetails.getSmer().getId() != null) {
                        smerRepository.findById(studentDetails.getSmer().getId())
                                .ifPresent(student::setSmer);
                    }
                    return ResponseEntity.ok(studentRepository.save(student));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/brucosi")
    public List<Student> getBrucosi() {
        return studentRepository.findByBrojGodina(19);
    }

    @GetMapping("/najbolji")
    public ResponseEntity<Student> getNajboljiStudent() {
        return studentRepository.findAll().stream()
                .max(Comparator.comparingDouble(Student::prosek))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Student> searchStudenti(@RequestParam String ime) {
        return studentRepository.searchByIme(ime);
    }

    @GetMapping("/smer/{smerId}")
    public List<Student> getStudentiBySmerId(@PathVariable Long smerId) {
        return studentRepository.findBySmerId(smerId);
    }
}
