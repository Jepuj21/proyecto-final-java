package com.cine.Model;

import com.cine.Data.City;
import com.cine.Data.Coutry;
import com.cine.Data.Entity;

import java.sql.ResultSet;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;

public class CityModel extends EntityModel implements iORMObject {
    private ArrayList<City> AllData;

    public CityModel( ){
        super ("city", "city_id","city","country_id","country_id,city","last_update");
    }


    @Override
    public void Mapping(ResultSet rSet) {
        short id;
        String sname;
        short ctryid;
        String cname;
        Date dt;
        AllData = null;
        AllData = new ArrayList<City>();
        CoutryModel objPaisModel = new CoutryModel();
        ArrayList<? extends Entity> paisListTemp = objPaisModel.Get();
        ArrayList<Coutry> paisList = new ArrayList<>();
        if (paisListTemp != null) {
            for (Entity e : paisListTemp) {
                paisList.add((Coutry) e);
            }
        }
        Coutry oPais = null;
        try {
            while (rSet.next()){
                id = rSet.getShort("city_id");
                sname = rSet.getString("city");
                ctryid = rSet.getShort("country_id");
                dt = rSet.getDate("last_update");
                oPais = null;
                for (Coutry p : paisList) {
                    if (p.ID == ctryid) {
                        oPais = p;
                        break;
                    }
                }
                cname = (oPais != null) ? oPais.Name : "";
                City objCity = new City(id, sname, ctryid, cname, dt);
                AllData.add(objCity);
            }
            rSet.close();
            objPaisModel.close();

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
    public ArrayList<City> Get(Object id){
        Mapping(super.Find(id));
        return AllData;
    }

    @Override
    public ArrayList<City> Get(String Search){
        Mapping(super.Find(Search));
        return AllData;
    }
}
