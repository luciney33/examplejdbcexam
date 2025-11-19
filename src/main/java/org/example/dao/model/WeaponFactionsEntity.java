package org.example.dao.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WeaponFactionsEntity {
    private int id;
    private String nFaction;
    private int idWeapon;

    public WeaponFactionsEntity(){}

}
