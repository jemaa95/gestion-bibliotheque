package com.example.bibliotheque.service;

import com.example.bibliotheque.dto.EditeurDTO;
import com.example.bibliotheque.entity.Editeur;
import com.example.bibliotheque.mapper.EditeurMapper;
import com.example.bibliotheque.repository.EditeurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EditeurService {

    private final EditeurRepository editeurRepository;
    private final EditeurMapper editeurMapper;

    public List<EditeurDTO> findAll() {
        return editeurRepository.findAll().stream()
                .map(editeurMapper::toDto)
                .collect(Collectors.toList());
    }

    public EditeurDTO findById(Long id) {
        return editeurRepository.findById(id)
                .map(editeurMapper::toDto)
                .orElse(null);
    }

    public EditeurDTO save(EditeurDTO editeurDTO) {
        Editeur editeur = editeurMapper.toEntity(editeurDTO);
        Editeur savedEditeur = editeurRepository.save(editeur);
        return editeurMapper.toDto(savedEditeur);
    }

    public void delete(Long id) {
        editeurRepository.deleteById(id);
    }
}
