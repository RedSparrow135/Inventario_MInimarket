package com.example.proyectofinal.ui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectofinal.R;
import com.example.proyectofinal.adapters.ProductoAdapter;
import com.example.proyectofinal.database.ProductoDAO;
import com.example.proyectofinal.models.Producto;
import com.example.proyectofinal.ui.RegistrarProductoActivity;

import java.util.ArrayList;

public class ProductosFragment extends Fragment {

    private RecyclerView recyclerProductos;
    private ProductoDAO productoDAO;
    private ArrayList<Producto> listaProductos;
    private ProductoAdapter adapter;
    private EditText etBuscar;
    private ImageView btnAgregarProducto;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_productos, container, false);

        // --- Referencias del layout ---
        recyclerProductos = view.findViewById(R.id.recyclerProductos);
        etBuscar = view.findViewById(R.id.etBuscar);
        btnAgregarProducto = view.findViewById(R.id.btnAgregarProducto);

        recyclerProductos.setLayoutManager(new LinearLayoutManager(requireContext()));

        productoDAO = new ProductoDAO(requireContext());
        cargarProductos();

        // --- Botón para agregar un nuevo producto ---
        btnAgregarProducto.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), RegistrarProductoActivity.class);
            startActivity(intent);
        });

        // --- Filtro de búsqueda dinámico ---
        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrarProductos(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        return view;
    }

    private void cargarProductos() {
        listaProductos = productoDAO.obtenerProductos();

        if (listaProductos == null || listaProductos.isEmpty()) {
            Toast.makeText(requireContext(), "No hay productos registrados", Toast.LENGTH_SHORT).show();
            listaProductos = new ArrayList<>();
        }

        adapter = new ProductoAdapter(requireContext(), listaProductos);
        recyclerProductos.setAdapter(adapter);
    }

    private void filtrarProductos(String texto) {
        if (listaProductos == null) return;

        ArrayList<Producto> filtrada = new ArrayList<>();
        for (Producto p : listaProductos) {
            String nombre = p.getNombre() != null ? p.getNombre() : "";
            String categoria = p.getCategoria() != null ? p.getCategoria() : "";

            if (nombre.toLowerCase().contains(texto.toLowerCase()) ||
                    categoria.toLowerCase().contains(texto.toLowerCase())) {
                filtrada.add(p);
            }
        }

        // ✅ Actualizamos la lista filtrada sin recrear el adapter
        adapter.actualizarLista(filtrada);
    }

    @Override
    public void onResume() {
        super.onResume();
        cargarProductos(); // refresca lista al volver del registro
    }
}
