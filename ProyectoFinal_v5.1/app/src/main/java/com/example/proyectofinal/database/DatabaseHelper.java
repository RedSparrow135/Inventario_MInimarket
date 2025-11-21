package com.example.proyectofinal.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "inventario.db";
    private static final int DATABASE_VERSION = 4;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // === TABLA USUARIOS ===
        db.execSQL("CREATE TABLE usuarios (" +
                "id_usuario INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "usuario TEXT NOT NULL UNIQUE," +
                "contrasena TEXT NOT NULL," +
                "rol TEXT CHECK(rol IN ('admin','empleado')) DEFAULT 'empleado'," +
                "estado INTEGER DEFAULT 1," +
                "creado_en DATETIME DEFAULT CURRENT_TIMESTAMP)");

        // === TABLA CATEGORIAS ===
        db.execSQL("CREATE TABLE categorias (" +
                "id_categoria INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL)");

        // === TABLA PRODUCTOS ===
        db.execSQL("CREATE TABLE productos (" +
                "id_producto INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "descripcion TEXT," +
                "codigo_barras TEXT UNIQUE," +
                "precio_compra REAL NOT NULL," +
                "precio_venta REAL NOT NULL," +
                "id_categoria INTEGER," +
                "stock_actual INTEGER DEFAULT 0 CHECK(stock_actual >= 0)," +
                "stock_minimo INTEGER DEFAULT 0 CHECK(stock_minimo >= 0)," +
                "fecha_caducidad DATE," +
                "imagen_url TEXT," +
                "estado INTEGER NOT NULL DEFAULT 1," +         // 👈 NUEVA COLUMNA
                "FOREIGN KEY (id_categoria) REFERENCES categorias(id_categoria))");

        // === TABLA Lotes ===
        db.execSQL("CREATE TABLE lotes (" +
                "id_lote INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_producto INTEGER NOT NULL," +
                "numero_lote INTEGER NOT NULL," +
                "nombre TEXT," +
                "descripcion TEXT," +
                "codigo_barras TEXT," +

                "precio_compra REAL NOT NULL," +
                "precio_venta REAL NOT NULL," +
                "stock_actual INTEGER DEFAULT 0 CHECK(stock_actual >= 0)," +
                "stock_minimo INTEGER DEFAULT 0 CHECK(stock_minimo >= 0)," +
                "fecha_caducidad DATE," +
                "imagen_url TEXT," +
                "FOREIGN KEY (id_producto) REFERENCES productos(id_producto))");

        // === TABLA INVENTARIO MOVIMIENTOS ===
        db.execSQL("CREATE TABLE inventario_movimientos (" +
                "id_movimiento INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_producto INTEGER NOT NULL," +
                "tipo_movimiento TEXT CHECK(tipo_movimiento IN ('entrada','salida')) NOT NULL," +
                "cantidad INTEGER CHECK(cantidad > 0)," +
                "fecha DATETIME DEFAULT CURRENT_TIMESTAMP," +
                "motivo TEXT," +
                "id_usuario INTEGER," +
                "id_referencia INTEGER," +
                "FOREIGN KEY (id_producto) REFERENCES productos(id_producto)," +
                "FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario))");

        // === TABLA ALERTAS ===
        db.execSQL("CREATE TABLE alertas_inventario (" +
                "id_alerta INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_producto INTEGER NOT NULL," +
                "fecha_alerta DATETIME DEFAULT CURRENT_TIMESTAMP," +
                "tipo_alerta TEXT CHECK(tipo_alerta IN ('stock_bajo','caducidad')) NOT NULL," +
                "mensaje TEXT," +
                "FOREIGN KEY (id_producto) REFERENCES productos(id_producto))");

        // === INSERTAR USUARIOS POR DEFECTO ===
        db.execSQL("INSERT INTO usuarios (nombre, usuario, contrasena, rol) VALUES " +
                "('Administrador', 'admin', '1234', 'admin'), " +
                "('Empleado', 'empleado', '1234', 'empleado')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS alertas_inventario");
        db.execSQL("DROP TABLE IF EXISTS inventario_movimientos");
        db.execSQL("DROP TABLE IF EXISTS lotes");             // ⭐ FALTABA ESTE
        db.execSQL("DROP TABLE IF EXISTS productos");
        db.execSQL("DROP TABLE IF EXISTS categorias");
        db.execSQL("DROP TABLE IF EXISTS usuarios");

        onCreate(db);
    }


    // === MÉTODOS PARA DASHBOARD (fragment_home) ===
    public int getTotalProductos() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM productos", null);
        int total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    public double getTotalValorInventario() {
        SQLiteDatabase db = this.getReadableDatabase();

        double total = 0.0;

        // === SUMA DE PRODUCTOS ===
        Cursor c1 = db.rawQuery(
                "SELECT SUM(precio_venta * stock_actual) FROM productos",
                null
        );

        if (c1.moveToFirst()) {
            total += c1.getDouble(0);
        }
        c1.close();

        // === SUMA DE LOTES ===
        Cursor c2 = db.rawQuery(
                "SELECT SUM(precio_venta * stock_actual) FROM lotes",
                null
        );

        if (c2.moveToFirst()) {
            total += c2.getDouble(0);
        }
        c2.close();

        db.close();
        return total;
    }




}