package org.example.domain.service;

import jakarta.inject.Inject;
import org.example.dao.model.BattleEntity;
import org.example.dao.model.FactionEntity;
import org.example.domain.mappers.BattleMapToDto;
import org.example.domain.mappers.FactionMapDto;
import org.example.domain.model.BattleDTO;
import org.example.domain.model.FactionDTO;

import java.util.List;


public class BattleService {
    private final BattleRepositoryImp battleRepository;
    private final BattleMapToDto battleMapper;

    @Inject
    public BattleService(BattleRepositoryImp battleRepository, BattleMapToDto battleMapper) {
        this.battleRepository = battleRepository;
        this.battleMapper = battleMapper;
    }

    // Obtener todas las batallas
    public List<BattleDTO> getAllBattles() {
        List<BattleEntity> entities = battleRepository.getAll();
        return battleMapper.entityListToDtoList(entities);
    }

    // Insertar nueva batalla
    public void insertBattle(String bName, String faction1, String faction2, String place, int spyId) throws SQLException {
        battleRepository.insertBattle(bName, faction1, faction2, place, spyId);
    }

    // Eliminar espía y sus batallas
    public void deleteSpyAndBattles(String spyName) {
        battleRepository.deleteSpyAndBattles(spyName);
    }

    // Obtener batallas reportadas por un espía
    public List<BattleDTO> getBattlesBySpy(String spyName) {
        List<BattleEntity> entities = battleRepository.getBattlesBySpy(spyName);
        return battleMapper.entityListToDtoList(entities);
    }
}
