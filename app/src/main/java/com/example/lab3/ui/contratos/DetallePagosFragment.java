package com.example.lab3.ui.contratos;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.lab3.R;
import com.example.lab3.databinding.FragmentDetallePagosBinding;

public class DetallePagosFragment extends Fragment {

    private DetallePagosViewModel vm;
    private FragmentDetallePagosBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentDetallePagosBinding.inflate(inflater, container, false);
        vm = new ViewModelProvider(this).get(DetallePagosViewModel.class);

        binding.rvPagos.setLayoutManager(new LinearLayoutManager(getContext()));

        vm.getPagos().observe(getViewLifecycleOwner(), lista -> {
            if (lista != null) {
                PagosAdapter adapter = new PagosAdapter(lista, getContext());
                binding.rvPagos.setAdapter(adapter);
            }
        });

        vm.cargarPagos(getArguments());
        return binding.getRoot();
    }
}