package com.example.proyectofinal.ui;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.AdapterView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.proyectofinal.R;
import com.example.proyectofinal.database.LoteDAO;
import com.example.proyectofinal.database.ProductoDAO;
import com.example.proyectofinal.models.Lote;
import com.example.proyectofinal.models.Producto;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class RegistrarProductoActivity extends AppCompatActivity {

    EditText etNombre, etDescripcion, etCodigo, etPrecioCompra, etPrecioVenta,
            etStockActual, etStockMinimo, etCaducidad;

    Spinner spLote;
    Button btnRegresar;

    ProductoDAO productoDAO;
    LoteDAO loteDAO;

    private int idProductoEditar = 0;
    private boolean esEdicion = false;
    private boolean modoNuevoLote = false;
    private boolean modoEditarConLotes = false;

    private List<Lote> listaLotes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar_producto);

        // Inputs
        etNombre       = findViewById(R.id.etNombre);
        etDescripcion  = findViewById(R.id.etDescripcion);
        etCodigo       = findViewById(R.id.etCodigo);
        etPrecioCompra = findViewById(R.id.etPrecioCompra);
        etPrecioVenta  = findViewById(R.id.etPrecioVenta);
        etStockActual  = findViewById(R.id.etStockActual);
        etStockMinimo  = findViewById(R.id.etStockMinimo);
        etCaducidad    = findViewById(R.id.etCaducidad);
        spLote         = findViewById(R.id.spLote);

        configurarDatePickerCaducidad();

        btnRegresar = findViewById(R.id.btnRegresar);
        btnRegresar.setOnClickListener(v -> finish());

        productoDAO = new ProductoDAO(this);
        loteDAO = new LoteDAO(this);

        // Leer modo
        String modo = getIntent().getStringExtra("modo");
        if ("nuevo_lote".equals(modo)) modoNuevoLote = true;
        if ("editar_con_lotes".equals(modo)) modoEditarConLotes = true;

        // ID producto
        idProductoEditar = getIntent().getIntExtra("idProducto", 0);
        if (idProductoEditar > 0) {
            esEdicion = true;
            cargarProducto(idProductoEditar);
        }

        configurarSegunModo();

        findViewById(R.id.btnGuardar).setOnClickListener(v -> guardarProducto());

        // === CAMBIAR TÍTULO SEGÚN EL MODO ===
        TextView titulo = findViewById(R.id.tvTituloFormulario);

        if (modoNuevoLote) {
            titulo.setText("Registro de Lote");
        }
        else if (modoEditarConLotes) {
            titulo.setText("Actualizar o Ver Lotes");
        }
        else if (!esEdicion) {
            titulo.setText("Registro de Producto");
        }

    }

    private void configurarSegunModo() {

        if (!esEdicion && !modoNuevoLote && !modoEditarConLotes) {
            spLote.setVisibility(View.GONE);
            return;
        }

        if (modoNuevoLote) {
            spLote.setVisibility(View.GONE);
            return;
        }

        if (modoEditarConLotes) {
            spLote.setVisibility(View.VISIBLE);
            cargarLotesDesdeDB(idProductoEditar);

            spLote.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                    if (pos == 0) {
                        limpiarCamposLote();
                    } else {
                        cargarDatosDelLoteSeleccionado(pos - 1);
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {}
            });
        }
    }

    private void cargarDatosDelLoteSeleccionado(int index) {
        Lote l = listaLotes.get(index);

        // DATOS DEL LOTE
        etPrecioCompra.setText(String.valueOf(l.getPrecioCompra()));
        etPrecioVenta.setText(String.valueOf(l.getPrecioVenta()));
        etStockActual.setText(String.valueOf(l.getStockActual()));
        etStockMinimo.setText(String.valueOf(l.getStockMinimo()));
        etCaducidad.setText(l.getFechaCaducidad());

        // DATOS DEL PRODUCTO (del lote)
        etNombre.setText(l.getNombre());
        etDescripcion.setText(l.getDescripcion());
        etCodigo.setText(l.getCodigoBarras());
    }

    private void limpiarCamposLote() {
        etNombre.setText("");
        etDescripcion.setText("");
        etCodigo.setText("");
        etPrecioCompra.setText("");
        etPrecioVenta.setText("");
        etStockActual.setText("");
        etStockMinimo.setText("");
        etCaducidad.setText("");
    }

    private void cargarLotesDesdeDB(int idProducto) {
        listaLotes = loteDAO.obtenerLotesPorProducto(idProducto);

        List<String> items = new ArrayList<>();
        items.add("Escoge el lote");

        for (Lote l : listaLotes) {
            items.add("Lote " + l.getNumeroLote() + " – " + l.getStockActual() + " und");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                items
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spLote.setAdapter(adapter);
    }

    private void configurarDatePickerCaducidad() {
        etCaducidad.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();

            DatePickerDialog dialog = new DatePickerDialog(
                    this,
                    (view, y, m, d) -> {
                        m++;
                        etCaducidad.setText(String.format("%04d-%02d-%02d", y, m, d));
                    },
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            );
            dialog.show();
        });
    }

    private void cargarProducto(int id) {
        Producto p = productoDAO.obtenerProductoPorId(id);

        etNombre.setText(p.getNombre());
        etDescripcion.setText(p.getDescripcion());
        etCodigo.setText(p.getCodigoBarras());
    }

    private void guardarProducto() {

        // REGISTRAR PRODUCTO
        if (!esEdicion && !modoNuevoLote && !modoEditarConLotes) {

            Producto p = new Producto();
            p.setNombre(etNombre.getText().toString());
            p.setDescripcion(etDescripcion.getText().toString());
            p.setCodigoBarras(etCodigo.getText().toString());

            p.setPrecioCompra(Double.parseDouble(etPrecioCompra.getText().toString()));
            p.setPrecioVenta(Double.parseDouble(etPrecioVenta.getText().toString()));
            p.setStockActual(Integer.parseInt(etStockActual.getText().toString()));
            p.setStockMinimo(Integer.parseInt(etStockMinimo.getText().toString()));
            p.setFechaCaducidad(etCaducidad.getText().toString());

            long idNuevo = productoDAO.insertarProducto(p);

            if (idNuevo > 0) {

                Lote lote = new Lote();
                lote.setIdProducto((int) idNuevo);
                lote.setNumeroLote(1);

                lote.setNombre(p.getNombre());
                lote.setDescripcion(p.getDescripcion());
                lote.setCodigoBarras(p.getCodigoBarras());

                lote.setPrecioCompra(p.getPrecioCompra());
                lote.setPrecioVenta(p.getPrecioVenta());
                lote.setStockActual(p.getStockActual());
                lote.setStockMinimo(p.getStockMinimo());
                lote.setFechaCaducidad(p.getFechaCaducidad());

                loteDAO.insertarLote(lote);

                Toast.makeText(this, "Producto y Lote 1 Registrados", Toast.LENGTH_SHORT).show();
                finish();
            }
            return;
        }

        // NUEVO LOTE
        if (modoNuevoLote) {

            int next = loteDAO.obtenerSiguienteNumero(idProductoEditar);

            Lote lote = new Lote();
            lote.setIdProducto(idProductoEditar);
            lote.setNumeroLote(next);

            lote.setNombre(etNombre.getText().toString());
            lote.setDescripcion(etDescripcion.getText().toString());
            lote.setCodigoBarras(etCodigo.getText().toString());

            lote.setPrecioCompra(Double.parseDouble(etPrecioCompra.getText().toString()));
            lote.setPrecioVenta(Double.parseDouble(etPrecioVenta.getText().toString()));
            lote.setStockActual(Integer.parseInt(etStockActual.getText().toString()));
            lote.setStockMinimo(Integer.parseInt(etStockMinimo.getText().toString()));
            lote.setFechaCaducidad(etCaducidad.getText().toString());

            loteDAO.insertarLote(lote);

            Toast.makeText(this, "Nuevo lote creado", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // EDITAR UN LOTE
        if (modoEditarConLotes && esEdicion) {

            int pos = spLote.getSelectedItemPosition();

            if (pos == 0) {
                Toast.makeText(this, "Selecciona un lote para actualizar", Toast.LENGTH_SHORT).show();
                return;
            }

            Lote lote = listaLotes.get(pos - 1);

            lote.setNombre(etNombre.getText().toString());
            lote.setDescripcion(etDescripcion.getText().toString());
            lote.setCodigoBarras(etCodigo.getText().toString());

            lote.setPrecioCompra(Double.parseDouble(etPrecioCompra.getText().toString()));
            lote.setPrecioVenta(Double.parseDouble(etPrecioVenta.getText().toString()));
            lote.setStockActual(Integer.parseInt(etStockActual.getText().toString()));
            lote.setStockMinimo(Integer.parseInt(etStockMinimo.getText().toString()));
            lote.setFechaCaducidad(etCaducidad.getText().toString());

            loteDAO.actualizarLote(lote);

            // Si es lote 1 → actualiza también producto
            if (lote.getNumeroLote() == 1) {
                Producto p = new Producto();
                p.setIdProducto(idProductoEditar);
                p.setNombre(lote.getNombre());
                p.setDescripcion(lote.getDescripcion());
                p.setCodigoBarras(lote.getCodigoBarras());
                p.setPrecioCompra(lote.getPrecioCompra());
                p.setPrecioVenta(lote.getPrecioVenta());
                p.setStockActual(lote.getStockActual());
                p.setStockMinimo(lote.getStockMinimo());
                p.setFechaCaducidad(lote.getFechaCaducidad());

                productoDAO.actualizarProducto(p);
            }

            Toast.makeText(this, "Lote actualizado", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}
