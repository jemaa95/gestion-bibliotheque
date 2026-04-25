package com.example.bibliotheque.controller;

import com.example.bibliotheque.dto.AuteurDTO;
import com.example.bibliotheque.service.AuteurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auteurs")
@RequiredArgsConstructor
public class AuteurController {

    private final AuteurService auteurService;

    @GetMapping
    public ResponseEntity<List<AuteurDTO>> getAllAuteurs() {
        return ResponseEntity.ok(auteurService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuteurDTO> getAuteurById(@PathVariable Long id) {
        AuteurDTO auteur = auteurService.findById(id);
        if (auteur != null) {
            return ResponseEntity.ok(auteur);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<AuteurDTO> createAuteur(@RequestBody AuteurDTO auteurDTO) {
        return new ResponseEntity<>(auteurService.save(auteurDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuteurDTO> updateAuteur(@PathVariable Long id, @RequestBody AuteurDTO auteurDTO) {
        auteurDTO.setId(id);
        return ResponseEntity.ok(auteurService.save(auteurDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuteur(@PathVariable Long id) {
        auteurService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
