package org.example.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
public class FactionDTO {
    private String fName;
    private String contact;
    private String planet;
    private int numberControlledSystems;
    private LocalDate dateLastPurchase;

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("\n----- Factions -----\n")
                .append(" Name : ").append(fName).append("\n")
                .append(" Contact : ").append(contact).append("\n")
                .append(" Planet : ").append(planet).append("\n")
                .append(" Number of Controlled Systems : ").append(numberControlledSystems).append("\n")
                .append(" Date of Last Purchase : ").append(dateLastPurchase).append("\n")
                .append("----------------\n");
        return builder.toString();
    }

}
