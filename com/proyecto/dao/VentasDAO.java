package com.proyecto.dao;

import com.proyecto.modelo.Ventas;
import com.proyecto.util.Conexion;
import java.sql.*;
import java.util.*;

public class VentasDAO {
    public void insertar(Ventas venta) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "INSERT INTO Ventas(IdVenta, IdCliente, FechaVenta, TotalVenta) VALUES(?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, venta.getId_venta());
        ps.setString(2, venta.getId_cliente());
        ps.setString(3, venta.getFecha_venta());
        ps.setDouble(4, venta.getTotal_venta());
        ps.executeUpdate();
        conn.close();
    }

    public List<Ventas> listar() throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "SELECT * FROM Ventas";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        List<Ventas> lista = new ArrayList<>();
        while (rs.next()) {
            Ventas v = new Ventas(
                rs.getString("IdVenta"),
                rs.getString("IdCliente"),
                rs.getString("FechaVenta"),
                rs.getDouble("TotalVenta")
            );
            lista.add(v);
        }
        conn.close();
        return lista;
    }

    public void actualizar(Ventas venta) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "UPDATE Ventas SET IdCliente=?, FechaVenta=?, TotalVenta=? WHERE IdVenta=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, venta.getId_cliente());
        ps.setString(2, venta.getFecha_venta());
        ps.setDouble(3, venta.getTotal_venta());
        ps.setString(4, venta.getId_venta());
        ps.executeUpdate();
        conn.close();
    }

    public void eliminar(String id) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "DELETE FROM Ventas WHERE IdVenta=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, id);
        ps.executeUpdate();
        conn.close();
    }
}
