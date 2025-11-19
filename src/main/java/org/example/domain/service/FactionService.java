package org.example.domain.service;

import jakarta.inject.Inject;
import org.example.dao.jdbc.FactionRepositoryImp;
import org.example.dao.model.FactionEntity;
import org.example.dao.xml.FactionsRepositoryXML;
import org.example.dao.xml.mapper.FactionXMLMapper;
import org.example.dao.xml.model.FactionEntityXML;
import org.example.domain.model.FactionDTO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FactionService {
    private final FactionRepositoryImp factionRepository;
    private final FactionsRepositoryXML factionsRepositoryXML;
    private final FactionMapDto factionMapper;
    private final WeaponMapToDto weaponMapper;
    private final FactionXMLMapper factionXMLMapper;

    @Inject
    public FactionService(
            FactionRepositoryImp factionRepository,
            FactionsRepositoryXML factionsRepositoryXML,
            FactionMapDto factionMapper,
            WeaponMapToDto weaponMapper,
            FactionXMLMapper factionXMLMapper) {
        this.factionRepository = factionRepository;
        this.factionsRepositoryXML = factionsRepositoryXML;
        this.factionMapper = factionMapper;
        this.weaponMapper = weaponMapper;
        this.factionXMLMapper = factionXMLMapper;
    }

    // PUNTO 4: Obtener todas las facciones desde BD
    public List<FactionDTO> getAllFactions() {
        List<FactionEntity> entities = factionRepository.getAllFactions();
        return factionMapper.entityListToDtoList(entities);
    }

    // PUNTO 4: Obtener todas las armas desde BD
    public List<WeaponsDTO> getAllWeapons() {
        List<WeaponEntity> entities = factionRepository.getAllWeapons();
        return weaponMapper.entityListToDtoList(entities);
    }

    // PUNTO 5: Obtener armas de una facción específica
    public List<WeaponsDTO> getWeaponsByFaction(String factionName) {
        List<WeaponEntity> entities = factionRepository.getWeaponsByFaction(factionName);
        return weaponMapper.entityListToDtoList(entities);
    }

    // PUNTO 7: Armas compradas por una facción desde una fecha
    public List<SaleDTO> getPurchasedWeaponsByFaction(String factionName, String dateFrom) {
        // Nota: Necesitarás crear SaleDTO y SaleMapToDto
        List<SaleEntity> entities = factionRepository.getPurchasedWeaponsByFaction(factionName, dateFrom);
        // return saleMapper.entityListToDtoList(entities);
        return null; // Temporal hasta que crees SaleDTO
    }

    // PUNTO 9: Actualizar nombre de facción
    public void updateFactionName(String oldName, String newName) {
        factionRepository.updateFactionName(oldName, newName);
    }

    // PUNTO 10: Eliminar armas no vendidas
    public int deleteUnsoldWeapons() {
        return factionRepository.deleteUnsoldWeapons();
    }

    // PUNTO 11: Eliminar todos los datos de una facción
    public void deleteFactionData(String factionName) {
        factionRepository.deleteFactionData(factionName);
    }

    // ========== MÉTODOS PARA XML ==========

    // Obtener todas las facciones desde XML
    public List<FactionDTO> getAllFactionsFromXML() {
        List<FactionEntityXML> xmlEntities = factionsRepositoryXML.getAll();
        List<FactionEntity> entities = factionXMLMapper.toFactionsListEntity(xmlEntities);
        return factionMapper.entityListToDtoList(entities);
    }

    // Obtener una facción específica desde XML con sus armas
    public FactionDTO getFactionFromXML(String factionName) {
        List<FactionEntityXML> xmlEntities = factionsRepositoryXML.getAll();

        FactionEntityXML factionXML = xmlEntities.stream()
                .filter(f -> f.getfName().equals(factionName))
                .findFirst()
                .orElse(null);

        if (factionXML == null) {
            return null;
        }

        FactionEntity entity = factionXMLMapper.toFactionEntity(factionXML);
        return factionMapper.toFactionDTO(entity);
    }

    // Obtener armas de una facción desde XML
    public List<WeaponsDTO> getWeaponsFromXML(String factionName) {
        List<FactionEntityXML> xmlEntities = factionsRepositoryXML.getAll();

        FactionEntityXML factionXML = xmlEntities.stream()
                .filter(f -> f.getfName().equals(factionName))
                .findFirst()
                .orElse(null);

        if (factionXML == null) {
            return List.of();
        }

        List<WeaponEntity> weaponEntities = factionXMLMapper.toWeaponsEntity(factionXML);
        return weaponMapper.entityListToDtoList(weaponEntities);
    }
}
