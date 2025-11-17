package org.example.dao.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class SaleEntity {
    private int id;
    private int idWeaponFaction;
    private int units;
    private LocalDate slDate;

}
