package com.proyecto.modelo;

public class RegistroEmpleado {
    private String id_empleado;
    private String name_empleado;
    private String contrato_empleado;
    private String cargo_empleado;
    private String sector_empleado;
    private String tel_empleado;
    private String correo_empleado;

    public RegistroEmpleado() {}

    public RegistroEmpleado(String id_empleado, String name_empleado, String contrato_empleado,
                            String cargo_empleado, String sector_empleado, String tel_empleado, String correo_empleado) {
        this.id_empleado = id_empleado;
        this.name_empleado = name_empleado;
        this.contrato_empleado = contrato_empleado;
        this.cargo_empleado = cargo_empleado;
        this.sector_empleado = sector_empleado;
        this.tel_empleado = tel_empleado;
        this.correo_empleado = correo_empleado;
    }

    public String getId_empleado() { return id_empleado; }
    public void setId_empleado(String id_empleado) { this.id_empleado = id_empleado; }

    public String getName_empleado() { return name_empleado; }
    public void setName_empleado(String name_empleado) { this.name_empleado = name_empleado; }

    public String getContrato_empleado() { return contrato_empleado; }
    public void setContrato_empleado(String contrato_empleado) { this.contrato_empleado = contrato_empleado; }

    public String getCargo_empleado() { return cargo_empleado; }
    public void setCargo_empleado(String cargo_empleado) { this.cargo_empleado = cargo_empleado; }

    public String getSector_empleado() { return sector_empleado; }
    public void setSector_empleado(String sector_empleado) { this.sector_empleado = sector_empleado; }

    public String getTel_empleado() { return tel_empleado; }
    public void setTel_empleado(String tel_empleado) { this.tel_empleado = tel_empleado; }

    public String getCorreo_empleado() { return correo_empleado; }
    public void setCorreo_empleado(String correo_empleado) { this.correo_empleado = correo_empleado; }
}
