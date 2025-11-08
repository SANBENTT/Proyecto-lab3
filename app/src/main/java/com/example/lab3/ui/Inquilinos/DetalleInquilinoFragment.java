package com.example.lab3.ui.Inquilinos;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.lab3.R;
import com.example.lab3.databinding.FragmentDetalleInquilinoBinding;
import com.example.lab3.modal.Inmueble;

public class DetalleInquilinoFragment extends Fragment {

    private DetalleInquilinoViewModel vm;
    private FragmentDetalleInquilinoBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentDetalleInquilinoBinding.inflate(inflater, container, false);
        vm = new ViewModelProvider(this).get(DetalleInquilinoViewModel.class);

        vm.getInquilino().observe(getViewLifecycleOwner(), inquilino -> {
            if (inquilino != null) {
                binding.tvNombre.setText(inquilino.getNombre() + " " + inquilino.getApellido());
                binding.tvDni.setText(inquilino.getDni());
                binding.tvTelefono.setText(inquilino.getTelefono());
                binding.tvEmail.setText(inquilino.getEmail());
            }
        });


        vm.obtenerInquilino(getArguments());
        return binding.getRoot();
    }
}