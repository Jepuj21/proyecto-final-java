package com.cine.Model;

import com.cine.Data.Store;
import java.sql.ResultSet;
import java.util.ArrayList;

// Modelo ORM para gestionar tiendas
public class StoreModel extends EntityModel {

    public StoreModel() {
        super("store", "store_id", "store_id", "store_id");
    }

    // Obtiene todas las tiendas
    public ArrayList<Store> getAll() {
        return mapResultSet(findAll());
    }

    // Busca tienda por ID
    public ArrayList<Store> getById(byte id) {
        return mapResultSet(findById(id));
    }

    // Mapea ResultSet a lista de tiendas
    private ArrayList<Store> mapResultSet(ResultSet rs) {
        ArrayList<Store> list = new ArrayList<>();
        try {
            if (rs == null) return list;
            while (rs.next()) {
                Store store = new Store(
                    rs.getByte("store_id"),
                    rs.getShort("manager_staff_id"),
                    rs.getShort("address_id"),
                    rs.getDate("last_update")
                );
                list.add(store);
            }
            rs.close();
        } catch (Exception e) {
            message = e.getMessage();
        }
        return list;
    }
}
