package org.example.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WeaponsFactionsDTO {
    private int id;
    private String nFaction;
    private int idWeapon;

}
