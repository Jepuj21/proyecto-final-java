package com.cine.Model;

import com.cine.Data.Coutry;
import com.cine.Data.Entity;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;

public class CoutryModel extends EntityModel implements iORMObject {
    private ArrayList<Coutry> AllData;

    public CoutryModel( ){
        super ("country", "country_id","country","","country","last_update");
    }

    @Override
    public void Mapping(ResultSet rSet) {
        short id;
        String name;
        Date dt;
        AllData = null;
        AllData = new ArrayList<Coutry>();
        try {
            while (rSet.next()){
                id = rSet.getShort("country_id");
                name = rSet.getString("country");
                dt = rSet.getDate("last_update");
                Coutry objCoutry = new Coutry(id, name, dt);
                AllData.add(objCoutry);
            }
            rSet.close();
        }catch (SQLException e) {
        super.ActionMessage = e.getMessage();
        }
    }

    @Override
    public ArrayList<? extends Entity> Get(){
        Mapping(super.Find());
        return AllData;
    }

    @Override
    public ArrayList<Coutry> Get(Object id){
        Mapping(super.Find(id));
        return AllData;
    }

    @Override
    public ArrayList<Coutry> Get(String Search){
        Mapping(super.Find(Search));
        return AllData;
    }
}
