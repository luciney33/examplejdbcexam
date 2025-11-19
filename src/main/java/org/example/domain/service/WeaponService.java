package org.example.domain.service;

import jakarta.inject.Inject;
import org.example.dao.model.WeaponEntity;
import org.example.domain.mappers.WeaponMapToDto;
import org.example.domain.model.WeaponsDTO;

import java.util.List;


public class WeaponService {
    private final FactionRepositoryImp factionRepository;
    private final WeaponMapToDto weaponMapper;

    @Inject
    public WeaponService(FactionRepositoryImp factionRepository, WeaponMapToDto weaponMapper) {
        this.factionRepository = factionRepository;
        this.weaponMapper = weaponMapper;
    }

    // PUNTO 3: Actualizar precio de un arma
    public void updateWeaponPrice(String weaponName, double newPrice) {
        factionRepository.updateWeaponPrice(weaponName, newPrice);
    }

    // Obtener todas las armas
    public List<WeaponsDTO> getAllWeapons() {
        List<WeaponEntity> entities = factionRepository.getAllWeapons();
        return weaponMapper.entityListToDtoList(entities);
    }

    // Obtener armas de una facción
    public List<WeaponsDTO> getWeaponsByFaction(String factionName) {
        List<WeaponEntity> entities = factionRepository.getWeaponsByFaction(factionName);
        return weaponMapper.entityListToDtoList(entities);
    }
}
