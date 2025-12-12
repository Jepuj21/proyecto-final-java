package com.cine.Data;

import java.sql.Date;

public class Actor extends Entity{
    public short ID;
    public String FirsName;
    public String LastName;
    public Date UpdateDate;

    public Actor(){

    }

    public Actor(short id, String fName, String lName, Date updt) {
        this.ID = id;
        FirsName = fName;
        LastName = lName;
        UpdateDate = updt;
    }

}
