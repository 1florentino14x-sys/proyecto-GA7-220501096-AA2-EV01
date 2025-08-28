package com.proyecto;

import com.proyecto.dao.RegistroClienteDAO;
import com.proyecto.modelo.RegistroCliente;
import java.util.List;

public class PRUEBA {
    public static void main(String[] args) {
        RegistroClienteDAO dao = new RegistroClienteDAO();

        // CREATE
        RegistroCliente nuevo = new RegistroCliente("10005000", "Ana López", "Valle", "Calle 123", "3001234567", "ana@correo.com");
        dao.insertar(nuevo);

        // READ
        System.out.println("\n Lista de clientes:");
        List<RegistroCliente> clientes = dao.listar();
        clientes.forEach(System.out::println);

        // UPDATE
        if (!clientes.isEmpty()) {
            RegistroCliente c = clientes.get(0);
            c.setNameCliente(c.getNameCliente() + " (Editado)");
            c.setTelCliente("3019998888");
            dao.actualizar(c);
        }

        // DELETE
        dao.eliminar("10005000");

        // Mostrar lista final
        System.out.println("\n Lista final de clientes:");
        dao.listar().forEach(System.out::println);
    }
}
