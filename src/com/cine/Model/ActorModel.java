package com.cine.Model;

import com.cine.Data.Actor;
import com.cine.Data.Entity;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;

public class ActorModel extends EntityModel implements iORMObject{
    private ArrayList<Actor> AllData;

    public ActorModel( ){
        super ("actor", "actor_id","concat(last_name,first_name)","","last_name,first_name","last_update");
    }
    @Override
    public void Mapping(ResultSet rSet) {
        short id;
        String firstName;
        String lastName;
        Date dt;
        AllData = null;
        AllData = new ArrayList<Actor>();
        try {
            while (rSet.next()){
                id = rSet.getShort("actor_id");
                firstName = rSet.getString("first_name");
                lastName = rSet.getString("last_name");
                dt = rSet.getDate("last_update");
                Actor objActor = new Actor(id, firstName, lastName, dt);
                AllData.add(objActor);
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
    public ArrayList<Actor> Get(Object id){
        Mapping(super.Find(id));
        return AllData;
    }

    @Override
    public ArrayList<Actor> Get(String Search){
        Mapping(super.Find(Search));
        return AllData;
    }
}
