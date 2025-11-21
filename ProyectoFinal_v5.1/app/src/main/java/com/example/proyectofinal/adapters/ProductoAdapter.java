package com.example.proyectofinal.adapters;

import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectofinal.R;
import com.example.proyectofinal.database.LoteDAO;
import com.example.proyectofinal.database.ProductoDAO;
import com.example.proyectofinal.models.Producto;
import com.example.proyectofinal.ui.RegistrarProductoActivity;

import java.util.ArrayList;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ViewHolder> {

    private ArrayList<Producto> listaProductos;
    private Context context;

    public ProductoAdapter(Context context, ArrayList<Producto> listaProductos) {
        this.context = context;
        this.listaProductos = listaProductos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_producto, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Producto producto = listaProductos.get(position);

        holder.tvNombreProducto.setText(producto.getNombre());
        holder.tvSku.setText("SKU: " + producto.getCodigoBarras());

        // 🔥 Obtener stock total de lotes
        LoteDAO loteDAO = new LoteDAO(context);
        int stockTotal = loteDAO.obtenerStockTotalPorProducto(producto.getIdProducto());

        int cantidadLotes = loteDAO.obtenerLotesPorProducto(producto.getIdProducto()).size();
        holder.tvCantidadLotes.setText("Lotes: " + cantidadLotes);


        // Mostrar stock total real
        holder.tvCantidad.setText(stockTotal + " unidades");

        // ===============================
        //   ESTADO DEL STOCK (TEXTO)
        // ===============================
        if (stockTotal > 20) {
            holder.tvEstado.setText("En Stock");
            holder.tvEstado.setTextColor(
                    context.getResources().getColor(R.color.verde_ok)
            );
        } else if (stockTotal > 5) {
            holder.tvEstado.setText("Stock Bajo");
            holder.tvEstado.setTextColor(
                    context.getResources().getColor(R.color.amarillo)
            );
        } else {
            holder.tvEstado.setText("Stock Crítico");
            holder.tvEstado.setTextColor(
                    context.getResources().getColor(R.color.rojo_alerta)
            );
        }

        holder.ivProducto.setImageResource(R.drawable.ic_image);

        // ===============================
        //   ESTADO ACTIVO / INACTIVO
        // ===============================
        holder.btnEstadoProducto.setImageResource(R.drawable.ic_toggle);

        if (producto.getEstado() == 1) {
            // Activo
            holder.itemView.setAlpha(1f);
            holder.btnActualizarProductos.setVisibility(View.VISIBLE);
            holder.btnNuevoLote.setVisibility(View.VISIBLE);

            holder.btnEstadoProducto.setColorFilter(
                    context.getResources().getColor(R.color.teal_700),
                    PorterDuff.Mode.SRC_IN
            );
        } else {
            // Inactivo
            holder.itemView.setAlpha(0.4f);
            holder.btnActualizarProductos.setVisibility(View.GONE);
            holder.btnNuevoLote.setVisibility(View.GONE);

            holder.btnEstadoProducto.setColorFilter(
                    context.getResources().getColor(R.color.gris_oscuro),
                    PorterDuff.Mode.SRC_IN
            );
            holder.tvEstado.setText("Sold out");
            holder.tvEstado.setTextColor(
                    context.getResources().getColor(R.color.rojo_alerta)
            );
        }

        // ===============================
        //   TOGGLE ESTADO 0 <-> 1
        // ===============================
        holder.btnEstadoProducto.setOnClickListener(v -> {
            int nuevoEstado = (producto.getEstado() == 1) ? 0 : 1;

            ProductoDAO dao = new ProductoDAO(context);
            int filas = dao.actualizarEstadoProducto(producto.getIdProducto(), nuevoEstado);

            if (filas > 0) {
                producto.setEstado(nuevoEstado);
                notifyItemChanged(holder.getAdapterPosition());
            }
        });

        // ===============================
        //   BOTÓN ACTUALIZAR → EDITAR
        // ===============================
        holder.btnActualizarProductos.setOnClickListener(v -> {
            Intent intent = new Intent(context, RegistrarProductoActivity.class);
            intent.putExtra("idProducto", producto.getIdProducto());
            intent.putExtra("modo", "editar_con_lotes"); // ⭐ ACTIVAR SELECTOR DE LOTES
            context.startActivity(intent);
        });

        // ===============================
        //   BOTÓN NUEVO LOTE
        // ===============================
        holder.btnNuevoLote.setOnClickListener(v -> {
            Intent intent = new Intent(context, RegistrarProductoActivity.class);
            intent.putExtra("idProducto", producto.getIdProducto());
            intent.putExtra("modo", "nuevo_lote"); // ⭐ NO spinner
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    public void actualizarLista(ArrayList<Producto> nuevaLista) {
        this.listaProductos = nuevaLista;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivProducto;
        TextView tvNombreProducto, tvSku, tvEstado, tvCantidad, tvCantidadLotes;
        ImageView btnActualizarProductos, btnEstadoProducto, btnNuevoLote;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProducto = itemView.findViewById(R.id.ivProducto);
            tvNombreProducto = itemView.findViewById(R.id.tvNombreProducto);
            tvSku = itemView.findViewById(R.id.tvSku);
            tvEstado = itemView.findViewById(R.id.tvEstado);
            tvCantidad = itemView.findViewById(R.id.tvCantidad);
            tvCantidadLotes = itemView.findViewById(R.id.tvCantidadLotes);
            btnActualizarProductos = itemView.findViewById(R.id.btnActualizarProductos);
            btnEstadoProducto = itemView.findViewById(R.id.btnEstadoProducto);
            btnNuevoLote = itemView.findViewById(R.id.btnNuevoLote);
        }
    }
}
