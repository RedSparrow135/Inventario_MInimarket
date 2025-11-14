package com.example.proyectofinal.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.proyectofinal.models.Categoria;

import java.util.ArrayList;

public class CategoriaDAO {
    private final DatabaseHelper dbHelper;

    public CategoriaDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public ArrayList<Categoria> obtenerCategorias() {
        ArrayList<Categoria> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM categorias", null);
        if (cursor.moveToFirst()) {
            do {
                Categoria c = new Categoria();
                c.setIdCategoria(cursor.getInt(cursor.getColumnIndexOrThrow("id_categoria")));
                c.setNombre(cursor.getString(cursor.getColumnIndexOrThrow("nombre")));
                lista.add(c);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }
}
