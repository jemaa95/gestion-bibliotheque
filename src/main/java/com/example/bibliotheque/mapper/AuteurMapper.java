package com.example.bibliotheque.mapper;

import com.example.bibliotheque.dto.AuteurDTO;
import com.example.bibliotheque.entity.Auteur;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuteurMapper {
    AuteurDTO toDto(Auteur auteur);
    Auteur toEntity(AuteurDTO auteurDTO);
}
