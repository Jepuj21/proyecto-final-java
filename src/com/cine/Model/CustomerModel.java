package com.cine.Model;

import com.cine.Data.Customer;
import java.sql.ResultSet;
import java.util.ArrayList;

// Modelo ORM para gestionar clientes
public class CustomerModel extends EntityModel {

    public CustomerModel() {
        super("customer", "customer_id", "CONCAT(last_name, first_name)", "last_name, first_name");
    }

    // Obtiene todos los clientes
    public ArrayList<Customer> getAll() {
        return mapResultSet(findAll());
    }

    // Busca cliente por ID
    public ArrayList<Customer> getById(int id) {
        return mapResultSet(findById(id));
    }

    // Busca clientes por nombre
    public ArrayList<Customer> getByName(String name) {
        return mapResultSet(findByText(name));
    }

    // Mapea ResultSet a lista de clientes
    private ArrayList<Customer> mapResultSet(ResultSet rs) {
        ArrayList<Customer> list = new ArrayList<>();
        try {
            if (rs == null) return list;
            while (rs.next()) {
                Customer customer = new Customer(
                    rs.getInt("customer_id"),
                    rs.getInt("store_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getShort("address_id"),
                    rs.getBoolean("active"),
                    rs.getDate("create_date"),
                    rs.getDate("last_update")
                );
                list.add(customer);
            }
            rs.close();
        } catch (Exception e) {
            message = e.getMessage();
        }
        return list;
    }
}
