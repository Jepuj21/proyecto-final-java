package com.cine.Model;

import com.cine.Data.Coutry;
import java.sql.ResultSet;
import java.util.ArrayList;

// Modelo ORM para gestionar países
public class CoutryModel extends EntityModel {

    public CoutryModel() {
        super("country", "country_id", "country", "country");
    }

    // Obtiene todos los países
    public ArrayList<Coutry> getAll() {
        return mapResultSet(findAll());
    }

    // Busca país por ID
    public ArrayList<Coutry> getById(short id) {
        return mapResultSet(findById(id));
    }

    // Busca países por nombre
    public ArrayList<Coutry> getByName(String name) {
        return mapResultSet(findByText(name));
    }

    // Mapea ResultSet a lista de países
    private ArrayList<Coutry> mapResultSet(ResultSet rs) {
        ArrayList<Coutry> list = new ArrayList<>();
        try {
            if (rs == null) return list;
            while (rs.next()) {
                Coutry country = new Coutry(
                    rs.getShort("country_id"),
                    rs.getString("country"),
                    rs.getDate("last_update")
                );
                list.add(country);
            }
            rs.close();
        } catch (Exception e) {
            message = e.getMessage();
        }
        return list;
    }
}

