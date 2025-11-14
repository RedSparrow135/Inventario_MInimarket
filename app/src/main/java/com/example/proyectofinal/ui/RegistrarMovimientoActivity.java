package com.example.proyectofinal.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.proyectofinal.R;
import com.example.proyectofinal.database.MovimientoDAO;
import com.example.proyectofinal.models.Movimiento;

public class RegistrarMovimientoActivity extends AppCompatActivity {

    EditText etIdProducto, etCantidad, etMotivo;
    RadioGroup rgTipo;
    MovimientoDAO movimientoDAO;
    Button btnRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar_movimiento);

        etIdProducto = findViewById(R.id.etIdProducto);
        etCantidad = findViewById(R.id.etCantidad);
        etMotivo = findViewById(R.id.etMotivo);
        rgTipo = findViewById(R.id.rgTipo);

        movimientoDAO = new MovimientoDAO(this);
        btnRegresar = findViewById(R.id.btnRegresar);
        btnRegresar.setOnClickListener(v -> finish());

        findViewById(R.id.btnGuardarMovimiento).setOnClickListener(v -> guardarMovimiento());
    }

    private void guardarMovimiento() {
        if (etIdProducto.getText().toString().isEmpty() || etCantidad.getText().toString().isEmpty()) {
            Toast.makeText(this, "Complete los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        int idProducto = Integer.parseInt(etIdProducto.getText().toString());
        int cantidad = Integer.parseInt(etCantidad.getText().toString());
        String motivo = etMotivo.getText().toString();

        int selectedId = rgTipo.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Seleccione el tipo de movimiento", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton rb = findViewById(selectedId);
        String tipo = rb.getText().toString().toLowerCase();

        Movimiento m = new Movimiento();
        m.setIdProducto(idProducto);
        m.setCantidad(cantidad);
        m.setMotivo(motivo);
        m.setTipoMovimiento(tipo);
        m.setIdUsuario(1); // puedes reemplazar con el id del usuario logueado

        long id = movimientoDAO.registrarMovimiento(m);
        if (id > 0) {
            Toast.makeText(this, "Movimiento registrado correctamente", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al registrar movimiento", Toast.LENGTH_SHORT).show();
        }
    }
}
