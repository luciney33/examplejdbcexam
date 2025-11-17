package org.example.dao.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class BattleEntity {
    private int id;
    private String bName;
    private String faction_one;
    private String faction_two;
    private String bPlace;
    private LocalDate bDate;
    private int idSpy;

}
