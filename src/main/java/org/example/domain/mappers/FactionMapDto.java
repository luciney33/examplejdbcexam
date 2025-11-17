package org.example.domain.mappers;

import org.example.dao.model.FactionEntity;
import org.example.domain.model.FactionDTO;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class FactionMapDto {
    public List<FactionDTO> entityListToDtoList(List<FactionEntity> entities) {
        if (entities == null || entities.isEmpty()) {
            return Collections.emptyList();
        }
        return entities.stream()
                .map(entity -> new FactionDTO(
                        entity.getFName(),
                        entity.getContact(),
                        entity.getPlanet(),
                        entity.getNumberControlledSystems(),
                        entity.getDateLastPurchase()
                ))
                .collect(Collectors.toList());
    }

    public FactionDTO toFactionDTO(FactionEntity factionEntity) {
        if (factionEntity == null) {
            return null;
        }
        return new FactionDTO(
                factionEntity.getFName(),
                factionEntity.getContact(),
                factionEntity.getPlanet(),
                factionEntity.getNumberControlledSystems(),
                factionEntity.getDateLastPurchase()
        );
    }
}
