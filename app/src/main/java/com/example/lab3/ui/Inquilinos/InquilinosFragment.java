package com.example.lab3.ui.Inquilinos;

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
import com.example.lab3.ui.contratos.ContratosAdapter;
import com.example.lab3.ui.contratos.ContratosViewModel;

public class InquilinosFragment extends Fragment {

    private InquilinosViewModel vm;
    private RecyclerView rvInquilinos;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_inquilinos, container, false);
        rvInquilinos = root.findViewById(R.id.rvInquilinos);
        rvInquilinos.setLayoutManager(new LinearLayoutManager(getContext()));

        vm = new ViewModelProvider(this).get(InquilinosViewModel.class);

        vm.getInmueblesConContrato().observe(getViewLifecycleOwner(), inmuebles -> {
            // Usar el nuevo adapter específico para inquilinos
            InquilinosAdapter adapter = new InquilinosAdapter(inmuebles, getContext());
            rvInquilinos.setAdapter(adapter);
        });

        return root;
    }
}