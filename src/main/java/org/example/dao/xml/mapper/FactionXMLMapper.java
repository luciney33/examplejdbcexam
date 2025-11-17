package org.example.dao.xml.mapper;

import org.example.dao.model.FactionEntity;
import org.example.dao.model.WeaponEntity;
import org.example.dao.xml.model.FactionEntityXML;
import org.example.dao.xml.model.FactionsEntityXML;
import org.example.dao.xml.model.WeaponEntityXML;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// unmarshal xml to entity
public class FactionXMLMapper {
    public FactionEntity toFactionEntity(FactionEntityXML factionEntityXML) {
        if (factionEntityXML == null) {
            return null;
        }
        FactionEntity factionEntity = new FactionEntity();
        factionEntity.setFName(factionEntityXML.getfName());
        factionEntity.setContact(factionEntityXML.getContact());
        factionEntity.setPlanet(factionEntityXML.getPlanet());
        factionEntity.setNumberControlledSystems(factionEntityXML.getNumberControlledSystems());
        factionEntity.setDateLastPurchase(factionEntityXML.getDateLastPurchase());
        return factionEntity;
    }



    public List<WeaponEntity> toWeaponsEntity (List<WeaponEntityXML> weaponEntityXmlList) {
        if (weaponEntityXmlList == null) {
            return new ArrayList<>();
        }
        return weaponEntityXmlList.stream()
                .map(m -> {
                    WeaponEntity weaponEntity = new WeaponEntity();
                    weaponEntity.setWName(m.getwName());
                    weaponEntity.setWPrice(m.getwPrice());
                    return weaponEntity;
                })
                .collect(Collectors.toList());
    }

    public List<FactionEntity> toFactionssEntity (List<FactionEntityXML> factionEntityXmlList) {
        if (factionEntityXmlList == null) {
            return new ArrayList<>();
        }
        return factionEntityXmlList.stream()
                .map(f -> {
                    FactionEntity factionEntity = new FactionEntity();
                    factionEntity.setFName(f.getfName());
                    factionEntity.setContact(f.getContact());
                    factionEntity.setPlanet(f.getPlanet());
                    factionEntity.setNumberControlledSystems(f.getNumberControlledSystems());
                    factionEntity.setDateLastPurchase(f.getDateLastPurchase());
                    return factionEntity;
                })
                .collect(Collectors.toList());
    }

}
