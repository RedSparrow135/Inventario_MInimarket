package com.example.proyectofinal.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.proyectofinal.models.Usuario;

public class UsuarioDAO {

    private DatabaseHelper dbHelper;

    public UsuarioDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Validar credenciales de inicio de sesión
    public Usuario login(String usuario, String contrasena) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Usuario u = null;

        Cursor cursor = db.rawQuery("SELECT * FROM usuarios WHERE usuario=? AND contrasena=? AND estado=1",
                new String[]{usuario, contrasena});

        if (cursor.moveToFirst()) {
            u = new Usuario();
            u.setIdUsuario(cursor.getInt(cursor.getColumnIndexOrThrow("id_usuario")));
            u.setNombre(cursor.getString(cursor.getColumnIndexOrThrow("nombre")));
            u.setUsuario(cursor.getString(cursor.getColumnIndexOrThrow("usuario")));
            u.setRol(cursor.getString(cursor.getColumnIndexOrThrow("rol")));
            u.setEstado(cursor.getInt(cursor.getColumnIndexOrThrow("estado")));
        }

        cursor.close();
        db.close();
        return u;
    }
}
