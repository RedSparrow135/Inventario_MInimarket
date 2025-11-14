package com.example.proyectofinal.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectofinal.R;
import com.example.proyectofinal.models.Producto;

import java.util.ArrayList;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ViewHolder> {

    private ArrayList<Producto> listaProductos;
    private Context context;

    // Constructor con contexto y lista
    public ProductoAdapter(Context context, ArrayList<Producto> listaProductos) {
        this.context = context;
        this.listaProductos = listaProductos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_producto, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Producto producto = listaProductos.get(position);

        holder.tvNombreProducto.setText(producto.getNombre());
        holder.tvSku.setText("SKU: " + producto.getCodigoBarras());
        holder.tvCantidad.setText(producto.getStockActual() + " unidades");

        // =============================
        // Estado del stock
        // =============================
        if (producto.getStockActual() > 20) {
            holder.tvEstado.setText("En Stock");
            holder.tvEstado.setTextColor(context.getResources().getColor(R.color.verde_ok));
        } else if (producto.getStockActual() > 5) {
            holder.tvEstado.setText("Stock Bajo");
            holder.tvEstado.setTextColor(context.getResources().getColor(R.color.amarillo));
        } else {
            holder.tvEstado.setText("Stock Crítico");
            holder.tvEstado.setTextColor(context.getResources().getColor(R.color.rojo_alerta));
        }

        // =============================
        // Imagen temporal (placeholder)
        // =============================
        holder.ivProducto.setImageResource(R.drawable.ic_image);
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    // =============================
    // 🔹 Método para actualizar lista (para el buscador)
    // =============================
    public void actualizarLista(ArrayList<Producto> nuevaLista) {
        this.listaProductos = nuevaLista;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivProducto;
        TextView tvNombreProducto, tvSku, tvEstado, tvCantidad;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProducto = itemView.findViewById(R.id.ivProducto);
            tvNombreProducto = itemView.findViewById(R.id.tvNombreProducto);
            tvSku = itemView.findViewById(R.id.tvSku);
            tvEstado = itemView.findViewById(R.id.tvEstado);
            tvCantidad = itemView.findViewById(R.id.tvCantidad);
        }
    }
}
