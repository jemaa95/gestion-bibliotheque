package com.example.bibliotheque.controller;

import com.example.bibliotheque.dto.LivreDTO;
import com.example.bibliotheque.service.LivreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livres")
@RequiredArgsConstructor
public class LivreController {

    private final LivreService livreService;

    @GetMapping
    public ResponseEntity<List<LivreDTO>> getAllLivres() {
        return ResponseEntity.ok(livreService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivreDTO> getLivreById(@PathVariable Long id) {
        LivreDTO livre = livreService.findById(id);
        if (livre != null) {
            return ResponseEntity.ok(livre);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<LivreDTO> createLivre(@RequestBody LivreDTO livreDTO) {
        return new ResponseEntity<>(livreService.save(livreDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivreDTO> updateLivre(@PathVariable Long id, @RequestBody LivreDTO livreDTO) {
        livreDTO.setId(id);
        return ResponseEntity.ok(livreService.save(livreDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivre(@PathVariable Long id) {
        livreService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
