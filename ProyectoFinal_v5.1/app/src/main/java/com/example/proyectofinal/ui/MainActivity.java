package com.example.proyectofinal.ui;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.proyectofinal.R;
import com.example.proyectofinal.ui.fragments.HomeFragment;
import com.example.proyectofinal.ui.fragments.ProductosFragment;
import com.example.proyectofinal.ui.fragments.AlertasFragment;
import com.example.proyectofinal.ui.fragments.PerfilFragment;
import com.example.proyectofinal.ui.fragments.MovimientosFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Tu XML con FrameLayout + BottomNavigationView

        // Referencia al menú inferior
        bottomNavigationView = findViewById(R.id.bottomNavigationView);

        // Cargar el fragmento inicial (Home)
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HomeFragment())
                    .commit();
        }

        // Listener para cambiar de fragment según el ítem seleccionado
        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                selectedFragment = new HomeFragment();
            } else if (itemId == R.id.nav_productos) {
                selectedFragment = new ProductosFragment();
            } else if (itemId == R.id.nav_movimientos) {
                selectedFragment = new MovimientosFragment();
            } else if (itemId == R.id.nav_perfil) {
                selectedFragment = new PerfilFragment();
            }

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
                return true;
            }
            return false;
        });
    }
}
