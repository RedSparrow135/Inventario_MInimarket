package com.example.proyectofinal.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.proyectofinal.models.Movimiento;

import java.util.ArrayList;

public class MovimientoDAO {

    private DatabaseHelper dbHelper;

    public MovimientoDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // === Registrar movimiento y actualizar stock ===
    public long registrarMovimiento(Movimiento mov) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.beginTransaction();

        try {
            // Insertar en inventario_movimientos
            ContentValues values = new ContentValues();
            values.put("id_producto", mov.getIdProducto());
            values.put("tipo_movimiento", mov.getTipoMovimiento());
            values.put("cantidad", mov.getCantidad());
            values.put("motivo", mov.getMotivo());
            values.put("id_usuario", mov.getIdUsuario());
            long id = db.insert("inventario_movimientos", null, values);

            if (id > 0) {
                // Actualizar stock del producto
                String signo = mov.getTipoMovimiento().equals("entrada") ? "+" : "-";
                db.execSQL("UPDATE productos SET stock_actual = stock_actual " + signo + " ? WHERE id_producto = ?",
                        new Object[]{mov.getCantidad(), mov.getIdProducto()});
            }

            db.setTransactionSuccessful();
            return id;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    // === Listar movimientos ===
    public ArrayList<Movimiento> obtenerMovimientos() {
        ArrayList<Movimiento> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM inventario_movimientos ORDER BY fecha DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Movimiento m = new Movimiento();
                m.setIdMovimiento(cursor.getInt(cursor.getColumnIndexOrThrow("id_movimiento")));
                m.setIdProducto(cursor.getInt(cursor.getColumnIndexOrThrow("id_producto")));
                m.setTipoMovimiento(cursor.getString(cursor.getColumnIndexOrThrow("tipo_movimiento")));
                m.setCantidad(cursor.getInt(cursor.getColumnIndexOrThrow("cantidad")));
                m.setFecha(cursor.getString(cursor.getColumnIndexOrThrow("fecha")));
                m.setMotivo(cursor.getString(cursor.getColumnIndexOrThrow("motivo")));
                lista.add(m);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }
}
