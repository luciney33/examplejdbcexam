package org.example.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class SaleDTO {
    private int id;
    private int idWeaponFaction;
    private int units;
    private LocalDate slDate;

}
