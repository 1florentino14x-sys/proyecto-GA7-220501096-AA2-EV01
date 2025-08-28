package com.proyecto.dao;

import com.proyecto.modelo.RegistroProveedores;
import com.proyecto.util.Conexion;
import java.sql.*;
import java.util.*;

public class RegistroProveedoresDAO {
    public void insertar(RegistroProveedores proveedor) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "INSERT INTO RegistroProveedores(IdProveedor, NameProveedor, DirProveedor, TelProveedor, CorreoProveedor) VALUES(?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, proveedor.getId_proveedor());
        ps.setString(2, proveedor.getName_proveedor());
        ps.setString(3, proveedor.getDir_proveedor());
        ps.setString(4, proveedor.getTel_proveedor());
        ps.setString(5, proveedor.getCorreo_proveedor());
        ps.executeUpdate();
        conn.close();
    }

    public List<RegistroProveedores> listar() throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "SELECT * FROM RegistroProveedores";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        List<RegistroProveedores> lista = new ArrayList<>();
        while (rs.next()) {
            RegistroProveedores p = new RegistroProveedores(
                rs.getString("IdProveedor"),
                rs.getString("NameProveedor"),
                rs.getString("DirProveedor"),
                rs.getString("TelProveedor"),
                rs.getString("CorreoProveedor")
            );
            lista.add(p);
        }
        conn.close();
        return lista;
    }

    public void actualizar(RegistroProveedores proveedor) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "UPDATE RegistroProveedores SET NameProveedor=?, DirProveedor=?, TelProveedor=?, CorreoProveedor=? WHERE IdProveedor=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, proveedor.getName_proveedor());
        ps.setString(2, proveedor.getDir_proveedor());
        ps.setString(3, proveedor.getTel_proveedor());
        ps.setString(4, proveedor.getCorreo_proveedor());
        ps.setString(5, proveedor.getId_proveedor());
        ps.executeUpdate();
        conn.close();
    }

    public void eliminar(String id) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "DELETE FROM RegistroProveedores WHERE IdProveedor=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, id);
        ps.executeUpdate();
        conn.close();
    }
}
