package org.example.dao.jdbc;

import jakarta.inject.Inject;
import org.example.common.Constantes;
import org.example.dao.jdbc.mapper.BattleMapToRs;
import org.example.dao.model.BattleEntity;
import org.example.dao.model.FactionEntity;
import org.example.dao.utilities.DBconnectionPool;
import org.example.dao.utilities.Queries;
import org.example.domain.error.AppError;
import org.example.domain.error.DataBaseError;

import java.sql.*;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class BattleRepositoryImp {
    private final Logger logger = Logger.getLogger(Constantes.LOGGER);
    private final DBconnectionPool db;
    private final BattleMapToRs mapper;

    @Inject
    public BattleRepositoryImp(DBconnectionPool db, BattleMapToRs mapper) {
        this.db = db;
        this.mapper = mapper;
    }


    public List<BattleEntity> getAll() {
        try (Connection con = db.getConnection();
             Statement myStatement = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY)
        ) {
            ResultSet battlesRs = myStatement.executeQuery(Queries.GET_ALL_BATTLES);
            return mapper.mapBattlesListToRs(battlesRs);
        } catch (SQLException e) {
            logger.log(Level.SEVERE,e.getMessage(),e);
            throw new DataBaseError(e.getMessage());
        }catch (Exception e) {
            e.printStackTrace();
            throw new AppError(e.getMessage());
        }
    }

    // PUNTO 2: Insertar batalla (creando facciones si no existen)
    public void insertBattle(String bName, String f1, String f2, String place, int spyId) throws SQLException {
        String checkFaction = "SELECT fname FROM faction WHERE fname = ?";
        String insertFaction = "INSERT INTO faction (fname, contact, planet, number_controlled_systems, date_last_purchase) VALUES (?, 'Unknown', 'Unknown', 0, NULL)";
        String insertBattle = "INSERT INTO battles (bname, faction_one, faction_two, bplace, bdate, id_spy) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = db.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement psCheck = con.prepareStatement(checkFaction);
                 PreparedStatement psBattle = con.prepareStatement(Queries.SaveBattle, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement psFactionBattle = con.prepareStatement(Queries.SAVE_FACTIONS)){

                // --- LOGICA FACCIÓN 1 ---
                psCheck.setString(1, f1);
                try (ResultSet rs1 = psCheck.executeQuery()) {
                    if (!rs1.next()) { // Si no existe
                        logger.info("Creando facción 1: " + f1);
                        psFactionBattle.setString(1, f1);
                        // El resto de parámetros están hardcodeados en la query o se ponen aquí
                        psFactionBattle.executeUpdate();
                    }
                }

                // --- LOGICA FACCIÓN 2 ---
                psCheck.setString(1, f2); // Reutilizamos el PS cambiando el parámetro
                try (ResultSet rs2 = psCheck.executeQuery()) {
                    if (!rs2.next()) { // Si no existe
                        logger.info("Creando facción 2: " + f2);
                        psFactionBattle.setString(1, f2); // Actualizamos parámetro para la segunda inserción
                        psFactionBattle.executeUpdate();
                    }
                }

                // --- LOGICA BATALLA ---
                psBattle.setString(1, bName);
                psBattle.setString(2, f1);
                psBattle.setString(3, f2);
                psBattle.setString(4, place);
                psBattle.setDate(5, Date.valueOf(LocalDate.now()));
                psBattle.setInt(6, spyId);
                psBattle.executeUpdate();

                con.commit();
            System.out.println("Batalla registrada correctamente.");

        } catch (SQLException e) {
                con.rollback();
            e.printStackTrace();
        } finally {
                con.setAutoCommit(true);
        }
        } catch (SQLException e) {
            throw new DataBaseError("DB connection error: " + e.getMessage());
        }
    }

    // PUNTO 6: Borrar Espía y sus batallas
    public void deleteSpyAndBattles(String spyName) {
        String sqlGetId = "SELECT id FROM spies WHERE sname = ?";
        String sqlDelBattles = "DELETE FROM battles WHERE id_spy = ?";
        String sqlDelSpy = "DELETE FROM spies WHERE id = ?";
        try (Connection con = db.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement psGetId = con.prepareStatement(sqlGetId);
                 PreparedStatement psDelBattles = con.prepareStatement(sqlDelBattles);
                 PreparedStatement psDelSpy = con.prepareStatement(sqlDelSpy)) {

                // 1. Obtener ID del espía
                psGetId.setString(1, spyName);
                int spyId = -1;

                try (ResultSet rs = psGetId.executeQuery()) {
                    if (rs.next()) {
                        spyId = rs.getInt("id");
                    }
                }

                if (spyId != -1) {
                    // 2. Borrar batallas del espía
                    psDelBattles.setInt(1, spyId);
                    psDelBattles.executeUpdate();

                    // 3. Borrar espía
                    psDelSpy.setInt(1, spyId);
                    psDelSpy.executeUpdate();

                    con.commit();
                    logger.info("Espía " + spyName + " eliminado correctamente.");
                } else {
                    con.rollback();
                    logger.warning("Espía " + spyName + " no encontrado.");
                    throw new AppError("Espía no encontrado: " + spyName);
                }

            } catch (SQLException e) {
                con.rollback();
                logger.log(Level.SEVERE, e.getMessage(), e);
                throw new DataBaseError(e.getMessage());
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage(), e);
            throw new DataBaseError("DB connection error: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            throw new AppError(e.getMessage());
        }
    }
    // PUNTO 8: Batallas reportadas por un espía
    public List<BattleEntity> getBattlesBySpy(String spyName) {
        String sql = "SELECT b.bname, s.sname FROM battles b JOIN spies s ON b.id_spy = s.id WHERE s.sname = ?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(Queries.GET_BATTLES_BY_SPY_NAME)) {

            ps.setString(1, spyName);

            try (ResultSet rs = ps.executeQuery()) {
                return mapper.mapBattlesListToRs(rs);
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage(), e);
            throw new DataBaseError(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            throw new AppError(e.getMessage());
        }
    }
}
