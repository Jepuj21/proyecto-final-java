package com.cine.Data;

import java.sql.*;

public class City extends Entity{
    public short ID;
    public String Name;
    public short coutryID;
    public Date UpdateDate;

    public String CoutryName;

public City(){
    this.ID = 0;
    this.Name = "";
    this.coutryID = 0;
    this.CoutryName = "";
}
public City(short id, String sname, short ctryid, String ctryname, Date updt){
    this.ID = id;
    this.Name = sname;
    this.coutryID = ctryid;
    this.CoutryName = ctryname;
    this.UpdateDate = updt;
}

}
