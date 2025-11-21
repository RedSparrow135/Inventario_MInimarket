package com.example.proyectofinal.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.proyectofinal.R;
// import com.example.proyectofinal.database.UsuarioDAO;
// import com.example.proyectofinal.models.Usuario;

public class LoginActivity extends AppCompatActivity {

    EditText etUsuario, etContrasena;
    Button btnLogin;
    // UsuarioDAO usuarioDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsuario = findViewById(R.id.etUsuario);
        etContrasena = findViewById(R.id.etContrasena);
        btnLogin = findViewById(R.id.btnLogin);

        // usuarioDAO = new UsuarioDAO(this);

        btnLogin.setOnClickListener(v -> autenticar());
    }

    private void autenticar() {
        String user = etUsuario.getText().toString().trim();
        String pass = etContrasena.getText().toString().trim();

        if (user.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Ingrese usuario y contraseña", Toast.LENGTH_SHORT).show();
            return;
        }

        // 🔹 Simulación temporal de login exitoso (sin base de datos)
        if (user.equals("admin") && pass.equals("1234")) {
            Toast.makeText(this, "Bienvenido " + user, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("rol", "Administrador");
            intent.putExtra("idUsuario", 1);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Credenciales incorrectas o usuario inactivo", Toast.LENGTH_SHORT).show();
        }

        /*
        // Código real (comentado temporalmente)
        Usuario u = usuarioDAO.login(user, pass);
        if (u != null) {
            Toast.makeText(this, "Bienvenido " + u.getNombre(), Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("rol", u.getRol());
            intent.putExtra("idUsuario", u.getIdUsuario());
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Credenciales incorrectas o usuario inactivo", Toast.LENGTH_SHORT).show();
        }
        */
    }
}
