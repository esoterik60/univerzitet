package com.univerzitet.controller;

import com.univerzitet.model.Smer;
import com.univerzitet.repository.SmerRepository;
import com.univerzitet.repository.DepartmanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/smerovi")
@CrossOrigin(origins = "*")
public class SmerController {

    @Autowired
    private SmerRepository smerRepository;

    @Autowired
    private DepartmanRepository departmanRepository;

    @GetMapping
    public List<Smer> getAllSmerovi() {
        return smerRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Smer> getSmerById(@PathVariable Long id) {
        return smerRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Smer> createSmer(@RequestBody Smer smer) {
        if (smer.getDepartman() != null && smer.getDepartman().getId() != null) {
            departmanRepository.findById(smer.getDepartman().getId())
                    .ifPresent(smer::setDepartman);
        }
        Smer saved = smerRepository.save(smer);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Smer> updateSmer(@PathVariable Long id, @RequestBody Smer smerDetails) {
        return smerRepository.findById(id)
                .map(smer -> {
                    smer.setNaziv(smerDetails.getNaziv());
                    if (smerDetails.getDepartman() != null && smerDetails.getDepartman().getId() != null) {
                        departmanRepository.findById(smerDetails.getDepartman().getId())
                                .ifPresent(smer::setDepartman);
                    }
                    return ResponseEntity.ok(smerRepository.save(smer));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSmer(@PathVariable Long id) {
        if (smerRepository.existsById(id)) {
            smerRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public List<Smer> searchSmerovi(@RequestParam String naziv) {
        return smerRepository.searchByNaziv(naziv);
    }

    @GetMapping("/departman/{departmanId}")
    public List<Smer> getSmeroviByDepartmanId(@PathVariable Long departmanId) {
        return smerRepository.findByDepartmanId(departmanId);
    }
}
