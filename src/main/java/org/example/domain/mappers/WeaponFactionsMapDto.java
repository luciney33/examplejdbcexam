package org.example.domain.mappers;

import org.example.dao.model.WeaponEntity;
import org.example.dao.model.WeaponFactionsEntity;
import org.example.domain.model.WeaponsDTO;
import org.example.domain.model.WeaponsFactionsDTO;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class WeaponFactionsMapDto {

        public List<WeaponsFactionsDTO> entityListToDtoList(List<WeaponFactionsEntity> entities) {
            if (entities == null || entities.isEmpty()) {
                return Collections.emptyList();
            }
            return entities.stream()
                    .map(entity -> new WeaponsFactionsDTO(
                            entity.getId(),
                            entity.getNFaction(),
                            entity.getIdWeapon()
                    ))
                    .collect(Collectors.toList());
        }

        public WeaponsFactionsDTO toDTO(WeaponFactionsEntity weaponsEntity) {
            if (weaponsEntity == null) {
                return null;
            }
            return new WeaponsFactionsDTO(
                    weaponsEntity.getId(),
                    weaponsEntity.getNFaction(),
                    weaponsEntity.getIdWeapon()
            );
        }
}
