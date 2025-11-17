package org.example.domain.service;

import jakarta.inject.Inject;
import org.example.dao.model.FactionEntity;
import org.example.dao.model.WeaponEntity;
import org.example.dao.xml.FactionsRepositoryXML;
import org.example.dao.xml.mapper.FactionXMLMapper;
import org.example.dao.xml.model.FactionEntityXML;
import org.example.dao.xml.model.WeaponEntityXML;
import org.example.domain.mappers.FactionMapDto;
import org.example.domain.model.FactionDTO;

import java.util.ArrayList;
import java.util.List;

public class FactionService {
    private final FactionsRepositoryXML factionsRepositoryXML;
    private final FactionXMLMapper xmlMapper;
    private final FactionMapDto mapDto;

    @Inject
    public FactionService(FactionsRepositoryXML factionsRepositoryXML, FactionXMLMapper xmlMapper, FactionMapDto mapDto) {
        this.factionsRepositoryXML = factionsRepositoryXML;
        this.xmlMapper = xmlMapper;
        this.mapDto = mapDto;
    }

    public List<FactionDTO> getAllFaction() {
        List<FactionEntityXML> factionsssEntityXML = factionsRepositoryXML.getAll();
        for (FactionEntityXML factionEntityXML : factionsssEntityXML) {
            xmlMapper.toFactionEntity(factionEntityXML);
            List<WeaponEntityXML> weaponEntityXMLList = factionEntityXML.getWeapons();
            xmlMapper.toWeaponsEntity(weaponEntityXMLList);
        }
        List<FactionEntity> factionEntities = xmlMapper.toFactionssEntity(factionsssEntityXML);
        return mapDto.entityListToDtoList(factionEntities);
    }
}
