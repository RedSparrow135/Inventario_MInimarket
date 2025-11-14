package com.example.proyectofinal.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.proyectofinal.R;
import com.example.proyectofinal.database.CategoriaDAO;
import com.example.proyectofinal.database.ProductoDAO;
import com.example.proyectofinal.models.Categoria;
import com.example.proyectofinal.models.Producto;

import java.util.ArrayList;

public class RegistrarProductoActivity extends AppCompatActivity {

    EditText etNombre, etDescripcion, etCodigo, etPrecioCompra, etPrecioVenta, etStockActual, etStockMinimo, etCaducidad;
    Spinner spCategoria;
    ProductoDAO productoDAO;
    CategoriaDAO categoriaDAO;
    Button btnRegresar;

    ArrayList<Categoria> listaCategorias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar_producto);

        // === Inicializar vistas ===
        etNombre = findViewById(R.id.etNombre);
        etDescripcion = findViewById(R.id.etDescripcion);
        etCodigo = findViewById(R.id.etCodigo);
        etPrecioCompra = findViewById(R.id.etPrecioCompra);
        etPrecioVenta = findViewById(R.id.etPrecioVenta);
        etStockActual = findViewById(R.id.etStockActual);
        etStockMinimo = findViewById(R.id.etStockMinimo);
        etCaducidad = findViewById(R.id.etCaducidad);
        spCategoria = findViewById(R.id.spCategoria);

        btnRegresar = findViewById(R.id.btnRegresar);
        btnRegresar.setOnClickListener(v -> finish());

        productoDAO = new ProductoDAO(this);
        categoriaDAO = new CategoriaDAO(this);

        // === Cargar categorías ===
        cargarCategorias();

        findViewById(R.id.btnGuardar).setOnClickListener(v -> guardarProducto());
    }

    private void cargarCategorias() {
        listaCategorias = categoriaDAO.obtenerCategorias();

        if (listaCategorias.isEmpty()) {
            Toast.makeText(this, "No hay categorías registradas", Toast.LENGTH_SHORT).show();
            return;
        }

        ArrayAdapter<Categoria> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                listaCategorias
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategoria.setAdapter(adapter);
    }

    private void guardarProducto() {
        if (etNombre.getText().toString().isEmpty()) {
            Toast.makeText(this, "Ingrese el nombre del producto", Toast.LENGTH_SHORT).show();
            return;
        }

        Producto p = new Producto();
        p.setNombre(etNombre.getText().toString());
        p.setDescripcion(etDescripcion.getText().toString());
        p.setCodigoBarras(etCodigo.getText().toString());
        p.setPrecioCompra(Double.parseDouble(etPrecioCompra.getText().toString()));
        p.setPrecioVenta(Double.parseDouble(etPrecioVenta.getText().toString()));
        p.setStockActual(0); // si no hay campo stock actual
        p.setStockMinimo(Integer.parseInt(etStockMinimo.getText().toString()));
        p.setFechaCaducidad(etCaducidad.getText().toString());

        // ✅ Obtener la categoría seleccionada
        Categoria categoriaSeleccionada = (Categoria) spCategoria.getSelectedItem();
        if (categoriaSeleccionada != null) {
            p.setIdCategoria(categoriaSeleccionada.getIdCategoria());
        }

        long id = productoDAO.insertarProducto(p);

        if (id > 0) {
            Toast.makeText(this, "Producto registrado correctamente", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al registrar producto", Toast.LENGTH_SHORT).show();
        }
    }
}
