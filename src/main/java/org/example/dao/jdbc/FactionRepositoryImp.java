package org.example.dao.jdbc;

import jakarta.inject.Inject;
import org.example.common.Constantes;
import org.example.dao.jdbc.mapper.FactionMapToRs;
import org.example.dao.model.FactionEntity;
import org.example.dao.model.SaleEntity;
import org.example.dao.model.WeaponEntity;
import org.example.dao.model.WeaponFactionsEntity;
import org.example.dao.utilities.DBconnectionPool;
import org.example.dao.utilities.Queries;
import org.example.domain.error.AppError;
import org.example.domain.error.DataBaseError;

import java.sql.*;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FactionRepositoryImp {
    private final Logger logger = Logger.getLogger(Constantes.LOGGER);
    private final DBconnectionPool db;
    private final FactionMapToRs mapper;

    @Inject
    public FactionRepositoryImp(DBconnectionPool db, FactionMapToRs mapper) {
        this.db = db;
        this.mapper = mapper;
    }


    public List<FactionEntity> getAll() {
        try (Connection con = db.getConnection();
             Statement myStatement = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY)
        ) {
            ResultSet factionRs = myStatement.executeQuery(Queries.GET_ALL_FACTIONS);
            return mapper.mapFactionsListToRs(factionRs);
        } catch (SQLException e) {
            logger.log(Level.SEVERE,e.getMessage(),e);
            throw new DataBaseError(e.getMessage());
        }catch (Exception e) {
            e.printStackTrace();
            throw new AppError(e.getMessage());
        }
    }

    public void save(List<FactionEntity> factions) {
        try (Connection con = db.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement psFaction = con.prepareStatement(Queries.SAVE_FACTIONS);
                 PreparedStatement psWeapon = con.prepareStatement(Queries.SAVE_WEAPONS,Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement psWeaponFaction = con.prepareStatement(Queries.SAVE_WEAPONSFACTIONS,Statement.RETURN_GENERATED_KEYS))
            {

                for (FactionEntity f : factions) {
                psFaction.setString(1, f.getFName());
                psFaction.setString(2, f.getContact());
                psFaction.setString(3, f.getPlanet());
                psFaction.setInt(4, f.getNumberControlledSystems());
                psFaction.setDate(5, Date.valueOf(f.getDateLastPurchase().toString()));
                psFaction.executeUpdate();

                if (f.getWeapons() != null) {
                    for (WeaponEntity w : f.getWeapons()) {
                        psWeapon.setString(1, w.getWName());
                        psWeapon.setDouble(2, w.getWPrice());
                        psWeapon.executeUpdate();

                        ResultSet generatedKeyWeapon = psWeapon.getGeneratedKeys();
                        int generatedId = 0;
                        if (generatedKeyWeapon.next()) {
                            generatedId = generatedKeyWeapon.getInt(1);
                        }

                        psWeaponFaction.setString(1, f.getFName());
                        psWeaponFaction.setInt(2, generatedId);
                        psWeaponFaction.executeUpdate();

                    }
                }
            }

                con.commit();

            } catch (SQLException e) {
                con.rollback();
                throw new DataBaseError("Error inserting reader and credentials: " + e.getMessage());
            } finally {
                con.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new DataBaseError("DB connection error: " + e.getMessage());
        }

    }


    // PUNTO 1: Insertar y Rollback (Borrar inserción inmediatamente)
    public void testBrainDamageInsert() {
        try (Connection con = db.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement("INSERT INTO weapons (wname, wprice) VALUES (?, ?)")) {
                ps.setString(1, "Rebel Error Weapon");
                ps.setDouble(2, 0.0);
                ps.executeUpdate();
                System.out.println("Arma insertada...");

                con.rollback(); // <--- AQUÍ ESTÁ EL TRUCO
                System.out.println("Rollback ejecutado. Arma eliminada.");
            } catch (Exception e) {
                con.rollback();
            } finally {
                con.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new DataBaseError("DB connection error: " + e.getMessage());
        }
    }

    String sql = "UPDATE weapons SET wprice = ? WHERE wname = ?";
    // PUNTO 3: Actualizar precio de un arma
    public void updateWeaponPrice(String wName, double newPrice) {
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(Queries.UPDATE_WEAPON_PRICE)) {

            ps.setDouble(1, newPrice);
            ps.setString(2, wName);
            int rows = ps.executeUpdate();

            logger.info("Actualizado precio de " + wName + ". Filas afectadas: " + rows);

        } catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage(), e);
            throw new DataBaseError(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            throw new AppError(e.getMessage());
        }
    }


    // PUNTO 4: Seleccionar todas las facciones
    public List<FactionEntity> getAllFactions() {
        try (Connection con = db.getConnection();
             Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY)) {

            ResultSet rs = stmt.executeQuery(Queries.GET_ALL_FACTIONS);
            return mapper.mapFactionsListToRs(rs);

        } catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage(), e);
            throw new DataBaseError(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            throw new AppError(e.getMessage());
        }
    }




    // PUNTO 5: Nombre y precio de armas de una facción específica
    public List<WeaponEntity> getWeaponsByFaction(String factionName) {
        String sql = "SELECT w.wname, w.wprice FROM weapons w " +
            "JOIN weapons_factions wf ON w.id = wf.id_weapon " +
            "WHERE wf.name_faction = ?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, factionName);

            try (ResultSet rs = ps.executeQuery()) {
                return weaponMapper.mapWeaponsListToRs(rs);
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage(), e);
            throw new DataBaseError(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            throw new AppError(e.getMessage());
        }
    }

    // PUNTO 7: Armas compradas por una facción desde una fecha
    public List<SaleEntity> getPurchasedWeaponsByFaction(String factionName, String dateFrom) {
        String sql = "SELECT w.wname, w.wprice, s.units, s.sldate " +
            "FROM sales s " +
            "JOIN weapons_factions wf ON s.id_weapons_faction = wf.id " +
            "JOIN weapons w ON wf.id_weapon = w.id " +
            "WHERE wf.name_faction = ? AND s.sldate >= ?";
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, factionName);
            ps.setDate(2, Date.valueOf(LocalDate.parse(dateFrom)));

            try (ResultSet rs = ps.executeQuery()) {
                return mapper.mapSalesListToRs(rs);
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage(), e);
            throw new DataBaseError(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            throw new AppError(e.getMessage());
        }
    }


    // PUNTO 9: Actualizar el nombre de una facción (Manejo de PK/FK)
    public void updateFactionName(String oldName, String newName) {
        String sql = "UPDATE faction SET fname = ? WHERE fname = ?";
        "UPDATE weapons_factions SET name_faction = ? WHERE name_faction = ?";
        UPDATE battles SET faction_two = ? WHERE faction_two = ?
        try (Connection con = db.getConnection()) {
            con.setAutoCommit(false);

            try (Statement stmt = con.createStatement();
                 PreparedStatement psFaction = con.prepareStatement(Queries.UPDATE_FACTION_NAME);
                 PreparedStatement psWF = con.prepareStatement(Queries.UPDATE_WEAPONS_FACTIONS_NAME);
                 PreparedStatement psB1 = con.prepareStatement(Queries.UPDATE_BATTLES_FACTION_ONE);
                 PreparedStatement psB2 = con.prepareStatement(Queries.UPDATE_BATTLES_FACTION_TWO)) {

                // Desactivar checks de FK temporalmente
                stmt.execute("SET FOREIGN_KEY_CHECKS=0");

                // Actualizar facción
                psFaction.setString(1, newName);
                psFaction.setString(2, oldName);
                psFaction.executeUpdate();

                // Actualizar weapons_factions
                psWF.setString(1, newName);
                psWF.setString(2, oldName);
                psWF.executeUpdate();

                // Actualizar battles (faction_one)
                psB1.setString(1, newName);
                psB1.setString(2, oldName);
                psB1.executeUpdate();

                // Actualizar battles (faction_two)
                psB2.setString(1, newName);
                psB2.setString(2, oldName);
                psB2.executeUpdate();

                // Reactivar checks de FK
                stmt.execute("SET FOREIGN_KEY_CHECKS=1");

                con.commit();
                logger.info("Nombre de facción cambiado de " + oldName + " a " + newName);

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

    // PUNTO 10: Borrar armas no vendidas
    public int deleteUnsoldWeapons() {
        String sqlDeleteWF = "DELETE FROM weapons_factions WHERE id NOT IN (SELECT id_weapons_faction FROM sales)";
        // Luego borramos el arma si ya no tiene referencias en weapons_factions
        String sqlDeleteW = "DELETE FROM weapons WHERE id NOT IN (SELECT id_weapon FROM weapons_factions)";
        try (Connection con = db.getConnection()) {
            con.setAutoCommit(false);

            try (Statement stmt = con.createStatement()) {

                // 1. Borrar relaciones de weapons_factions que no están en sales
                stmt.executeUpdate(Queries.DELETE_UNSOLD_WEAPONS_FACTIONS);

                // 2. Borrar armas que no tienen relación en weapons_factions
                int rows = stmt.executeUpdate(Queries.DELETE_WEAPONS_WITHOUT_FACTIONS);

                con.commit();
                logger.info("Armas no vendidas eliminadas: " + rows);
                return rows;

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


    // PUNTO 11: Borrar todos los datos de una facción (Cascada manual)
    public void deleteFactionData(String fname) {
        String sqlSales = "DELETE FROM sales WHERE id_weapons_faction IN (SELECT id FROM weapons_factions WHERE name_faction = ?)";
        String psWF = "DELETE FROM weapons_factions WHERE name_faction = ?";
        String psBattle = "DELETE FROM battles WHERE faction_one = ? OR faction_two = ?";
        try (Connection con = db.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement psSales = con.prepareStatement(Queries.DELETE_SALES_BY_FACTION);
                 PreparedStatement psWF = con.prepareStatement(Queries.DELETE_WEAPONS_FACTIONS_BY_FACTION);
                 PreparedStatement psBattle = con.prepareStatement(Queries.DELETE_BATTLES_BY_FACTION);
                 PreparedStatement psFaction = con.prepareStatement(Queries.DELETE_FACTION)) {

                // 1. Borrar ventas asociadas
                psSales.setString(1, fname);
                psSales.executeUpdate();

                // 2. Borrar relaciones armas-facción
                psWF.setString(1, fname);
                psWF.executeUpdate();

                // 3. Borrar batallas donde participa
                psBattle.setString(1, fname);
                psBattle.setString(2, fname);
                psBattle.executeUpdate();

                // 4. Borrar la facción
                psFaction.setString(1, fname);
                psFaction.executeUpdate();

                con.commit();
                logger.info("Facción " + fname + " y todos sus datos eliminados.");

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

}
