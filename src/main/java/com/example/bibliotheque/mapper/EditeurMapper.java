package com.example.bibliotheque.mapper;

import com.example.bibliotheque.dto.EditeurDTO;
import com.example.bibliotheque.entity.Editeur;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EditeurMapper {
    EditeurDTO toDto(Editeur editeur);
    Editeur toEntity(EditeurDTO editeurDTO);
}
