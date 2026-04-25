package com.example.bibliotheque.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LivreDTO {
    private Long id;
    private String titre;
    private int pages;
    private LocalDate datePublication;
    private AuteurDTO auteur;
    private CategorieDTO categorie;
    private EditeurDTO editeur;
}
