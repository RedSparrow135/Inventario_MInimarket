package com.example.proyectofinal.ui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectofinal.R;
import com.example.proyectofinal.adapters.MovimientoAdapter;
import com.example.proyectofinal.database.MovimientoDAO;
import com.example.proyectofinal.models.Movimiento;
import com.example.proyectofinal.ui.RegistrarMovimientoActivity;

import java.util.ArrayList;

public class MovimientosFragment extends Fragment {

    private RecyclerView rvMovimientos;
    private MovimientoDAO movimientoDAO;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_movimientos, container, false);

        rvMovimientos = view.findViewById(R.id.rvMovimientos);
        ImageButton btnAgregarMovimiento = view.findViewById(R.id.btnAgregarMovimiento);

        rvMovimientos.setLayoutManager(new LinearLayoutManager(getContext()));
        movimientoDAO = new MovimientoDAO(getContext());
        cargarMovimientos();

        btnAgregarMovimiento.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), RegistrarMovimientoActivity.class);
            startActivity(intent);
        });

        return view;
    }

    private void cargarMovimientos() {
        ArrayList<Movimiento> lista = movimientoDAO.obtenerMovimientos();
        if (lista == null || lista.isEmpty()) {
            Toast.makeText(getContext(), "No hay movimientos registrados", Toast.LENGTH_SHORT).show();
            lista = new ArrayList<>();
        }
        MovimientoAdapter adapter = new MovimientoAdapter(lista, getContext());
        rvMovimientos.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        cargarMovimientos(); // refresca lista al volver
    }
}
