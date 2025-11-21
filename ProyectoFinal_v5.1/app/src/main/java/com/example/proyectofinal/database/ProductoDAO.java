package com.example.proyectofinal.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.proyectofinal.models.Producto;

import java.util.ArrayList;

public class ProductoDAO {

    private DatabaseHelper dbHelper;

    public ProductoDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // === INSERTAR PRODUCTO ===
    public long insertarProducto(Producto producto) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", producto.getNombre());
        values.put("descripcion", producto.getDescripcion());
        values.put("codigo_barras", producto.getCodigoBarras());
        values.put("precio_compra", producto.getPrecioCompra());
        values.put("precio_venta", producto.getPrecioVenta());
        values.put("stock_actual", producto.getStockActual());
        values.put("stock_minimo", producto.getStockMinimo());
        values.put("fecha_caducidad", producto.getFechaCaducidad());
        // 👇 si no viene seteado, lo dejamos en 1 (activo)
        values.put("estado", producto.getEstado() == 0 ? 1 : producto.getEstado());
        long id = db.insert("productos", null, values);
        db.close();
        return id;
    }

    // === ACTUALIZAR PRODUCTO COMPLETO ===
    public int actualizarProducto(Producto producto) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", producto.getNombre());
        values.put("descripcion", producto.getDescripcion());
        values.put("codigo_barras", producto.getCodigoBarras());
        values.put("precio_compra", producto.getPrecioCompra());
        values.put("precio_venta", producto.getPrecioVenta());
        values.put("stock_actual", producto.getStockActual());
        values.put("stock_minimo", producto.getStockMinimo());
        values.put("fecha_caducidad", producto.getFechaCaducidad());
        int filas = db.update("productos", values, "id_producto=?",
                new String[]{String.valueOf(producto.getIdProducto())});
        db.close();
        return filas;
    }

    // === ACTUALIZAR SOLO ESTADO (toggle) ===
    public int actualizarEstadoProducto(int idProducto, int nuevoEstado) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("estado", nuevoEstado);
        int filas = db.update("productos", values, "id_producto=?",
                new String[]{String.valueOf(idProducto)});
        db.close();
        return filas;
    }

    public Producto obtenerProductoPorId(int idProducto) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Producto p = null;

        Cursor cursor = db.rawQuery(
                "SELECT * FROM productos WHERE id_producto=?",
                new String[]{String.valueOf(idProducto)}
        );

        if (cursor != null && cursor.moveToFirst()) {
            p = new Producto();
            p.setIdProducto(cursor.getInt(cursor.getColumnIndexOrThrow("id_producto")));
            p.setNombre(cursor.getString(cursor.getColumnIndexOrThrow("nombre")));
            p.setDescripcion(cursor.getString(cursor.getColumnIndexOrThrow("descripcion")));
            p.setCodigoBarras(cursor.getString(cursor.getColumnIndexOrThrow("codigo_barras")));
            p.setPrecioCompra(cursor.getDouble(cursor.getColumnIndexOrThrow("precio_compra")));
            p.setPrecioVenta(cursor.getDouble(cursor.getColumnIndexOrThrow("precio_venta")));
            p.setStockActual(cursor.getInt(cursor.getColumnIndexOrThrow("stock_actual")));
            p.setStockMinimo(cursor.getInt(cursor.getColumnIndexOrThrow("stock_minimo")));
            p.setFechaCaducidad(cursor.getString(cursor.getColumnIndexOrThrow("fecha_caducidad")));
            p.setEstado(cursor.getInt(cursor.getColumnIndexOrThrow("estado"))); // 👈
        }

        if (cursor != null) cursor.close();
        db.close();
        return p;
    }

    // === ELIMINAR PRODUCTO ===
    public int eliminarProducto(int idProducto) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int filas = db.delete("productos", "id_producto=?",
                new String[]{String.valueOf(idProducto)});
        db.close();
        return filas;
    }

    // === OBTENER TODOS LOS PRODUCTOS ===
    public ArrayList<Producto> obtenerProductos() {
        ArrayList<Producto> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM productos", null);

        if (cursor.moveToFirst()) {
            do {
                Producto p = new Producto();
                p.setIdProducto(cursor.getInt(cursor.getColumnIndexOrThrow("id_producto")));
                p.setNombre(cursor.getString(cursor.getColumnIndexOrThrow("nombre")));
                p.setDescripcion(cursor.getString(cursor.getColumnIndexOrThrow("descripcion")));
                p.setCodigoBarras(cursor.getString(cursor.getColumnIndexOrThrow("codigo_barras")));
                p.setPrecioCompra(cursor.getDouble(cursor.getColumnIndexOrThrow("precio_compra")));
                p.setPrecioVenta(cursor.getDouble(cursor.getColumnIndexOrThrow("precio_venta")));
                p.setStockActual(cursor.getInt(cursor.getColumnIndexOrThrow("stock_actual")));
                p.setStockMinimo(cursor.getInt(cursor.getColumnIndexOrThrow("stock_minimo")));
                p.setFechaCaducidad(cursor.getString(cursor.getColumnIndexOrThrow("fecha_caducidad")));
                p.setEstado(cursor.getInt(cursor.getColumnIndexOrThrow("estado"))); // 👈
                lista.add(p);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }
}
