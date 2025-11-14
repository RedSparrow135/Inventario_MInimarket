package com.example.proyectofinal.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.proyectofinal.R;
import com.example.proyectofinal.database.DatabaseHelper;

public class HomeFragment extends Fragment {

    private String rol;
    private int idUsuario;
    private TextView tvSaludo, tvTotalProductos, tvTotalValorInventario;
    private TextView tvStockCritico, tvMovimientosHoy;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        if (getActivity() != null && getActivity().getIntent() != null) {
            rol = getActivity().getIntent().getStringExtra("rol");
            idUsuario = getActivity().getIntent().getIntExtra("idUsuario", 0);
        }

        tvSaludo = view.findViewById(R.id.tvSaludo);
        tvTotalProductos = view.findViewById(R.id.txtTotalProductos);
        tvTotalValorInventario = view.findViewById(R.id.txtTotalValorInventario);
        tvStockCritico = view.findViewById(R.id.txtStockCritico);
        tvMovimientosHoy = view.findViewById(R.id.txtMovimientosHoy);

        if (rol != null && !rol.isEmpty()) {
            tvSaludo.setText("Hola, " + rol.substring(0, 1).toUpperCase() + rol.substring(1));
        } else {
            tvSaludo.setText("Hola, Administrador");
        }

        DatabaseHelper dbHelper = new DatabaseHelper(getContext());
        int totalProductos = dbHelper.getTotalProductos();
        double totalValor = dbHelper.getTotalValorInventario();

        tvTotalProductos.setText(String.valueOf(totalProductos));
        tvTotalValorInventario.setText(String.format("S/ %.2f", totalValor));

        mostrarStockCritico(dbHelper);
        mostrarMovimientosHoy(dbHelper);

        return view;
    }

    private void mostrarStockCritico(DatabaseHelper dbHelper) {
        int contadorStockBajo = 0;
        int contadorVencidos = 0;

        try (android.database.sqlite.SQLiteDatabase db = dbHelper.getReadableDatabase()) {

            // --- LEER TODOS LOS PRODUCTOS y evaluar en Java (más robusto) ---
            String q = "SELECT id_producto, nombre, stock_actual, stock_minimo, fecha_caducidad FROM productos";
            try (android.database.Cursor c = db.rawQuery(q, null)) {
                java.text.SimpleDateFormat formato = new java.text.SimpleDateFormat("dd/MM/yyyy");
                java.util.Date hoy = new java.util.Date();

                if (c.moveToFirst()) {
                    do {
                        int id = -1;
                        String nombre = "";
                        String stockActualStr = null;
                        String stockMinimoStr = null;
                        String fechaCad = null;

                        try { id = c.getInt(0); } catch (Exception ignored) {}
                        try { nombre = c.getString(1); } catch (Exception ignored) {}
                        try { stockActualStr = c.getString(2); } catch (Exception ignored) {}
                        try { stockMinimoStr = c.getString(3); } catch (Exception ignored) {}
                        try { fechaCad = c.getString(4); } catch (Exception ignored) {}

                        // --- Parseo seguro de enteros ---
                        Integer stockActual = null;
                        Integer stockMinimo = null;
                        try {
                            if (stockActualStr != null) stockActual = Integer.parseInt(stockActualStr.trim());
                        } catch (Exception e) {
                            // si no se puede parsear, intentar obtener como int directo
                            try { stockActual = c.getInt(2); } catch (Exception ignored) {}
                        }
                        try {
                            if (stockMinimoStr != null) stockMinimo = Integer.parseInt(stockMinimoStr.trim());
                        } catch (Exception e) {
                            try { stockMinimo = c.getInt(3); } catch (Exception ignored) {}
                        }

                        // --- Evaluar stock bajo ---
                        if (stockActual != null && stockMinimo != null) {
                            if (stockActual <= stockMinimo) {
                                contadorStockBajo++;
                            }
                        } else {
                            // registra en log si hay datos incompletos
                            android.util.Log.d("DEBUG_ALERT", "Producto id=" + id + " '" + nombre + "' tiene stockActual="
                                    + stockActualStr + " stockMinimo=" + stockMinimoStr);
                        }

                        // --- Evaluar caducidad (formato dd/MM/yyyy) ---
                        if (fechaCad != null && !fechaCad.trim().isEmpty()) {
                            try {
                                java.util.Date fechaCaducidad = formato.parse(fechaCad.trim());
                                if (fechaCaducidad != null && !fechaCaducidad.after(hoy)) {
                                    contadorVencidos++;
                                }
                            } catch (Exception e) {
                                // si el parse falla, lo registramos para depuración
                                android.util.Log.d("DEBUG_ALERT", "Fecha mal formateada para id=" + id + " -> '" + fechaCad + "'");
                            }
                        }

                    } while (c.moveToNext());
                }
            }

        } catch (Exception e) {
            tvStockCritico.setText("❌ Error: " + e.getMessage());
            return;
        }

        // --- Mostrar resultados (nombres cortos pedidos) ---
        StringBuilder resultado = new StringBuilder();
        resultado.append("📦 Stock bajo: ").append(contadorStockBajo).append("\n");
        resultado.append("⏰ Vencidos: ").append(contadorVencidos);

        if (contadorStockBajo == 0 && contadorVencidos == 0) {
            resultado.append("\n\n✅ Todo en orden. No hay alertas.");
        }

        tvStockCritico.setText(resultado.toString());
    }



    private void mostrarMovimientosHoy(DatabaseHelper dbHelper) {
        int entradas = 0, salidas = 0;

        String query = "SELECT tipo_movimiento, SUM(cantidad) FROM inventario_movimientos " +
                "WHERE DATE(fecha) = DATE('now') GROUP BY tipo_movimiento";

        try (android.database.sqlite.SQLiteDatabase db = dbHelper.getReadableDatabase();
             android.database.Cursor cursor = db.rawQuery(query, null)) {

            while (cursor.moveToNext()) {
                String tipo = cursor.getString(0);
                int cantidad = cursor.getInt(1);

                if ("entrada".equalsIgnoreCase(tipo)) {
                    entradas += cantidad;
                } else if ("salida".equalsIgnoreCase(tipo)) {
                    salidas += cantidad;
                }
            }
        }

        String texto = "Entradas: +" + entradas + "   |   Salidas: -" + salidas;
        tvMovimientosHoy.setText(texto);
    }



}
