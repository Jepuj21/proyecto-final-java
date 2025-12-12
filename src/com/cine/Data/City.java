package com.cine.Data;

import java.sql.Date;

public class City extends Entity {
    public short ID;
    public String Name;
    public short CountryID;
    public String CountryName;
    public Date LastUpdate;

    public City() {
        this.ID = 0;
        this.Name = "";
        this.CountryID = 0;
        this.CountryName = "";
    }

    public City(short id, String name, short countryId, String countryName, Date lastUpdate) {
        this.ID = id;
        this.Name = name;
        this.CountryID = countryId;
        this.CountryName = countryName;
        this.LastUpdate = lastUpdate;
    }
}

