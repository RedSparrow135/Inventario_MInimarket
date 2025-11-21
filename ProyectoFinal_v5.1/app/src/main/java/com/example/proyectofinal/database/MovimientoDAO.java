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

    // ================================================================
    //   ACTUALIZAR STOCK USANDO ID_LOTE
    // ================================================================
    public boolean actualizarStockDesdeMovimiento(int idLote, int cantidad, String tipo) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        int operacion = tipo.equals("entrada") ? cantidad : -cantidad;

        try {
            // Obtener numero_lote y id_producto REALES
            Cursor c = db.rawQuery(
                    "SELECT numero_lote, id_producto FROM lotes WHERE id_lote = ?",
                    new String[]{ String.valueOf(idLote) }
            );

            if (!c.moveToFirst()) {
                c.close();
                return false;
            }

            int numeroLote = c.getInt(0);
            int idProducto = c.getInt(1);
            c.close();

            // Actualizar lote
            db.execSQL("UPDATE lotes SET stock_actual = stock_actual + ? WHERE id_lote = ?",
                    new Object[]{operacion, idLote});

            // Si es lote 1 → actualizar producto también
            if (numeroLote == 1) {
                db.execSQL("UPDATE productos SET stock_actual = stock_actual + ? WHERE id_producto = ?",
                        new Object[]{ operacion, idProducto});
            }

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            db.close();
        }
    }

}
