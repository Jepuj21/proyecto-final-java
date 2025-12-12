package com.cine.Model;

import com.cine.Data.Rental;
import java.sql.ResultSet;
import java.util.ArrayList;

// Modelo ORM para gestionar alquileres
public class RentalModel extends EntityModel {

    public RentalModel() {
        super("rental", "rental_id", "rental_date", "rental_date");
    }

    // Obtiene todos los alquileres
    public ArrayList<Rental> getAll() {
        return mapResultSet(findAll());
    }

    // Busca alquiler por ID
    public ArrayList<Rental> getById(int id) {
        return mapResultSet(findById(id));
    }

    // Busca alquileres por fecha
    public ArrayList<Rental> getByDate(String date) {
        return mapResultSet(findByText(date));
    }

    // Mapea ResultSet a lista de alquileres
    private ArrayList<Rental> mapResultSet(ResultSet rs) {
        ArrayList<Rental> list = new ArrayList<>();
        try {
            if (rs == null) return list;
            while (rs.next()) {
                Rental rental = new Rental(
                    rs.getInt("rental_id"),
                    rs.getDate("rental_date"),
                    rs.getInt("inventory_id"),
                    rs.getInt("customer_id"),
                    rs.getDate("return_date"),
                    rs.getInt("staff_id"),
                    rs.getDate("last_update")
                );
                list.add(rental);
            }
            rs.close();
        } catch (Exception e) {
            message = e.getMessage();
        }
        return list;
    }
}
