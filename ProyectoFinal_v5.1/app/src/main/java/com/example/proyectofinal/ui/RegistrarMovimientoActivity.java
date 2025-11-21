package com.example.proyectofinal.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.proyectofinal.R;
import com.example.proyectofinal.database.LoteDAO;
import com.example.proyectofinal.database.MovimientoDAO;
import com.example.proyectofinal.models.Movimiento;

import java.util.ArrayList;

public class RegistrarMovimientoActivity extends AppCompatActivity {

    Spinner spIdProducto;
    EditText etCantidad, etMotivo;
    RadioGroup rgTipo;

    MovimientoDAO movimientoDAO;
    LoteDAO loteDAO;

    Button btnRegresar;

    ArrayList<String> listaIds;
    ArrayAdapter<String> adapterLotes;

    private View contenedorItems;
    private Button btnAgregarItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar_movimiento);

        spIdProducto = findViewById(R.id.spIdProducto);
        etCantidad = findViewById(R.id.etCantidad);
        etMotivo = findViewById(R.id.etMotivo);
        rgTipo = findViewById(R.id.rgTipo);

        movimientoDAO = new MovimientoDAO(this);
        loteDAO = new LoteDAO(this);

        btnRegresar = findViewById(R.id.btnRegresar);
        btnRegresar.setOnClickListener(v -> finish());

        // nuevo contenedor de items
        contenedorItems = findViewById(R.id.contenedorMovimientos);
        btnAgregarItem = findViewById(R.id.btnAgregarItem);

        cargarIdsEnSpinner();

        btnAgregarItem.setOnClickListener(v -> agregarItemExtra());

        findViewById(R.id.btnGuardarMovimiento).setOnClickListener(v -> guardarMovimiento());
    }

    private void cargarIdsEnSpinner() {
        listaIds = loteDAO.obtenerIdsLotesParaMovimiento();

        adapterLotes = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                listaIds
        );

        adapterLotes.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spIdProducto.setAdapter(adapterLotes);
    }

    // --- NUEVO: añadir un item extra ---
    private void agregarItemExtra() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View itemView = inflater.inflate(R.layout.item_regmovimiento, null);

        Spinner sp = itemView.findViewById(R.id.spItemProducto);
        sp.setAdapter(adapterLotes);

        contenedorItems.setVisibility(View.VISIBLE);
        ((android.widget.LinearLayout) contenedorItems).addView(itemView);
    }

    // --- modificar para guardar múltiples movimientos ---
    private void guardarMovimiento() {

        // Guardar el primer movimiento
        if (!guardarItemIndividual(spIdProducto, etCantidad, etMotivo, rgTipo)) {
            Toast.makeText(this, "Revisa el primer movimiento (faltan datos)", Toast.LENGTH_SHORT).show();
            return;
        }

        // Guardar cada item adicional
        android.widget.LinearLayout layout = (android.widget.LinearLayout) contenedorItems;

        for (int i = 0; i < layout.getChildCount(); i++) {

            View item = layout.getChildAt(i);

            Spinner sp = item.findViewById(R.id.spItemProducto);
            EditText cant = item.findViewById(R.id.etItemCantidad);
            EditText mot = item.findViewById(R.id.etItemMotivo);
            RadioGroup rg = item.findViewById(R.id.rgItemTipo);

            if (!guardarItemIndividual(sp, cant, mot, rg)) {

                // ❌ Si hay error, mostramos mensaje y CANCELAMOS TODO
                Toast.makeText(this, "Hay un movimiento adicional incompleto", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // ✨ SI TODO SALIÓ BIEN
        Toast.makeText(this, "Todos los movimientos fueron registrados correctamente", Toast.LENGTH_SHORT).show();
        finish();
    }


    private boolean guardarItemIndividual(Spinner sp, EditText etCant, EditText etMot, RadioGroup rgTipo) {

        if (etCant.getText().toString().isEmpty()) return false;

        String seleccionado = sp.getSelectedItem().toString();
        int idLote = Integer.parseInt(seleccionado.split(" - ")[0]);

        int cantidad = Integer.parseInt(etCant.getText().toString());
        String motivo = etMot.getText().toString();

        int idRadio = rgTipo.getCheckedRadioButtonId();
        if (idRadio == -1) return false;

        RadioButton rb = rgTipo.findViewById(idRadio);
        String tipo = rb.getText().toString().toLowerCase();

        Movimiento m = new Movimiento();
        m.setIdProducto(idLote);
        m.setCantidad(cantidad);
        m.setMotivo(motivo);
        m.setTipoMovimiento(tipo);
        m.setIdUsuario(1);

        long idMov = movimientoDAO.registrarMovimiento(m);

        if (idMov > 0) {
            return movimientoDAO.actualizarStockDesdeMovimiento(idLote, cantidad, tipo);
        }

        return false;
    }
}
