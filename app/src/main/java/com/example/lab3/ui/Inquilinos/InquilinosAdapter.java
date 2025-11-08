package com.example.lab3.ui.Inquilinos;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.lab3.R;
import com.example.lab3.modal.Inmueble;

import java.util.List;

public class InquilinosAdapter extends RecyclerView.Adapter<InquilinosAdapter.InquilinoViewHolder> {
    private List<Inmueble> lista;
    private Context context;
    private String urlBase = "https://inmobiliariaulp-amb5hwfqaraweyga.canadacentral-01.azurewebsites.net";

    public InquilinosAdapter(List<Inmueble> lista, Context context) {
        this.lista = lista;
        this.context = context;
    }

    @NonNull
    @Override
    public InquilinoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contrato, parent, false);
        return new InquilinoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull InquilinoViewHolder holder, int position) {
        Inmueble i = lista.get(position);
        holder.tvDireccion.setText(i.getDireccion());
        holder.tvUso.setText(i.getUso());
        holder.tvPrecio.setText("$" + i.getValor());
        Glide.with(context)
                .load(urlBase + i.getImagen())
                .placeholder(R.drawable.inm)
                .into(holder.img);

        // Cambiar el texto del botón para que sea más específico
        holder.btnVer.setText("Ver Inquilino");

        holder.btnVer.setOnClickListener(v -> {
            Bundle b = new Bundle();
            b.putSerializable("inmueble", i);
            // Navegar al detalle del inquilino en lugar del contrato
            Navigation.findNavController(v).navigate(R.id.detalleInquilinoFragment, b);
        });
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public class InquilinoViewHolder extends RecyclerView.ViewHolder {
        TextView tvDireccion, tvUso, tvPrecio;
        ImageView img;
        Button btnVer;
        CardView card;

        public InquilinoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDireccion = itemView.findViewById(R.id.tvDireccionContrato);
            tvUso = itemView.findViewById(R.id.tvUsoContrato);
            tvPrecio = itemView.findViewById(R.id.tvPrecioContrato);
            img = itemView.findViewById(R.id.imgInmuebleContrato);
            btnVer = itemView.findViewById(R.id.btnVerContrato);
            card = itemView.findViewById(R.id.cardContrato);
        }
    }
}
