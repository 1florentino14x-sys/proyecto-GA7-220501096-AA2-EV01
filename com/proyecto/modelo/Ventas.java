package com.proyecto.modelo;

public class Ventas {
    private String id_venta;
    private String id_cliente;
    private String fecha_venta;
    private double total_venta;

    public Ventas() {}

    public Ventas(String id_venta, String id_cliente, String fecha_venta, double total_venta) {
        this.id_venta = id_venta;
        this.id_cliente = id_cliente;
        this.fecha_venta = fecha_venta;
        this.total_venta = total_venta;
    }

    public String getId_venta() { return id_venta; }
    public void setId_venta(String id_venta) { this.id_venta = id_venta; }

    public String getId_cliente() { return id_cliente; }
    public void setId_cliente(String id_cliente) { this.id_cliente = id_cliente; }

    public String getFecha_venta() { return fecha_venta; }
    public void setFecha_venta(String fecha_venta) { this.fecha_venta = fecha_venta; }

    public double getTotal_venta() { return total_venta; }
    public void setTotal_venta(double total_venta) { this.total_venta = total_venta; }
}
