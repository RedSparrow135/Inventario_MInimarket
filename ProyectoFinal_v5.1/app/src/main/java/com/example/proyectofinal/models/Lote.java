package com.example.proyectofinal.models;

public class Lote {

    private int idLote;
    private int idProducto;
    private int numeroLote;

    // 🔹 Nuevos campos añadidos
    private String nombre;
    private String descripcion;
    private String codigoBarras;

    private double precioCompra;
    private double precioVenta;
    private int stockActual;
    private int stockMinimo;
    private String fechaCaducidad;
    private String imagenUrl;

    // Constructor vacío
    public Lote() {
    }

    // Constructor completo
    public Lote(int idLote, int idProducto, int numeroLote,
                String nombre, String descripcion, String codigoBarras,
                double precioCompra, double precioVenta,
                int stockActual, int stockMinimo,
                String fechaCaducidad, String imagenUrl) {

        this.idLote = idLote;
        this.idProducto = idProducto;
        this.numeroLote = numeroLote;

        this.nombre = nombre;
        this.descripcion = descripcion;
        this.codigoBarras = codigoBarras;

        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.fechaCaducidad = fechaCaducidad;
        this.imagenUrl = imagenUrl;
    }

    // ============= GETTERS & SETTERS =============

    public int getIdLote() {
        return idLote;
    }

    public void setIdLote(int idLote) {
        this.idLote = idLote;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(int numeroLote) {
        this.numeroLote = numeroLote;
    }

    // ======= NUEVOS CAMPOS =======

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    // ======= CAMPOS EXISTENTES =======

    public double getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(double precioCompra) {
        this.precioCompra = precioCompra;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public int getStockActual() {
        return stockActual;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }
}
