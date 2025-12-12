package com.cine.Model;

import java.sql.*;
import java.util.ArrayList;
import com.cine.util.DatabaseConnection;

// Clase base ORM para gestionar entidades de base de datos
public abstract class EntityModel implements Cloneable {
    protected String table;
    protected String pkColumn;
    protected String searchColumn;
    protected String orderColumn;
    protected Connection conn;
    protected String message;

    public EntityModel(String table, String pkColumn, String searchColumn, String orderColumn) {
        this.table = table;
        this.pkColumn = pkColumn;
        this.searchColumn = searchColumn;
        this.orderColumn = orderColumn;
        this.conn = DatabaseConnection.getConnection();
        this.message = conn != null ? "Conectado" : "Error de conexión";
    }

    // Obtiene todos los registros
    protected ResultSet findAll() {
        try {
            if (conn == null) return null;
            String sql = "SELECT * FROM " + table + " ORDER BY " + orderColumn + " LIMIT 50";
            return conn.createStatement().executeQuery(sql);
        } catch (SQLException e) {
            message = e.getMessage();
            return null;
        }
    }

    // Busca por clave primaria
    protected ResultSet findById(Object id) {
        try {
            if (conn == null) return null;
            String sql = "SELECT * FROM " + table + " WHERE " + pkColumn + " = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setObject(1, id);
            return ps.executeQuery();
        } catch (SQLException e) {
            message = e.getMessage();
            return null;
        }
    }

    // Busca por texto
    protected ResultSet findByText(String search) {
        try {
            if (conn == null) return null;
            String sql = "SELECT * FROM " + table + " WHERE " + searchColumn + " LIKE ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + search + "%");
            return ps.executeQuery();
        } catch (SQLException e) {
            message = e.getMessage();
            return null;
        }
    }

    public String getMessage() {
        return message;
    }

    public void close() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            message = e.getMessage();
        }
    }
}
