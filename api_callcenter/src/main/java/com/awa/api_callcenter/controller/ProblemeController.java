package com.awa.api_callcenter.controller;


import com.awa.api_callcenter.dto.ProblemeDTO;
import com.awa.api_callcenter.service.ProblemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problemes")
public class ProblemeController {

    @Autowired
    private ProblemeService problemeService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')") // ← OK ici si tu veux restreindre la création directe
    public ResponseEntity<ProblemeDTO> create(@RequestBody ProblemeDTO problemeDTO) {
        return ResponseEntity.ok(problemeService.save(problemeDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProblemeDTO> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(problemeService.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @GetMapping
    public ResponseEntity<List<ProblemeDTO>> getAll() {
        return ResponseEntity.ok(problemeService.findAll());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProblemeDTO> updateProbleme(@PathVariable Long id, @RequestBody ProblemeDTO problemeDTO) {
        try {
            return ResponseEntity.ok(problemeService.updateProbleme(id, problemeDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteProbleme(@PathVariable Long id) {
        try {
            problemeService.deleteProbleme(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


}