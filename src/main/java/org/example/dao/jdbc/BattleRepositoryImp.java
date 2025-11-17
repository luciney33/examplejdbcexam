package org.example.dao.jdbc;

import jakarta.inject.Inject;
import org.example.dao.BattleRepository;
import org.example.dao.jdbc.mapper.BattleMapToRs;
import org.example.dao.model.BattleEntity;
import org.example.dao.model.FactionEntity;
import org.example.dao.utilities.DBconnectionPool;
import org.example.dao.utilities.Queries;

import java.sql.*;
import java.util.logging.Level;

public class BattleRepositoryImp implements BattleRepository {
    private final DBconnectionPool db;
    private final BattleMapToRs mapper;

    @Inject
    public BattleRepositoryImp(DBconnectionPool db, BattleMapToRs mapper) {
        this.db = db;
        this.mapper = mapper;
    }

    @Override
    public int save(BattleEntity battleEntity, FactionEntity factionEntity) {
//        try (Connection con = db.getConnection();
//             PreparedStatement ps = con.prepareStatement(Queries.SaveBattle, Statement.RETURN_GENERATED_KEYS)) {
//            ps.setString(1, article.getName());
//            ps.setInt(2, article.getNPaperId());
//            ps.setInt(3, article.getType().getId());
//            ps.executeUpdate();
//            ResultSet rs = ps.getGeneratedKeys();
//            rs.next();
//            article.setId(rs.getInt(1));
//            return article.getId();
//
//        } catch (SQLException e) {
//            logger.log(Level.SEVERE,e.getMessage(),e);
//            throw new DataBaseError(e.getMessage());
//        }catch (Exception e) {
//            e.printStackTrace();
//            throw new AppError(e.getMessage());
//        }
//    }
}
