package org.example.dao.xml.mapper;

import org.example.dao.model.FactionEntity;
import org.example.dao.model.WeaponEntity;
import org.example.dao.model.WeaponFactionsEntity;
import org.example.dao.xml.model.FactionEntityXML;
import org.example.dao.xml.model.WeaponEntityXML;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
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


    // Convierte la lista de <weapon> del XML a la entidad de BD WeaponEntity usando lambdas
    public List<WeaponEntity> toWeaponsEntity(FactionEntityXML factionEntityXML) {
        if (factionEntityXML == null || factionEntityXML.getWeapons() == null) return List.of();
        return factionEntityXML.getWeapons().stream()
                .filter(Objects::nonNull)
                .map((WeaponEntityXML w) -> new WeaponEntity(0, w.getwName(), w.getwPrice()))
                .collect(Collectors.toList());
    }


    // Crea las entidades para la tabla de unión; si se proporcionan weaponEntities con ids, las usa,
    // si no, deja idWeapon = 0 para que la capa DAO lo resuelva.
    public List<WeaponFactionsEntity> toWeaponsFactionsEntity(FactionEntityXML factionEntityXML, List<WeaponEntity> weaponEntities) {
        if (factionEntityXML == null || factionEntityXML.getWeapons() == null) return List.of();

        Map<String, Integer> nameToId = (weaponEntities == null)
                ? Map.of()
                : weaponEntities.stream()
                .filter(Objects::nonNull)
                .filter(we -> we.getWName() != null)
                .collect(Collectors.toMap(WeaponEntity::getWName, WeaponEntity::getId, (a, b) -> a));

        return factionEntityXML.getWeapons().stream()
                .map(w -> {
                    int idWeapon = nameToId.getOrDefault(w.getwName(), 0);
                    return new WeaponFactionsEntity(0, factionEntityXML.getfName(), idWeapon);
                })
                .collect(Collectors.toList());

    }

    public List<FactionEntity> toFactionsListEntity(List<FactionEntityXML> factionEntityXmlList) {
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
