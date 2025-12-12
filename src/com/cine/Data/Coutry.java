package com.cine.Data;

import java.sql.Date;

public class Coutry extends Entity{
    public short ID;
    public String Name;
    public Date UpdateDate;

    public Coutry(){
        this.ID = 0;
        this.Name = "";
    }
    public Coutry(short id, String cname, Date updt){
        this.ID = id;
        this.Name = cname;
        this.UpdateDate = updt;
    }

}
