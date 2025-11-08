package com.example.lab3.ui.contratos;

import android.app.Application;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.lab3.modal.Contrato;
import com.example.lab3.modal.Inmueble;
import com.example.lab3.modal.Pago;
import com.example.lab3.request.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ContratosViewModel extends AndroidViewModel {
    private final MutableLiveData<List<Inmueble>> mInmuebles = new MutableLiveData<>();

    public ContratosViewModel(@NonNull Application application) {
        super(application);
        cargarInmueblesConContrato();
    }

    public LiveData<List<Inmueble>> getInmueblesConContrato() {
        return mInmuebles;
    }

    public void cargarInmueblesConContrato() {
        String token = ApiClient.leerToken(getApplication());
        ApiClient.InmobiliariaServicios api = ApiClient.getApiInmobiliaria();
        Call<List<Inmueble>> call = api.obtenerInmueblesConContrato("Bearer " + token);

        call.enqueue(new Callback<List<Inmueble>>() {
            @Override
            public void onResponse(Call<List<Inmueble>> call, Response<List<Inmueble>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    mInmuebles.postValue(response.body());
                } else {
                    Toast.makeText(getApplication(), "No hay inmuebles con contrato", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Inmueble>> call, Throwable t) {
                Toast.makeText(getApplication(), "Error servidor: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}