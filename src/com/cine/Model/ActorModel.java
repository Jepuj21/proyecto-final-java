package com.cine.Model;

import com.cine.Data.Actor;
import com.cine.Data.Entity;
import java.sql.ResultSet;
import java.util.ArrayList;

// Modelo ORM para gestionar actores
public class ActorModel extends EntityModel {

    public ActorModel() {
        super("actor", "actor_id", "CONCAT(last_name, first_name)", "last_name, first_name");
    }

    // Obtiene todos los actores
    public ArrayList<Actor> getAll() {
        return mapResultSet(findAll());
    }

    // Busca actor por ID
    public ArrayList<Actor> getById(short id) {
        return mapResultSet(findById(id));
    }

    // Busca actores por nombre
    public ArrayList<Actor> getByName(String name) {
        return mapResultSet(findByText(name));
    }

    // Mapea ResultSet a lista de actores
    private ArrayList<Actor> mapResultSet(ResultSet rs) {
        ArrayList<Actor> list = new ArrayList<>();
        try {
            if (rs == null) return list;
            while (rs.next()) {
                Actor actor = new Actor(
                    rs.getShort("actor_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getDate("last_update")
                );
                list.add(actor);
            }
            rs.close();
        } catch (Exception e) {
            message = e.getMessage();
        }
        return list;
    }
}

