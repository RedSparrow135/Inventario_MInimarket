package com.example.proyectofinal.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectofinal.R;
import com.example.proyectofinal.adapters.AlertaAdapter;
import com.example.proyectofinal.database.AlertaDAO;
import com.example.proyectofinal.models.Alerta;

import java.util.ArrayList;

public class AlertasActivity extends AppCompatActivity {

    RecyclerView rvAlertas;
    AlertaDAO alertaDAO;
    Button btnRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alertas);

        rvAlertas = findViewById(R.id.rvAlertas);
        rvAlertas.setLayoutManager(new LinearLayoutManager(this));
        alertaDAO = new AlertaDAO(this);

        cargarAlertas();

        findViewById(R.id.btnActualizarAlertas).setOnClickListener(v -> {
            alertaDAO.generarAlertasAutomaticas();
            cargarAlertas();
            Toast.makeText(this, "Alertas actualizadas", Toast.LENGTH_SHORT).show();
        });
        btnRegresar = findViewById(R.id.btnRegresar);
        btnRegresar.setOnClickListener(v -> finish());
    }

    private void cargarAlertas() {
        ArrayList<Alerta> lista = alertaDAO.obtenerAlertas();
        rvAlertas.setAdapter(new AlertaAdapter(lista));

        if (lista.isEmpty()) {
            Toast.makeText(this, "No hay alertas actuales", Toast.LENGTH_SHORT).show();
        }
    }
}
