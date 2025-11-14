package com.example.proyectofinal.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectofinal.R;
import com.example.proyectofinal.models.Movimiento;

import java.util.ArrayList;

public class MovimientoAdapter extends RecyclerView.Adapter<MovimientoAdapter.ViewHolder> {

    private final ArrayList<Movimiento> lista;
    private final Context context;

    public MovimientoAdapter(ArrayList<Movimiento> lista, Context context) {
        this.lista = lista;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movimiento, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Movimiento m = lista.get(position);

        holder.tvTipo.setText(m.getTipoMovimiento());
        holder.tvCantidad.setText(String.valueOf(m.getCantidad()));
        holder.tvMotivo.setText(m.getMotivo());
        holder.tvFecha.setText(m.getFecha());

        // 🎨 Cambiar colores e íconos según tipo
        if ("Entrada".equalsIgnoreCase(m.getTipoMovimiento())) {
            holder.iconTipo.setImageResource(R.drawable.ic_arrow_up);
            holder.iconTipo.setColorFilter(ContextCompat.getColor(context, R.color.teal_700));
            holder.cardMovimiento.setCardBackgroundColor(ContextCompat.getColor(context, R.color.teal_50));
        } else {
            holder.iconTipo.setImageResource(R.drawable.ic_arrow_down);
            holder.iconTipo.setColorFilter(ContextCompat.getColor(context, R.color.red_600));
            holder.cardMovimiento.setCardBackgroundColor(ContextCompat.getColor(context, R.color.red_50));
        }
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTipo, tvCantidad, tvMotivo, tvFecha;
        ImageView iconTipo;
        CardView cardMovimiento;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTipo = itemView.findViewById(R.id.tvTipo);
            tvCantidad = itemView.findViewById(R.id.tvCantidad);
            tvMotivo = itemView.findViewById(R.id.tvMotivo);
            tvFecha = itemView.findViewById(R.id.tvFecha);
            iconTipo = itemView.findViewById(R.id.iconTipo);
            cardMovimiento = itemView.findViewById(R.id.cardMovimiento);
        }
    }
}
