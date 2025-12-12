package com.cine.Data;

import java.sql.Date;

public class Language extends Entity {
    public byte ID;
    public String Name;
    public Date LastUpdate;

    public Language() {
    }

    public Language(byte id, String name, Date lastUpdate) {
        this.ID = id;
        this.Name = name;
        this.LastUpdate = lastUpdate;
    }
}
