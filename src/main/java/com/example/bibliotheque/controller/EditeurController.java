package com.example.bibliotheque.controller;

import com.example.bibliotheque.dto.EditeurDTO;
import com.example.bibliotheque.service.EditeurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/editeurs")
@RequiredArgsConstructor
public class EditeurController {

    private final EditeurService editeurService;

    @GetMapping
    public ResponseEntity<List<EditeurDTO>> getAllEditeurs() {
        return ResponseEntity.ok(editeurService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EditeurDTO> getEditeurById(@PathVariable Long id) {
        EditeurDTO editeur = editeurService.findById(id);
        if (editeur != null) {
            return ResponseEntity.ok(editeur);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<EditeurDTO> createEditeur(@RequestBody EditeurDTO editeurDTO) {
        return new ResponseEntity<>(editeurService.save(editeurDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EditeurDTO> updateEditeur(@PathVariable Long id, @RequestBody EditeurDTO editeurDTO) {
        editeurDTO.setId(id);
        return ResponseEntity.ok(editeurService.save(editeurDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEditeur(@PathVariable Long id) {
        editeurService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
