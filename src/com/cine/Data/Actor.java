package com.cine.Data;

import java.sql.Date;

public class Actor extends Entity {
    public short ID;
    public String FirstName;
    public String LastName;
    public Date LastUpdate;

    public Actor() {
    }

    public Actor(short id, String firstName, String lastName, Date lastUpdate) {
        this.ID = id;
        this.FirstName = firstName;
        this.LastName = lastName;
        this.LastUpdate = lastUpdate;
    }
}

