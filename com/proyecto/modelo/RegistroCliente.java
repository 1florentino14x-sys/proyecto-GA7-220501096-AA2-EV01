package com.proyecto.modelo;

public class RegistroCliente {
    private String idCliente;
    private String nameCliente;
    private String departamentoCliente;
    private String directionCliente;
    private String telCliente;
    private String correoCliente;

    public RegistroCliente() {}

    public RegistroCliente(String idCliente, String nameCliente, String departamentoCliente,
                           String directionCliente, String telCliente, String correoCliente) {
        this.idCliente = idCliente;
        this.nameCliente = nameCliente;
        this.departamentoCliente = departamentoCliente;
        this.directionCliente = directionCliente;
        this.telCliente = telCliente;
        this.correoCliente = correoCliente;
    }

    // Getters & Setters
    public String getIdCliente() { return idCliente; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }

    public String getNameCliente() { return nameCliente; }
    public void setNameCliente(String nameCliente) { this.nameCliente = nameCliente; }

    public String getDepartamentoCliente() { return departamentoCliente; }
    public void setDepartamentoCliente(String departamentoCliente) { this.departamentoCliente = departamentoCliente; }

    public String getDirectionCliente() { return directionCliente; }
    public void setDirectionCliente(String directionCliente) { this.directionCliente = directionCliente; }

    public String getTelCliente() { return telCliente; }
    public void setTelCliente(String telCliente) { this.telCliente = telCliente; }

    public String getCorreoCliente() { return correoCliente; }
    public void setCorreoCliente(String correoCliente) { this.correoCliente = correoCliente; }

    @Override
    public String toString() {
        return "Cliente {" +
                "ID='" + idCliente + '\'' +
                ", Nombre='" + nameCliente + '\'' +
                ", Departamento='" + departamentoCliente + '\'' +
                ", Dirección='" + directionCliente + '\'' +
                ", Teléfono='" + telCliente + '\'' +
                ", Correo='" + correoCliente + '\'' +
                '}';
    }
}

