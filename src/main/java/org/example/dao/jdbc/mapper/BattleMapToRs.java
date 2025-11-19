package org.example.dao.jdbc.mapper;

import org.example.dao.model.BattleEntity;
import org.example.dao.model.FactionEntity;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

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

    public List<BattleEntity> mapBattlesListToRs(ResultSet rs) throws Exception {
        List<BattleEntity> battleEntityList = new ArrayList<>();
        // IF - para un solo resultado
        while (rs.next()) {
            battleEntityList.add( new BattleEntity(
                    rs.getInt("id"),
                    rs.getString("bname"),
                    rs.getString("faction_one"),
                    rs.getString("faction_two"),
                    rs.getString("bplace"),
                    rs.getDate("bdate").toLocalDate(),
                    rs.getInt("id_spy"))
            );
        }
        return battleEntityList;
    }
}
