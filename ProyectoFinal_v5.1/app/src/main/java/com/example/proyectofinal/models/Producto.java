package com.example.proyectofinal.models;

public class Producto {

    private int idProducto;
    private String nombre;
    private String descripcion;
    private String codigoBarras;
    private double precioCompra;
    private double precioVenta;
    private int stockActual;
    private int stockMinimo;
    private String fechaCaducidad;

    private int estado; // 1 = activo, 0 = inactivo

    public int getEstado() { return estado; }
    public void setEstado(int estado) { this.estado = estado; }


    // === Nuevos campos para UI moderna ===
    private String categoria;      // Ejemplo: "Electrónica", "Limpieza", etc.
    private int iconoResId;        // ID del recurso drawable (ic_laptop, ic_cleaning...)
    private String estadoStock;    // Texto: "En stock", "Stock crítico", etc.

    public Producto() {}

    public Producto(int idProducto, String nombre, String descripcion, String codigoBarras,
                    double precioCompra, double precioVenta, int stockActual,
                    int stockMinimo, String fechaCaducidad, String categoria,
                    int iconoResId, String estadoStock) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.codigoBarras = codigoBarras;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.fechaCaducidad = fechaCaducidad;
        this.categoria = categoria;
        this.iconoResId = iconoResId;
        this.estadoStock = estadoStock;
    }

    // === Getters y Setters ===
    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getCodigoBarras() { return codigoBarras; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }

    public double getPrecioCompra() { return precioCompra; }
    public void setPrecioCompra(double precioCompra) { this.precioCompra = precioCompra; }

    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }

    public int getStockActual() { return stockActual; }
    public void setStockActual(int stockActual) { this.stockActual = stockActual; }

    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }

    public String getFechaCaducidad() { return fechaCaducidad; }
    public void setFechaCaducidad(String fechaCaducidad) { this.fechaCaducidad = fechaCaducidad; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public int getIconoResId() { return iconoResId; }
    public void setIconoResId(int iconoResId) { this.iconoResId = iconoResId; }

    public String getEstadoStock() { return estadoStock; }
    public void setEstadoStock(String estadoStock) { this.estadoStock = estadoStock; }
}
