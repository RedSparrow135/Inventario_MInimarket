package com.example.proyectofinal.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.content.ContentValues;

import com.example.proyectofinal.models.Lote;

import java.util.ArrayList;

public class LoteDAO {

    private DatabaseHelper dbHelper;

    public LoteDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Obtener lotes por producto
    public ArrayList<Lote> obtenerLotesPorProducto(int idProducto) {
        ArrayList<Lote> lista = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT * FROM lotes WHERE id_producto = ? ORDER BY numero_lote ASC",
                new String[]{ String.valueOf(idProducto) }
        );

        while (c.moveToNext()) {
            Lote l = new Lote();
            l.setIdLote(c.getInt(c.getColumnIndex("id_lote")));
            l.setNombre(c.getString(c.getColumnIndex("nombre")));
            l.setDescripcion(c.getString(c.getColumnIndex("descripcion")));
            l.setCodigoBarras(c.getString(c.getColumnIndex("codigo_barras")));
            l.setIdProducto(c.getInt(c.getColumnIndex("id_producto")));
            l.setNumeroLote(c.getInt(c.getColumnIndex("numero_lote")));
            l.setPrecioCompra(c.getDouble(c.getColumnIndex("precio_compra")));
            l.setPrecioVenta(c.getDouble(c.getColumnIndex("precio_venta")));
            l.setStockActual(c.getInt(c.getColumnIndex("stock_actual")));
            l.setStockMinimo(c.getInt(c.getColumnIndex("stock_minimo")));
            l.setFechaCaducidad(c.getString(c.getColumnIndex("fecha_caducidad")));
            l.setImagenUrl(c.getString(c.getColumnIndex("imagen_url")));
            lista.add(l);
        }

        c.close();
        db.close();
        return lista;
    }

    // Obtener siguiente número de lote
    public int obtenerSiguienteNumero(int idProducto) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT MAX(numero_lote) FROM lotes WHERE id_producto = ?",
                new String[]{String.valueOf(idProducto)}
        );

        int numero = 1;
        if (c.moveToFirst()) {
            numero = c.getInt(0) + 1;
        }

        c.close();
        db.close();
        return numero;
    }

    // Insertar lote
    public long insertarLote(Lote lote) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("nombre", lote.getNombre());
        values.put("descripcion", lote.getDescripcion());
        values.put("codigo_barras", lote.getCodigoBarras());
        values.put("id_producto", lote.getIdProducto());
        values.put("numero_lote", lote.getNumeroLote());
        values.put("precio_compra", lote.getPrecioCompra());
        values.put("precio_venta", lote.getPrecioVenta());
        values.put("stock_actual", lote.getStockActual());
        values.put("stock_minimo", lote.getStockMinimo());
        values.put("fecha_caducidad", lote.getFechaCaducidad());
        values.put("imagen_url", lote.getImagenUrl());

        long id = db.insert("lotes", null, values);
        db.close();
        return id;
    }

    // En LoteDAO.java
    public int actualizarLote(Lote lote) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", lote.getNombre());
        values.put("descripcion", lote.getDescripcion());
        values.put("codigo_barras", lote.getCodigoBarras());
        values.put("precio_compra", lote.getPrecioCompra());
        values.put("precio_venta", lote.getPrecioVenta());
        values.put("stock_actual", lote.getStockActual());
        values.put("stock_minimo", lote.getStockMinimo());
        values.put("fecha_caducidad", lote.getFechaCaducidad());

        int rows = db.update("lotes", values, "id_lote = ?", new String[]{ String.valueOf(lote.getIdLote()) });

        db.close();
        return rows;
    }

    // Obtener stock total de todos los lotes de un producto
    public int obtenerStockTotalPorProducto(int idProducto) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT SUM(stock_actual) FROM lotes WHERE id_producto = ?",
                new String[]{ String.valueOf(idProducto) }
        );

        int total = 0;
        if (c.moveToFirst()) {
            total = c.getInt(0);
        }

        c.close();
        db.close();
        return total;
    }

    public ArrayList<String> obtenerIdsLotesParaMovimiento() {
        ArrayList<String> lista = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT id_lote, id_producto, numero_lote, nombre FROM lotes ORDER BY id_producto, numero_lote ASC",
                null
        );

        while (c.moveToNext()) {
            int idLote = c.getInt(0);
            int idProducto = c.getInt(1);
            int numeroLote = c.getInt(2);
            String nombre = c.getString(3);

            lista.add(idLote + " - " + nombre + " (prod:" + idProducto + ", lote:" + numeroLote + ")");
        }

        c.close();
        db.close();
        return lista;
    }

}
