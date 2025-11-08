package com.example.lab3.ui.contratos;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab3.R;
import com.example.lab3.modal.Pago;

import java.util.List;

public class PagosAdapter extends RecyclerView.Adapter<PagosAdapter.PagoViewHolder> {
    private List<Pago> lista;
    private Context context;

    public PagosAdapter(List<Pago> lista, Context context) {
        this.lista = lista;
        this.context = context;
    }

    @NonNull
    @Override
    public PagoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pago, parent, false);
        return new PagoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull PagoViewHolder holder, int position) {
        Pago p = lista.get(position);
        holder.tvCodigoPago.setText("Código de pago: " + p.getIdPago());
        holder.tvNumeroPago.setText("Número de pago: " + p.getNumeroPago());
        holder.tvContratoId.setText("Contrato: " + p.getIdContrato());
        holder.tvImporte.setText("Importe: $" + p.getImporte());
        holder.tvFechaPago.setText("Fecha: " + p.getFechaPago());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public class PagoViewHolder extends RecyclerView.ViewHolder {
        TextView tvCodigoPago, tvNumeroPago, tvContratoId, tvImporte, tvFechaPago;
        CardView cardView;

        public PagoViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.idCardPago);
            tvCodigoPago = itemView.findViewById(R.id.tvCodigoPago);
            tvNumeroPago = itemView.findViewById(R.id.tvNumeroPago);
            tvContratoId = itemView.findViewById(R.id.tvContratoId);
            tvImporte = itemView.findViewById(R.id.tvImporte);
            tvFechaPago = itemView.findViewById(R.id.tvFechaPago);
        }
    }
}

