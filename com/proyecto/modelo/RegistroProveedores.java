package com.proyecto.modelo;

public class RegistroProveedores {
    private String id_proveedor;
    private String name_proveedor;
    private String dir_proveedor;
    private String tel_proveedor;
    private String correo_proveedor;

    public RegistroProveedores() {}

    public RegistroProveedores(String id_proveedor, String name_proveedor, String dir_proveedor, String tel_proveedor, String correo_proveedor) {
        this.id_proveedor = id_proveedor;
        this.name_proveedor = name_proveedor;
        this.dir_proveedor = dir_proveedor;
        this.tel_proveedor = tel_proveedor;
        this.correo_proveedor = correo_proveedor;
    }

    public String getId_proveedor() { return id_proveedor; }
    public void setId_proveedor(String id_proveedor) { this.id_proveedor = id_proveedor; }

    public String getName_proveedor() { return name_proveedor; }
    public void setName_proveedor(String name_proveedor) { this.name_proveedor = name_proveedor; }

    public String getDir_proveedor() { return dir_proveedor; }
    public void setDir_proveedor(String dir_proveedor) { this.dir_proveedor = dir_proveedor; }

    public String getTel_proveedor() { return tel_proveedor; }
    public void setTel_proveedor(String tel_proveedor) { this.tel_proveedor = tel_proveedor; }

    public String getCorreo_proveedor() { return correo_proveedor; }
    public void setCorreo_proveedor(String correo_proveedor) { this.correo_proveedor = correo_proveedor; }
}
