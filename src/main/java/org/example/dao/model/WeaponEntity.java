package org.example.dao.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Optional;

@Data
@AllArgsConstructor
public class WeaponEntity {
    private int id;
    private String wName;
    private Double wPrice;

    public WeaponEntity() {}


}
