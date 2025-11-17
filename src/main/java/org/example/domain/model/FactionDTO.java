package org.example.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class FactionDTO {
    private String fName;
    private String contact;
    private String planet;
    private int numberControlledSystems;
    private LocalDate dateLastPurchase;

}
