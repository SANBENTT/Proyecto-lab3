package com.example.lab3.ui.contratos;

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

public class ContratosAdapter extends RecyclerView.Adapter<ContratosAdapter.ContratoViewHolder>{

    private List<Inmueble> lista;
    private Context context;
    private String urlBase = "https://inmobiliariaulp-amb5hwfqaraweyga.canadacentral-01.azurewebsites.net";

    public ContratosAdapter(List<Inmueble> lista, Context context) {
        this.lista = lista;
        this.context = context;
    }

    @NonNull
    @Override
    public ContratoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contrato, parent, false);
        return new ContratoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ContratoViewHolder holder, int position) {
        Inmueble i = lista.get(position);
        holder.tvDireccion.setText(i.getDireccion());
        holder.tvUso.setText(i.getUso());
        holder.tvPrecio.setText("$" + i.getValor());
        Glide.with(context)
                .load(urlBase + i.getImagen())
                .placeholder(R.drawable.inm)
                .into(holder.img);

        holder.btnVer.setOnClickListener(v -> {
            Bundle b = new Bundle();
            b.putSerializable("inmueble", i);
            Navigation.findNavController(v).navigate(R.id.detalleContratoFragment, b);

        });
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public class ContratoViewHolder extends RecyclerView.ViewHolder {
        TextView tvDireccion, tvUso, tvPrecio;
        ImageView img;
        Button btnVer;
        CardView card;

        public ContratoViewHolder(@NonNull View itemView) {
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
