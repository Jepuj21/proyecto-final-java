package com.cine.Model;

import com.cine.Data.Inventory;
import java.sql.ResultSet;
import java.util.ArrayList;

// Modelo ORM para gestionar inventario
public class InventoryModel extends EntityModel {

    public InventoryModel() {
        super("inventory", "inventory_id", "film_id", "film_id");
    }

    // Obtiene todo el inventario
    public ArrayList<Inventory> getAll() {
        return mapResultSet(findAll());
    }

    // Busca inventario por ID
    public ArrayList<Inventory> getById(int id) {
        return mapResultSet(findById(id));
    }

    // Busca inventario por película
    public ArrayList<Inventory> getByFilmId(short filmId) {
        return mapResultSet(findByText(String.valueOf(filmId)));
    }

    // Mapea ResultSet a lista de inventario
    private ArrayList<Inventory> mapResultSet(ResultSet rs) {
        ArrayList<Inventory> list = new ArrayList<>();
        try {
            if (rs == null) return list;
            while (rs.next()) {
                Inventory inventory = new Inventory(
                    rs.getInt("inventory_id"),
                    rs.getShort("film_id"),
                    rs.getByte("store_id"),
                    rs.getDate("last_update")
                );
                list.add(inventory);
            }
            rs.close();
        } catch (Exception e) {
            message = e.getMessage();
        }
        return list;
    }
}
