package com.cine.Data;

import java.sql.Date;

public class Coutry extends Entity {
    public short ID;
    public String Name;
    public Date LastUpdate;

    public Coutry() {
        this.ID = 0;
        this.Name = "";
    }

    public Coutry(short id, String name, Date lastUpdate) {
        this.ID = id;
        this.Name = name;
        this.LastUpdate = lastUpdate;
    }
}

