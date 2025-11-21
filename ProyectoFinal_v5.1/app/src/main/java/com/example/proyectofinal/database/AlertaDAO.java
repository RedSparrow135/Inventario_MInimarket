package com.example.proyectofinal.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.proyectofinal.models.Alerta;

import java.util.ArrayList;

public class AlertaDAO {

    private DatabaseHelper dbHelper;

    public AlertaDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // === Generar alertas automáticas ===
    public void generarAlertasAutomaticas() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Eliminar alertas anteriores para regenerarlas
        db.delete("alertas_inventario", null, null);

        // --- Alertas de stock bajo ---
        Cursor c1 = db.rawQuery(
                "SELECT id_producto, nombre, stock_actual, stock_minimo FROM productos WHERE stock_actual < stock_minimo",
                null);

        if (c1.moveToFirst()) {
            do {
                int idProducto = c1.getInt(0);
                String nombre = c1.getString(1);
                int actual = c1.getInt(2);
                int minimo = c1.getInt(3);

                String mensaje = "Stock bajo para " + nombre + ": " + actual + "/" + minimo;

                ContentValues v = new ContentValues();
                v.put("id_producto", idProducto);
                v.put("tipo_alerta", "stock_bajo");
                v.put("mensaje", mensaje);
                db.insert("alertas_inventario", null, v);
            } while (c1.moveToNext());
        }
        c1.close();

        // --- Alertas por caducidad próxima (15 días) ---
        Cursor c2 = db.rawQuery(
                "SELECT id_producto, nombre, fecha_caducidad FROM productos WHERE fecha_caducidad IS NOT NULL " +
                        "AND DATE(fecha_caducidad) <= DATE('now', '+15 days')", null);

        if (c2.moveToFirst()) {
            do {
                int idProducto = c2.getInt(0);
                String nombre = c2.getString(1);
                String fecha = c2.getString(2);

                String mensaje = "El producto " + nombre + " caduca el " + fecha;

                ContentValues v = new ContentValues();
                v.put("id_producto", idProducto);
                v.put("tipo_alerta", "caducidad");
                v.put("mensaje", mensaje);
                db.insert("alertas_inventario", null, v);
            } while (c2.moveToNext());
        }
        c2.close();

        db.close();
    }

    // === Listar alertas ===
    public ArrayList<Alerta> obtenerAlertas() {
        ArrayList<Alerta> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM alertas_inventario ORDER BY fecha_alerta DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Alerta a = new Alerta();
                a.setIdAlerta(cursor.getInt(cursor.getColumnIndexOrThrow("id_alerta")));
                a.setIdProducto(cursor.getInt(cursor.getColumnIndexOrThrow("id_producto")));
                a.setTipoAlerta(cursor.getString(cursor.getColumnIndexOrThrow("tipo_alerta")));
                a.setMensaje(cursor.getString(cursor.getColumnIndexOrThrow("mensaje")));
                a.setFechaAlerta(cursor.getString(cursor.getColumnIndexOrThrow("fecha_alerta")));
                lista.add(a);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }
}
