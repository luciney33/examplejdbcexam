package org.example.dao.jdbc.mapper;

import org.example.dao.model.FactionEntity;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FactionMapToRs {
    public FactionEntity mapFactionToRs(ResultSet rs) throws Exception {
        FactionEntity factionEntity = null;
        // IF - para un solo resultado
        if (rs.next()) {
            factionEntity = new FactionEntity(
                    rs.getString("fname"),
                    rs.getString("contact"),
                    rs.getString("planet"),
                    rs.getInt("number_controlled_systems"),
                    rs.getDate("date_last_purchase").toLocalDate(
                    )
            );
        }
        return factionEntity;
    }


    public List<FactionEntity> mapFactionsListToRs(ResultSet rs) throws Exception {
       List<FactionEntity> factionEntityList = new ArrayList<>();
        // IF - para un solo resultado
        while (rs.next()) {
            factionEntityList.add( new FactionEntity(
                    rs.getString("fname"),
                    rs.getString("contact"),
                    rs.getString("planet"),
                    rs.getInt("number_controlled_systems"),
                    rs.getDate("date_last_purchase").toLocalDate(
                    ))
            );
        }
        return factionEntityList;
    }
}
