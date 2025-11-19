package org.example.dao.jdbc.mapper;

import org.example.dao.model.WeaponEntity;
import org.example.dao.model.WeaponFactionsEntity;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class WeaponFactionMapToRs {
    public List<WeaponFactionsEntity> mapListToRs(ResultSet rs) throws Exception {
        List<WeaponFactionsEntity> weaponFactionsEntityList = new ArrayList<>();
        // IF - para un solo resultado
        while (rs.next()) {
            weaponFactionsEntityList.add( new WeaponFactionsEntity(
                    rs.getInt("id"),
                    rs.getString("name_faction"),
                    rs.getInt("id_weapon"))
            );
        }
        return weaponFactionsEntityList;
    }
}
