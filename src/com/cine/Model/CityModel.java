package com.cine.Model;

import com.cine.Data.City;
import com.cine.Data.Coutry;
import java.sql.ResultSet;
import java.util.ArrayList;

// Modelo ORM para gestionar ciudades
public class CityModel extends EntityModel {

    public CityModel() {
        super("city", "city_id", "city", "city, country_id");
    }

    // Obtiene todas las ciudades
    public ArrayList<City> getAll() {
        return mapResultSet(findAll());
    }

    // Busca ciudad por ID
    public ArrayList<City> getById(short id) {
        return mapResultSet(findById(id));
    }

    // Busca ciudades por nombre
    public ArrayList<City> getByName(String name) {
        return mapResultSet(findByText(name));
    }

    // Mapea ResultSet a lista de ciudades
    private ArrayList<City> mapResultSet(ResultSet rs) {
        ArrayList<City> list = new ArrayList<>();
        try {
            if (rs == null) return list;
            
            // Obtiene países para relacionar
            CoutryModel countryModel = new CoutryModel();
            ArrayList<Coutry> countries = countryModel.getAll();
            countryModel.close();
            
            while (rs.next()) {
                short countryId = rs.getShort("country_id");
                String countryName = "";
                
                // Busca el nombre del país
                for (Coutry c : countries) {
                    if (c.ID == countryId) {
                        countryName = c.Name;
                        break;
                    }
                }
                
                City city = new City(
                    rs.getShort("city_id"),
                    rs.getString("city"),
                    countryId,
                    countryName,
                    rs.getDate("last_update")
                );
                list.add(city);
            }
            rs.close();
        } catch (Exception e) {
            message = e.getMessage();
        }
        return list;
    }
}

