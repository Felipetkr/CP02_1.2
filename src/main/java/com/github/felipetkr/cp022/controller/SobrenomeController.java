package com.github.felipetkr.cp022.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.github.felipetkr.cp022.model.Sobrenome;
import com.github.felipetkr.cp022.repository.SobrenomeRepository;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sobrenomes")
public class SobrenomeController {

    private final SobrenomeRepository repository;

    public SobrenomeController(SobrenomeRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Sobrenome> create(@RequestBody Sobrenome sobrenome) {
        return ResponseEntity.ok(repository.save(sobrenome));
    }

    @GetMapping
    public ResponseEntity<List<Sobrenome>> findAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sobrenome> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sobrenome> update(@PathVariable Long id, @RequestBody Sobrenome sobrenome) {

        if (repository.existsById(id)) {
            sobrenome.setId(id);
            return ResponseEntity.ok(repository.save(sobrenome));
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}