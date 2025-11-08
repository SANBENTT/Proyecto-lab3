package com.example.lab3.ui.login;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.lab3.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginMainActivityViewModel extends AndroidViewModel {

    private Context context;
    public MutableLiveData<Boolean> mLogin = new MutableLiveData<>();
    public MutableLiveData<Boolean> mAbrirLlamada = new MutableLiveData<>();

    private SensorManager sensorManager;
    private Sensor accelerometer;
    private ShakeDetector shakeDetector;
    private boolean sensorRegistrado = false;

    public LoginMainActivityViewModel(@NonNull Application application) {
        super(application);
        context = getApplication();
        mAbrirLlamada.setValue(false);
    }

    public LiveData<Boolean> getLogin() { return mLogin; }
    public LiveData<Boolean> getAbrirLlamada() { return mAbrirLlamada; }

    public void Ingresar(String usuario, String pass) {
        if (usuario.isEmpty() || pass.isEmpty()) {
            Toast.makeText(context, "Debe ingresar usuario y contraseña", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            ApiClient.InmobiliariaServicios api = ApiClient.getApiInmobiliaria();
            Call<String> llamada = api.login(usuario, pass);

            llamada.enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    if (response.isSuccessful()) {
                        String token = response.body();
                        ApiClient.guardarToken(context, token);
                        mLogin.postValue(true);
                        Toast.makeText(context, "Bienvenido!", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(context, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    Toast.makeText(context, "Error en el servicio: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        } catch (Exception ex) {
            Toast.makeText(context, "Error: " + ex.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void configurarShakeDetector() {
        sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        shakeDetector = new ShakeDetector();
        shakeDetector.setOnShakeListener(new ShakeDetector.OnShakeListener() {
            @Override
            public void onShake() {
                mAbrirLlamada.postValue(true);
            }
        });
    }

    public void abrirAppLlamadas() {
        String numeroInmobiliaria = "2664256789";
        Intent intentLlamada = new Intent(Intent.ACTION_DIAL);
        intentLlamada.setData(Uri.parse("tel:" + numeroInmobiliaria));
        intentLlamada.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intentLlamada);

        mAbrirLlamada.postValue(false);
    }

    public void iniciarDeteccionShake() {
        configurarShakeDetector();
        sensorManager.registerListener(shakeDetector, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
        sensorRegistrado = true;
    }

    public void detenerDeteccionShake() {
        sensorManager.unregisterListener(shakeDetector);
        sensorRegistrado = false;
    }
}

