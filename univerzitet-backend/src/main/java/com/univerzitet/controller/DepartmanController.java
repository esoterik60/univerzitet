package com.univerzitet.controller;

import com.univerzitet.model.Departman;
import com.univerzitet.repository.DepartmanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departmani")
@CrossOrigin(origins = "*")
public class DepartmanController {

    @Autowired
    private DepartmanRepository departmanRepository;

    @GetMapping
    public List<Departman> getAllDepartmani() {
        return departmanRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Departman> getDepartmanById(@PathVariable Long id) {
        return departmanRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Departman> createDepartman(@RequestBody Departman departman) {
        Departman saved = departmanRepository.save(departman);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Departman> updateDepartman(@PathVariable Long id, @RequestBody Departman departmanDetails) {
        return departmanRepository.findById(id)
                .map(departman -> {
                    departman.setNaziv(departmanDetails.getNaziv());
                    return ResponseEntity.ok(departmanRepository.save(departman));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartman(@PathVariable Long id) {
        if (departmanRepository.existsById(id)) {
            departmanRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
