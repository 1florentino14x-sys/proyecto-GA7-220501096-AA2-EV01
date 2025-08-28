package com.proyecto.dao;

import com.proyecto.conexion.ConexionBD;
import com.proyecto.modelo.RegistroCliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroClienteDAO {

    // CREATE
    public void insertar(RegistroCliente c) {
        String sql = "INSERT INTO RegistroCliente (IdCliente, NameCliente, DepartamentoCliente, DirectionCliente, TelCliente, CorreoCliente) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getIdCliente());
            ps.setString(2, c.getNameCliente());
            ps.setString(3, c.getDepartamentoCliente());
            ps.setString(4, c.getDirectionCliente());
            ps.setString(5, c.getTelCliente());
            ps.setString(6, c.getCorreoCliente());
            ps.executeUpdate();
            System.out.println(" Cliente insertado: " + c);
        } catch (SQLException e) {
            System.out.println(" Error al insertar cliente: " + e.getMessage());
        }
    }

    // READ (todos)
    public List<RegistroCliente> listar() {
        List<RegistroCliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM RegistroCliente";
        try (Connection conn = ConexionBD.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                RegistroCliente c = new RegistroCliente(
                        rs.getString("IdCliente"),
                        rs.getString("NameCliente"),
                        rs.getString("DepartamentoCliente"),
                        rs.getString("DirectionCliente"),
                        rs.getString("TelCliente"),
                        rs.getString("CorreoCliente")
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println(" Error al listar clientes: " + e.getMessage());
        }
        return lista;
    }

    // UPDATE
    public void actualizar(RegistroCliente c) {
        String sql = "UPDATE RegistroCliente SET NameCliente=?, DepartamentoCliente=?, DirectionCliente=?, TelCliente=?, CorreoCliente=? WHERE IdCliente=?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNameCliente());
            ps.setString(2, c.getDepartamentoCliente());
            ps.setString(3, c.getDirectionCliente());
            ps.setString(4, c.getTelCliente());
            ps.setString(5, c.getCorreoCliente());
            ps.setString(6, c.getIdCliente());
            int rows = ps.executeUpdate();
          System.out.println(rows > 0 ? " Cliente actualizado: " + c : " Cliente no encontrado.");
        } catch (SQLException e) {
            System.out.println(" Error al actualizar cliente: " + e.getMessage());
        }
    }

    // DELETE
    public void eliminar(String idCliente) {
        String sql = "DELETE FROM RegistroCliente WHERE IdCliente=?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idCliente);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? " Cliente eliminado con ID: " + idCliente : " Cliente no encontrado.");
        } catch (SQLException e) {
            System.out.println(" Error al eliminar cliente: " + e.getMessage());
        }
    }
}
