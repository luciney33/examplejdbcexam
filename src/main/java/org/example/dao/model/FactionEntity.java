package org.example.dao.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
public class FactionEntity {
    private String fName;
    private String contact;
    private String planet;
    private int numberControlledSystems;
    private LocalDate dateLastPurchase;
    // Relación (solo necesaria si vas a cargar armas anidadas en memoria)
    private List<WeaponEntity> weapons;
    public FactionEntity() {}
}
