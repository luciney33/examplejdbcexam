package org.example.domain.mappers;

import org.example.dao.model.SaleEntity;
import org.example.domain.model.SaleDTO;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class SaleMapToDto {
    public List<SaleDTO> entityListToDtoList(List<SaleEntity> entities) {
        if (entities == null || entities.isEmpty()) {
            return Collections.emptyList();
        }
        return entities.stream()
                .map(entity -> new SaleDTO(
                        entity.getId(),
                        entity.getIdWeaponsFaction(),
                        entity.getUnits(),
                        entity.getSlDate()
                ))
                .collect(Collectors.toList());
    }

    public SaleDTO toDTO(SaleEntity saleEntity) {
        if (saleEntity == null) {
            return null;
        }
        return new SaleDTO(
                saleEntity.getId(),
                saleEntity.getIdWeaponsFaction(),
                saleEntity.getUnits(),
                saleEntity.getSlDate()
        );
    }

    public SaleEntity toEntity(SaleDTO saleDTO) {
        if (saleDTO == null) {
            return null;
        }
        return new SaleEntity(
                saleDTO.getId(),
                saleDTO.getIdWeaponsFaction(),
                saleDTO.getUnits(),
                saleDTO.getSlDate()
        );
    }