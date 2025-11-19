package org.example.dao.jdbc.mapper;

import org.example.dao.model.FactionEntity;
import org.example.dao.model.WeaponEntity;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class WeaponMapToRs {
    public List<WeaponEntity> mapWeaponsListToRs(ResultSet rs) throws Exception {
        List<WeaponEntity> weaponEntityList = new ArrayList<>();
        // IF - para un solo resultado
        while (rs.next()) {
            weaponEntityList.add( new WeaponEntity(
                    rs.getInt("id"),
                    rs.getString("wname"),
                    rs.getDouble("wprice"))
            );
        }
        return weaponEntityList;
    }
}
