package com.example.lab3.ui.contratos;

import android.app.Application;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.lab3.modal.Pago;
import com.example.lab3.request.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetallePagosViewModel extends AndroidViewModel {
    private MutableLiveData<List<Pago>> pagos = new MutableLiveData<>();

    public DetallePagosViewModel(@NonNull Application application) {
        super(application);
    }


    public LiveData<List<Pago>> getPagos() {
        return pagos;
    }

    public void cargarPagos(Bundle bundle) {
        if (bundle == null || !bundle.containsKey("idContrato")) return;

        int idContrato = bundle.getInt("idContrato");
        String token = ApiClient.leerToken(getApplication());

        Call<List<Pago>> llamada = ApiClient.getApiInmobiliaria().obtenerPagosPorContrato("Bearer " + token, idContrato);

        llamada.enqueue(new Callback<List<Pago>>() {
            @Override
            public void onResponse(Call<List<Pago>> call, Response<List<Pago>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    pagos.postValue(response.body());
                } else {
                    Toast.makeText(getApplication(), "No hay pagos registrados para este contrato", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Pago>> call, Throwable t) {
                Toast.makeText(getApplication(), "Error al conectar con el servidor: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}