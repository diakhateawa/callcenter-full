package com.awa.api_callcenter.controller;

import com.awa.api_callcenter.dto.ClientDTO;
import com.awa.api_callcenter.dto.ProblemeDTO;
import com.awa.api_callcenter.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
//@CrossOrigin(origins = "http://localhost:4200")
public class ClientController {
    @Autowired
    private ClientService clientService;
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ClientDTO> create(@RequestBody ClientDTO clientDTO) {
        return ResponseEntity.ok(clientService.save(clientDTO));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ClientDTO> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(clientService.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
    @GetMapping
    public ResponseEntity<List<ClientDTO>> getAll() {
        return ResponseEntity.ok(clientService.findAll());
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ClientDTO> updateClient(@PathVariable Long id, @RequestBody ClientDTO clientDTO) {
        try {
            return ResponseEntity.ok(clientService.updateClient(id, clientDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        try {
            clientService.deleteClient(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/{id}/problemes")
    public ResponseEntity<List<ProblemeDTO>> getProblemesByClientId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(clientService.findProblemesByClientId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


    @PutMapping("/{clientId}/problemes/{problemeId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProblemeDTO> updateProbleme(
            @PathVariable Long clientId,
            @PathVariable Long problemeId,
            @RequestBody ProblemeDTO problemeDTO) {
        try {
            // Logique de mise à jour
            ProblemeDTO updated = clientService.updateProbleme(clientId, problemeId, problemeDTO);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/{clientId}/problemes")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProblemeDTO> createProbleme(
            @PathVariable Long clientId,
            @RequestBody ProblemeDTO problemeDTO) {
        try {
            problemeDTO.setClientId(clientId); // Important !
            ProblemeDTO created = clientService.createProbleme(clientId, problemeDTO);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


    // src/main/java/com/awa/api_callcenter/controller/ClientController.java
    @GetMapping("/search")
    public ResponseEntity<List<ClientDTO>> search(@RequestParam String q) {
        List<ClientDTO> results = clientService.searchClients(q);
        return ResponseEntity.ok(results);
    }

}