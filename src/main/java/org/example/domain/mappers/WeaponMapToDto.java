package org.example.domain.mappers;

import org.example.dao.model.FactionEntity;
import org.example.dao.model.WeaponEntity;
import org.example.domain.model.FactionDTO;
import org.example.domain.model.WeaponsDTO;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class WeaponMapToDto {
    public List<WeaponsDTO> entityListToDtoList(List<WeaponEntity> entities) {
        if (entities == null || entities.isEmpty()) {
            return Collections.emptyList();
        }
        return entities.stream()
                .map(entity -> new WeaponsDTO(
                        entity.getId(),
                        entity.getWName(),
                        entity.getWPrice()
                ))
                .collect(Collectors.toList());
    }

    public WeaponsDTO toDTO(WeaponEntity weaponEntity) {
        if (weaponEntity == null) {
            return null;
        }
        return new WeaponsDTO(
                weaponEntity.getId(),
                weaponEntity.getWName(),
                weaponEntity.getWPrice()
        );
    }

    public WeaponEntity toentity (WeaponsDTO weaponsDTO) {
        if (weaponsDTO == null) {
            return null;
        }
        return new WeaponEntity(
                weaponsDTO.getId(),
                weaponsDTO.getWName(),
                weaponsDTO.getWPrice()
        );
    }
}
