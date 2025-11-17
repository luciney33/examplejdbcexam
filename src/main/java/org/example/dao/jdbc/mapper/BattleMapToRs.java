package org.example.dao.jdbc.mapper;

import org.example.dao.model.BattleEntity;

import java.sql.ResultSet;

public class BattleMapToRs {

    public BattleEntity mapBattleToRs(ResultSet rs) throws Exception {
        BattleEntity battleEntity = null;
        // IF - para un solo resultado
        if (rs.next()) {
            battleEntity = new BattleEntity(
                    rs.getInt("id"),
                    rs.getString("bname"),
                    rs.getString("faction_one"),
                    rs.getString("faction_two"),
                    rs.getString("bplace"),
                    rs.getDate("bdate").toLocalDate(),
                    rs.getInt("id_spy")
            );
        }
        return battleEntity;
    }
}
