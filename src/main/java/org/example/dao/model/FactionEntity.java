package org.example.dao.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class FactionEntity {
    private String fName;
    private String contact;
    private String planet;
    private int numberControlledSystems;
    private LocalDate dateLastPurchase;

    public FactionEntity() {}
}
