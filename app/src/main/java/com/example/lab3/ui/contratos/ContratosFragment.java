package com.example.lab3.ui.contratos;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.lab3.R;

public class ContratosFragment extends Fragment {

    private ContratosViewModel vm;
    private RecyclerView rvContratos;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_contratos, container, false);
        rvContratos = root.findViewById(R.id.rvContratos);
        rvContratos.setLayoutManager(new LinearLayoutManager(getContext()));

        vm = new ViewModelProvider(this).get(ContratosViewModel.class);

        vm.getInmueblesConContrato().observe(getViewLifecycleOwner(), inmuebles -> {
            ContratosAdapter adapter = new ContratosAdapter(inmuebles, getContext());
            rvContratos.setAdapter(adapter);
        });

        return root;
    }
}
