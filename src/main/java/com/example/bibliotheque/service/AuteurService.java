package com.example.bibliotheque.service;

import com.example.bibliotheque.dto.AuteurDTO;
import com.example.bibliotheque.entity.Auteur;
import com.example.bibliotheque.mapper.AuteurMapper;
import com.example.bibliotheque.repository.AuteurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuteurService {

    private final AuteurRepository auteurRepository;
    private final AuteurMapper auteurMapper;

    public List<AuteurDTO> findAll() {
        return auteurRepository.findAll().stream()
                .map(auteurMapper::toDto)
                .collect(Collectors.toList());
    }

    public AuteurDTO findById(Long id) {
        return auteurRepository.findById(id)
                .map(auteurMapper::toDto)
                .orElse(null);
    }

    public AuteurDTO save(AuteurDTO auteurDTO) {
        Auteur auteur = auteurMapper.toEntity(auteurDTO);
        Auteur savedAuteur = auteurRepository.save(auteur);
        return auteurMapper.toDto(savedAuteur);
    }

    public void delete(Long id) {
        auteurRepository.deleteById(id);
    }
}
