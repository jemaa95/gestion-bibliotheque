package com.example.bibliotheque.service;

import com.example.bibliotheque.dto.LivreDTO;
import com.example.bibliotheque.entity.Livre;
import com.example.bibliotheque.mapper.LivreMapper;
import com.example.bibliotheque.repository.LivreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LivreService {

    private final LivreRepository livreRepository;
    private final LivreMapper livreMapper;

    public List<LivreDTO> findAll() {
        return livreRepository.findAll().stream()
                .map(livreMapper::toDto)
                .collect(Collectors.toList());
    }

    public LivreDTO findById(Long id) {
        return livreRepository.findById(id)
                .map(livreMapper::toDto)
                .orElse(null);
    }

    public LivreDTO save(LivreDTO livreDTO) {
        Livre livre = livreMapper.toEntity(livreDTO);
        Livre savedLivre = livreRepository.save(livre);
        return livreMapper.toDto(savedLivre);
    }

    public void delete(Long id) {
        livreRepository.deleteById(id);
    }
}
