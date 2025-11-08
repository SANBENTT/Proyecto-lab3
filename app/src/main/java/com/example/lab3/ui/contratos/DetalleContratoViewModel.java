package com.example.lab3.ui.contratos;

import android.app.Application;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.lab3.modal.Contrato;
import com.example.lab3.modal.Inmueble;
import com.example.lab3.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetalleContratoViewModel extends AndroidViewModel{
    private MutableLiveData<Contrato> contrato = new MutableLiveData<>();
    private int idContratoActual = -1;

    public DetalleContratoViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Contrato> getContrato() {
        return contrato;
    }

    public int getIdContratoActual() {
        return idContratoActual;
    }

    public void obtenerContrato(Bundle bundle) {
        if (bundle == null) return;

        Inmueble inmueble = (Inmueble) bundle.getSerializable("inmueble");
        if (inmueble == null) return;

        String token = ApiClient.leerToken(getApplication());
        Call<Contrato> llamada = ApiClient.getApiInmobiliaria()
                .obtenerContratoPorInmueble("Bearer " + token, inmueble.getIdInmueble());

        llamada.enqueue(new Callback<Contrato>() {
            @Override
            public void onResponse(Call<Contrato> call, Response<Contrato> response) {
                if (response.isSuccessful() && response.body() != null) {
                    contrato.postValue(response.body());
                    idContratoActual = response.body().getIdContrato();
                } else {
                    Toast.makeText(getApplication(), "No se encontró contrato para este inmueble", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Contrato> call, Throwable t) {
                Toast.makeText(getApplication(), "Error al conectar con el servidor: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}