package com.example.proyectofinal.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.proyectofinal.models.Producto;

import java.util.ArrayList;

public class ProductoDAO {
    private final DatabaseHelper dbHelper;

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
        values.put("id_categoria", producto.getIdCategoria()); // ✅ relación

        long id = db.insert("productos", null, values);
        db.close();
        return id;
    }

    // === OBTENER TODOS LOS PRODUCTOS CON CATEGORÍA ===
    public ArrayList<Producto> obtenerProductos() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        ArrayList<Producto> lista = new ArrayList<>();

        // ✅ JOIN con categorías para mostrar nombre
        String query = "SELECT p.*, c.nombre AS categoria_nombre " +
                "FROM productos p " +
                "LEFT JOIN categorias c ON p.id_categoria = c.id_categoria";

        Cursor cursor = db.rawQuery(query, null);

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
                p.setIdCategoria(cursor.getInt(cursor.getColumnIndexOrThrow("id_categoria")));
                p.setCategoria(cursor.getString(cursor.getColumnIndexOrThrow("categoria_nombre"))); // ✅ Usa el método correcto

                lista.add(p);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }

    // === OBTENER PRODUCTOS POR CATEGORÍA ===
    public ArrayList<Producto> obtenerProductosPorCategoria(int idCategoria) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        ArrayList<Producto> lista = new ArrayList<>();

        String query = "SELECT p.*, c.nombre AS categoria_nombre " +
                "FROM productos p " +
                "LEFT JOIN categorias c ON p.id_categoria = c.id_categoria " +
                "WHERE p.id_categoria = ?";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(idCategoria)});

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
                p.setIdCategoria(cursor.getInt(cursor.getColumnIndexOrThrow("id_categoria")));
                // En el archivo: ProductoDAO.java

                // ... código ...

                // Alrededor de la línea 100
                // Antes (con error):
                // p.setCategoriaNombre(cursor.getString(cursor.getColumnIndexOrThrow("categoria_nombre")));

                // Después (corregido):
                p.setCategoria(cursor.getString(cursor.getColumnIndexOrThrow("categoria_nombre"))); // ✅ Usa el método correcto y estandarizado

                lista.add(p);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }

    // === ACTUALIZAR PRODUCTO ===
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
        values.put("id_categoria", producto.getIdCategoria());

        int result = db.update("productos", values, "id_producto=?",
                new String[]{String.valueOf(producto.getIdProducto())});

        db.close();
        return result;
    }

    // === ELIMINAR PRODUCTO ===
    public int eliminarProducto(int idProducto) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete("productos", "id_producto=?",
                new String[]{String.valueOf(idProducto)});
        db.close();
        return result;
    }
}
