package com.cine.Data;

import java.sql.Date;

public class Inventory extends Entity {
    public int ID;
    public short FilmID;
    public byte StoreID;
    public Date LastUpdate;

    public Inventory() {
    }

    public Inventory(int id, short filmId, byte storeId, Date lastUpdate) {
        this.ID = id;
        this.FilmID = filmId;
        this.StoreID = storeId;
        this.LastUpdate = lastUpdate;
    }
}
