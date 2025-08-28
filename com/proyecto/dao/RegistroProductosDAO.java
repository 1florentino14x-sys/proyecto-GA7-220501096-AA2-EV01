package com.proyecto.dao;

import com.proyecto.modelo.RegistroProductos;
import com.proyecto.util.Conexion;
import java.sql.*;
import java.util.*;

public class RegistroProductosDAO {
    public void insertar(RegistroProductos producto) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "INSERT INTO RegistroProductos(IdProducto, NameProducto, DescripcionProducto, PrecioProducto, StockProducto) VALUES(?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, producto.getId_producto());
        ps.setString(2, producto.getName_producto());
        ps.setString(3, producto.getDescripcion_producto());
        ps.setDouble(4, producto.getPrecio_producto());
        ps.setInt(5, producto.getStock_producto());
        ps.executeUpdate();
        conn.close();
    }

    public List<RegistroProductos> listar() throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "SELECT * FROM RegistroProductos";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        List<RegistroProductos> lista = new ArrayList<>();
        while (rs.next()) {
            RegistroProductos p = new RegistroProductos(
                rs.getString("IdProducto"),
                rs.getString("NameProducto"),
                rs.getString("DescripcionProducto"),
                rs.getDouble("PrecioProducto"),
                rs.getInt("StockProducto")
            );
            lista.add(p);
        }
        conn.close();
        return lista;
    }

    public void actualizar(RegistroProductos producto) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "UPDATE RegistroProductos SET NameProducto=?, DescripcionProducto=?, PrecioProducto=?, StockProducto=? WHERE IdProducto=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, producto.getName_producto());
        ps.setString(2, producto.getDescripcion_producto());
        ps.setDouble(3, producto.getPrecio_producto());
        ps.setInt(4, producto.getStock_producto());
        ps.setString(5, producto.getId_producto());
        ps.executeUpdate();
        conn.close();
    }

    public void eliminar(String id) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "DELETE FROM RegistroProductos WHERE IdProducto=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, id);
        ps.executeUpdate();
        conn.close();
    }
}
