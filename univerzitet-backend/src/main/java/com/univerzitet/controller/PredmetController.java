package com.univerzitet.controller;

import com.univerzitet.model.Predmet;
import com.univerzitet.repository.PredmetRepository;
import com.univerzitet.repository.SmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/predmeti")
@CrossOrigin(origins = "*")
public class PredmetController {

    @Autowired
    private PredmetRepository predmetRepository;

    @Autowired
    private SmerRepository smerRepository;

    @GetMapping
    public List<Predmet> getAllPredmeti() {
        return predmetRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Predmet> getPredmetById(@PathVariable Long id) {
        return predmetRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Predmet> createPredmet(@RequestBody Predmet predmet) {
        if (predmet.getSmer() != null && predmet.getSmer().getId() != null) {
            smerRepository.findById(predmet.getSmer().getId())
                    .ifPresent(predmet::setSmer);
        }
        Predmet saved = predmetRepository.save(predmet);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Predmet> updatePredmet(@PathVariable Long id, @RequestBody Predmet predmetDetails) {
        return predmetRepository.findById(id)
                .map(predmet -> {
                    predmet.setNaziv(predmetDetails.getNaziv());
                    predmet.setBrojPoena(predmetDetails.getBrojPoena());
                    predmet.setGodina(predmetDetails.getGodina());
                    if (predmetDetails.getSmer() != null && predmetDetails.getSmer().getId() != null) {
                        smerRepository.findById(predmetDetails.getSmer().getId())
                                .ifPresent(predmet::setSmer);
                    }
                    return ResponseEntity.ok(predmetRepository.save(predmet));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePredmet(@PathVariable Long id) {
        if (predmetRepository.existsById(id)) {
            predmetRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/obavezni")
    public List<Predmet> getObavezniPredmeti() {
        return predmetRepository.findObavezni();
    }

    @GetMapping("/search")
    public List<Predmet> searchPredmeti(@RequestParam String naziv) {
        return predmetRepository.searchByNaziv(naziv);
    }

    @GetMapping("/smer/{smerId}")
    public List<Predmet> getPredmetiBySmerId(@PathVariable Long smerId) {
        return predmetRepository.findBySmerId(smerId);
    }

    @GetMapping("/godina/{godina}")
    public List<Predmet> getPredmetiByGodina(@PathVariable int godina) {
        return predmetRepository.findByGodina(godina);
    }
}
