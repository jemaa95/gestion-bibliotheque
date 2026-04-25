package com.example.bibliotheque.service;

import com.example.bibliotheque.dto.CategorieDTO;
import com.example.bibliotheque.entity.Categorie;
import com.example.bibliotheque.mapper.CategorieMapper;
import com.example.bibliotheque.repository.CategorieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategorieService {

    private final CategorieRepository categorieRepository;
    private final CategorieMapper categorieMapper;

    public List<CategorieDTO> findAll() {
        return categorieRepository.findAll().stream()
                .map(categorieMapper::toDto)
                .collect(Collectors.toList());
    }

    public CategorieDTO findById(Long id) {
        return categorieRepository.findById(id)
                .map(categorieMapper::toDto)
                .orElse(null);
    }

    public CategorieDTO save(CategorieDTO categorieDTO) {
        Categorie categorie = categorieMapper.toEntity(categorieDTO);
        Categorie savedCategorie = categorieRepository.save(categorie);
        return categorieMapper.toDto(savedCategorie);
    }

    public void delete(Long id) {
        categorieRepository.deleteById(id);
    }
}
