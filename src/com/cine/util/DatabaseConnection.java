package com.cine.util;

import java.sql.Connection;
import java.sql.DriverManager;

// Gestión de conexión a la BD MySQL
public class DatabaseConnection {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/sakila?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "JesusMPL2101";

    public static Connection getConnection() {
        try {
            // Intenta cargar el driver
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException e1) {
                // Fallback a driver antiguo si no está disponible
                try {
                    Class.forName("com.mysql.jdbc.Driver");
                } catch (ClassNotFoundException e2) {
                    System.out.println("Error: Instala mysql-connector-java");
                    return null;
                }
            }
            
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
            return conn;
        } catch (Exception e) {
            System.out.println("Error BD: " + e.getMessage());
            System.out.println("Asegurate que: MySQL este ejecutando, credenciales sean correctas");
            return null;
        }
    }
}

