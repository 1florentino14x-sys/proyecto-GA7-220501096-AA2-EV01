package com.proyecto.dao;

import com.proyecto.modelo.RegistroEmpleado;
import com.proyecto.util.Conexion;
import java.sql.*;
import java.util.*;

public class RegistroEmpleadoDAO {
    public void insertar(RegistroEmpleado empleado) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "INSERT INTO RegistroEmpleado(IdEmpleado, NameEmpleado, ContratoEmpleado, CargoEmpleado, SectorEmpleado, TelEmpleado, CorreoEmpleado) VALUES(?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, empleado.getId_empleado());
        ps.setString(2, empleado.getName_empleado());
        ps.setString(3, empleado.getContrato_empleado());
        ps.setString(4, empleado.getCargo_empleado());
        ps.setString(5, empleado.getSector_empleado());
        ps.setString(6, empleado.getTel_empleado());
        ps.setString(7, empleado.getCorreo_empleado());
        ps.executeUpdate();
        conn.close();
    }

    public List<RegistroEmpleado> listar() throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "SELECT * FROM RegistroEmpleado";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        List<RegistroEmpleado> lista = new ArrayList<>();
        while (rs.next()) {
            RegistroEmpleado e = new RegistroEmpleado(
                rs.getString("IdEmpleado"),
                rs.getString("NameEmpleado"),
                rs.getString("ContratoEmpleado"),
                rs.getString("CargoEmpleado"),
                rs.getString("SectorEmpleado"),
                rs.getString("TelEmpleado"),
                rs.getString("CorreoEmpleado")
            );
            lista.add(e);
        }
        conn.close();
        return lista;
    }

    public void actualizar(RegistroEmpleado empleado) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "UPDATE RegistroEmpleado SET NameEmpleado=?, ContratoEmpleado=?, CargoEmpleado=?, SectorEmpleado=?, TelEmpleado=?, CorreoEmpleado=? WHERE IdEmpleado=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, empleado.getName_empleado());
        ps.setString(2, empleado.getContrato_empleado());
        ps.setString(3, empleado.getCargo_empleado());
        ps.setString(4, empleado.getSector_empleado());
        ps.setString(5, empleado.getTel_empleado());
        ps.setString(6, empleado.getCorreo_empleado());
        ps.setString(7, empleado.getId_empleado());
        ps.executeUpdate();
        conn.close();
    }

    public void eliminar(String id) throws SQLException {
        Connection conn = Conexion.getConexion();
        String sql = "DELETE FROM RegistroEmpleado WHERE IdEmpleado=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, id);
        ps.executeUpdate();
        conn.close();
    }
}
