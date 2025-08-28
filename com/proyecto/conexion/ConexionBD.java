package com.proyecto.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConexionBD {
    
    private static final String URL =
        "jdbc:sqlserver://localhost:1433;databaseName=SanDiego;encrypt=false";

    private static final String USER = "MANUEL";          
    private static final String PASSWORD = "1234";

    public static Connection getConnection() {
        try {
            
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("se conecto a la base de datos");
            return conn;
        } catch (SQLException e) {
            System.out.println("error al conectarse a la base de datos" + e.getMessage());
            return null;
        }
    }
}
