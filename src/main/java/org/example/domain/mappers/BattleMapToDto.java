package org.example.domain.mappers;

import org.example.dao.model.BattleEntity;
import org.example.dao.model.FactionEntity;
import org.example.domain.model.BattleDTO;
import org.example.domain.model.FactionDTO;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


public class BattleMapToDto {
    public BattleEntity toEntity(BattleDTO battleDTO) {
        if (battleDTO == null) {
            return null;
        }
        return new BattleEntity(
                battleDTO.getId(),
                battleDTO.getBName(),
                battleDTO.getFaction_one(),
                battleDTO.getFaction_two(),
                battleDTO.getBPlace(),
                battleDTO.getBDate(),
                battleDTO.getIdSpy()
        );
    }

    public List<BattleDTO> entityListToDtoList(List<BattleEntity> entities) {
        if (entities == null || entities.isEmpty()) {
            return Collections.emptyList();
        }
        return entities.stream()
                .map(entity -> new BattleDTO(
                        entity.getId(),
                        entity.getBName(),
                        entity.getFaction_one(),
                        entity.getFaction_two(),
                        entity.getBPlace(),
                        entity.getBDate(),
                        entity.getIdSpy()
                ))
                .collect(Collectors.toList());
    }
}
