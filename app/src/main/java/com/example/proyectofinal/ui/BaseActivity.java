package com.example.proyectofinal.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.proyectofinal.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public abstract class BaseActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // ✅ Cargar el layout base que contiene la barra de navegación
        setContentView(R.layout.activity_base);

        bottomNavigationView = findViewById(R.id.bottomNavigation);
        setupBottomNavigation(bottomNavigationView);
    }

    // ✅ Método para insertar el layout específico de cada pantalla
    protected void setContentLayout(int layoutResId) {
        FrameLayout contentFrame = findViewById(R.id.content_frame);

        if (contentFrame != null) {
            LayoutInflater inflater = LayoutInflater.from(this);
            View contentView = inflater.inflate(layoutResId, contentFrame, false);
            contentFrame.addView(contentView);
        } else {
            throw new NullPointerException("El FrameLayout 'content_frame' no se encontró en activity_base.xml");
        }
    }

    private void setupBottomNavigation(BottomNavigationView bottomNavigationView) {
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                return true;
            } else if (itemId == R.id.nav_movimientos) {
                startActivity(new android.content.Intent(this, MovimientosActivity.class));
                return true;
            } else if (itemId == R.id.nav_alertas) {
                startActivity(new android.content.Intent(this, AlertasActivity.class));
                return true;
            } else if (itemId == R.id.nav_perfil) {
                startActivity(new android.content.Intent(this, PerfilActivity.class));
                return true;
            }

            return false;
        });
    }
}
