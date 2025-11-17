package org.example.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WeaponsDTO {
    private int id;
    private String wName;
    private Double wPrice;

}
