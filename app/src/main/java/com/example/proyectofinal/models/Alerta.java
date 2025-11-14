package com.example.proyectofinal.models;

public class Alerta {
    private int idAlerta;
    private int idProducto;
    private String tipoAlerta; // "stock_bajo" o "caducidad"
    private String mensaje;
    private String fechaAlerta;

    public Alerta() {}

    public Alerta(int idAlerta, int idProducto, String tipoAlerta, String mensaje, String fechaAlerta) {
        this.idAlerta = idAlerta;
        this.idProducto = idProducto;
        this.tipoAlerta = tipoAlerta;
        this.mensaje = mensaje;
        this.fechaAlerta = fechaAlerta;
    }

    // Getters y Setters
    public int getIdAlerta() { return idAlerta; }
    public void setIdAlerta(int idAlerta) { this.idAlerta = idAlerta; }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getTipoAlerta() { return tipoAlerta; }
    public void setTipoAlerta(String tipoAlerta) { this.tipoAlerta = tipoAlerta; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public String getFechaAlerta() { return fechaAlerta; }
    public void setFechaAlerta(String fechaAlerta) { this.fechaAlerta = fechaAlerta; }
}
