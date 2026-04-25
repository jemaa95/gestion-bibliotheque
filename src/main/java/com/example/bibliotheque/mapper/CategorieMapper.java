package com.example.bibliotheque.mapper;

import com.example.bibliotheque.dto.CategorieDTO;
import com.example.bibliotheque.entity.Categorie;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategorieMapper {
    CategorieDTO toDto(Categorie categorie);
    Categorie toEntity(CategorieDTO categorieDTO);
}
