package com.cine.Data;

import java.sql.Date;

public class Film extends Entity {
    public short ID;
    public String Title;
    public String Description;
    public short ReleaseYear;
    public short LanguageID;
    public short RentalDuration;
    public double RentalRate;
    public short Length;
    public double ReplacementCost;
    public String Rating;
    public Date LastUpdate;

    public Film() {
    }

    public Film(short id, String title, String desc, short year, short langId, short rentalDur,
                double rentalRate, short length, double replCost, String rating, Date lastUpdate) {
        this.ID = id;
        this.Title = title;
        this.Description = desc;
        this.ReleaseYear = year;
        this.LanguageID = langId;
        this.RentalDuration = rentalDur;
        this.RentalRate = rentalRate;
        this.Length = length;
        this.ReplacementCost = replCost;
        this.Rating = rating;
        this.LastUpdate = lastUpdate;
    }
}
