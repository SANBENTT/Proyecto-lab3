package com.example.lab3.ui.contratos;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.example.lab3.R;
import com.example.lab3.databinding.FragmentDetalleContratoBinding;
import com.example.lab3.modal.Contrato;
import com.example.lab3.request.ApiClient;

public class DetalleContratoFragment extends Fragment {
    private DetalleContratoViewModel vm;
    private FragmentDetalleContratoBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentDetalleContratoBinding.inflate(inflater, container, false);
        vm = new ViewModelProvider(this).get(DetalleContratoViewModel.class);

        vm.getContrato().observe(getViewLifecycleOwner(), contrato -> {
            if (contrato != null) {
                binding.tvCodigoContrato.setText(String.valueOf(contrato.getIdContrato()));
                binding.tvFechaInicio.setText(contrato.getFechaInicio());
                binding.tvFechaFin.setText(contrato.getFechaFinalizacion());
                binding.tvMontoAlquiler.setText("$ " + contrato.getMontoAlquiler());
                binding.tvInquilino.setText(contrato.getInquilino() != null
                        ? contrato.getInquilino().getNombre()
                        : "Sin asignar");
                binding.tvInmuebleC.setText(contrato.getInmueble() != null
                        ? contrato.getInmueble().getDireccion()
                        : "Sin datos");
            }
        });

        vm.obtenerContrato(getArguments());

        binding.btnPagos.setOnClickListener(v -> {
            int idContrato = vm.getIdContratoActual();
            Bundle b = new Bundle();
            b.putInt("idContrato", idContrato);
            Navigation.findNavController(v).navigate(R.id.detallePagosFragment, b);
        });

        return binding.getRoot();
    }
}