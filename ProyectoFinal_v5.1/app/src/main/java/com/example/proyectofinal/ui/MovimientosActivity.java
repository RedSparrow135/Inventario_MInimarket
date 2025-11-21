package com.example.proyectofinal.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectofinal.R;
import com.example.proyectofinal.adapters.MovimientoAdapter;
import com.example.proyectofinal.database.MovimientoDAO;
import com.example.proyectofinal.models.Movimiento;

import java.util.ArrayList;

public class MovimientosActivity extends AppCompatActivity {

    RecyclerView rvMovimientos;
    MovimientoDAO movimientoDAO;
    Button btnRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movimientos);

        rvMovimientos = findViewById(R.id.rvMovimientos);
        rvMovimientos.setLayoutManager(new LinearLayoutManager(this));
        movimientoDAO = new MovimientoDAO(this);

        cargarMovimientos();

        findViewById(R.id.btnNuevoMovimiento).setOnClickListener(v ->
                startActivity(new Intent(this, RegistrarMovimientoActivity.class))
        );
        btnRegresar = findViewById(R.id.btnRegresar);
        btnRegresar.setOnClickListener(v -> finish());
    }

    private void cargarMovimientos() {
        ArrayList<Movimiento> lista = movimientoDAO.obtenerMovimientos();
        if (lista.isEmpty()) {
            Toast.makeText(this, "No hay movimientos registrados", Toast.LENGTH_SHORT).show();
        }
        MovimientoAdapter adapter = new MovimientoAdapter(lista, this);
        rvMovimientos.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarMovimientos();
    }
}
