package com.example.lab3.ui.logout;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.lab3.request.ApiClient;
import com.example.lab3.ui.login.LoginMainActivity;

public class SlideshowViewModel extends AndroidViewModel {

    public SlideshowViewModel(@NonNull Application application) {
        super(application);
    }

    public void cerrarSesion() {
        // Limpiar el token almacenado
        Context context = getApplication().getApplicationContext();
        ApiClient.guardarToken(context, "");

        // Redirigir a MainActivity (login) y cerrar la app
        Intent intent = new Intent(context, LoginMainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        context.startActivity(intent);

        // Finalizar la actividad actual si es posible
        Toast.makeText(context, "Sesión cerrada", Toast.LENGTH_SHORT).show();
    }

    public void cancelarCierreSesion() {
        // Aquí puedes agregar lógica si necesitas hacer algo al cancelar
        // Por ahora solo mostramos un mensaje opcional
        Toast.makeText(getApplication(), "Cierre de sesión cancelado", Toast.LENGTH_SHORT).show();
    }
}