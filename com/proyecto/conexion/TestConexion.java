package com.proyecto.conexion;

import java.sql.Connection;

public class TestConexion {
    public static void main(String[] args) {
        Connection conn = ConexionBD.getConnection();
        if (conn != null) {
            System.out.println("conexion exitosa.");
        } else {
            System.out.println("No se pudo conectar a la BD.");
        }
    }
}

