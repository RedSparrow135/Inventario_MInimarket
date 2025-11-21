package com.example.proyectofinal.models;

public class Usuario {
    private int idUsuario;
    private String nombre;
    private String usuario;
    private String contrasena;
    private String rol;
    private int estado;

    public Usuario() {}

    public Usuario(int idUsuario, String nombre, String usuario, String contrasena, String rol, int estado) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.estado = estado;
    }

    // Getters y Setters
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public int getEstado() { return estado; }
    public void setEstado(int estado) { this.estado = estado; }
}
