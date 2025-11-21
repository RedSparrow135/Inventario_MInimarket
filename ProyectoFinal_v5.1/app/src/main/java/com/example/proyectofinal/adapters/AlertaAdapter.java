package com.example.proyectofinal.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectofinal.R;
import com.example.proyectofinal.models.Alerta;

import java.util.ArrayList;

public class AlertaAdapter extends RecyclerView.Adapter<AlertaAdapter.ViewHolder> {

    private ArrayList<Alerta> lista;

    public AlertaAdapter(ArrayList<Alerta> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_alerta, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Alerta a = lista.get(position);
        holder.tvTipoAlerta.setText(a.getTipoAlerta().equals("stock_bajo") ? "⚠️ Stock Bajo" : "⏰ Caducidad Próxima");
        holder.tvMensajeAlerta.setText(a.getMensaje());
        holder.tvFechaAlerta.setText("Fecha: " + a.getFechaAlerta());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTipoAlerta, tvMensajeAlerta, tvFechaAlerta;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTipoAlerta = itemView.findViewById(R.id.tvTipoAlerta);
            tvMensajeAlerta = itemView.findViewById(R.id.tvMensajeAlerta);
            tvFechaAlerta = itemView.findViewById(R.id.tvFechaAlerta);
        }
    }
}
