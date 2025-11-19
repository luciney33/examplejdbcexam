package org.example.dao.utilities;

public class Queries {
    public static final String SaveBattle = "insert into Battles (bname, factor_one, factor_two, bplace, bdate, id_spy) values (?, ?, ?, ?, ?, ?)";

    public static final String GET_ALL_FACTIONS = "select * FROM faction";
    public static final String GET_ALL_WEAPONS = "select * FROM weapons";
    public static final String GET_ALL_BATTLES = "select * FROM battles";

    public static final String GET_ALL_WEAPONFACTIONS = "select f.*, w.wname, w.wprice FROM weapons_factions wf join faction f on wf.name_faction = f.fname join weapons w on wf.id_weapon = w.id ";
    public static final String SAVE_FACTIONS = "insert into faction (fname, contact, planet, number_controlled_systems, date_last_purchase) values (?, ?, ?, ?, ?)";
    public static final String SAVE_WEAPONS = "insert into weapons (wname, wprice) values (?, ?)";
    public static final String SAVE_WEAPONSFACTIONS = "insert into weapons_factions (name_faction, id_weapon) values (?, ?)";
    public static final String DELETE_WEAPON = "delete from weapons where id = ?";
    public static final String DELETE_WEAPONFACTION = "delete from weapons_factions where id_weapon = ?";






}
