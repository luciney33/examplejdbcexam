package org.example.dao;

import org.example.dao.model.BattleEntity;
import org.example.dao.model.FactionEntity;

public interface BattleRepository {
    int save(BattleEntity battleEntity, FactionEntity factionEntity);
}
