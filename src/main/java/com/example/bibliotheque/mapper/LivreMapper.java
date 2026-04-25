package com.example.bibliotheque.mapper;

import com.example.bibliotheque.dto.LivreDTO;
import com.example.bibliotheque.entity.Livre;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {AuteurMapper.class, CategorieMapper.class, EditeurMapper.class})
public interface LivreMapper {
    LivreDTO toDto(Livre livre);
    Livre toEntity(LivreDTO livreDTO);
}
