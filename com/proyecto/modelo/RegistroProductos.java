package com.proyecto.modelo;

public class RegistroProductos {
    private String id_producto;
    private String name_producto;
    private String descripcion_producto;
    private double precio_producto;
    private int stock_producto;

    public RegistroProductos() {}

    public RegistroProductos(String id_producto, String name_producto, String descripcion_producto, double precio_producto, int stock_producto) {
        this.id_producto = id_producto;
        this.name_producto = name_producto;
        this.descripcion_producto = descripcion_producto;
        this.precio_producto = precio_producto;
        this.stock_producto = stock_producto;
    }

    public String getId_producto() { return id_producto; }
    public void setId_producto(String id_producto) { this.id_producto = id_producto; }

    public String getName_producto() { return name_producto; }
    public void setName_producto(String name_producto) { this.name_producto = name_producto; }

    public String getDescripcion_producto() { return descripcion_producto; }
    public void setDescripcion_producto(String descripcion_producto) { this.descripcion_producto = descripcion_producto; }

    public double getPrecio_producto() { return precio_producto; }
    public void setPrecio_producto(double precio_producto) { this.precio_producto = precio_producto; }

    public int getStock_producto() { return stock_producto; }
    public void setStock_producto(int stock_producto) { this.stock_producto = stock_producto; }
}
