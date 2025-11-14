package com.example.proyectofinal.ui.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.proyectofinal.R;
import com.example.proyectofinal.models.Usuario;
import com.example.proyectofinal.ui.LoginActivity;

public class PerfilFragment extends Fragment {

    private TextView tvNombre, tvUsuario, tvRol;
    private Button btnCerrarSesion;
    private Usuario usuarioActual;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_perfil, container, false);

        // === Referencias ===
        tvNombre = view.findViewById(R.id.tvNombre);
        tvUsuario = view.findViewById(R.id.tvUsuario);
        tvRol = view.findViewById(R.id.tvRol);
        btnCerrarSesion = view.findViewById(R.id.btnCerrarSesion);

        // === Cargar datos del usuario desde SharedPreferences o desde el Intent ===
        cargarDatosUsuario();

        // === Mostrar datos ===
        if (usuarioActual != null) {
            tvNombre.setText(usuarioActual.getNombre());
            tvUsuario.setText(usuarioActual.getUsuario());
            tvRol.setText(usuarioActual.getRol());
        }

        // === Cerrar sesión ===
        btnCerrarSesion.setOnClickListener(v -> {
            if (getActivity() != null) {
                SharedPreferences prefs = getActivity().getSharedPreferences("SesionUsuario", getActivity().MODE_PRIVATE);
                prefs.edit().clear().apply();

                Intent intent = new Intent(getActivity(), LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            }
        });

        return view;
    }

    private void cargarDatosUsuario() {
        if (getActivity() == null) return;

        SharedPreferences prefs = getActivity().getSharedPreferences("SesionUsuario", getActivity().MODE_PRIVATE);
        String nombre = prefs.getString("nombre", "Administrador");
        String usuario = prefs.getString("usuario", "admin");
        String rol = prefs.getString("rol", "admin");

        usuarioActual = new Usuario();
        usuarioActual.setNombre(nombre);
        usuarioActual.setUsuario(usuario);
        usuarioActual.setRol(rol);
    }
}
