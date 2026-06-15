package com.buga.appauth0;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.auth0.android.Auth0;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.callback.Callback;
import com.auth0.android.provider.WebAuthProvider;

public class HomeActivity extends AppCompatActivity {

    private Auth0 auth0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        auth0 = new Auth0(this);

        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> cerrarSesionConAuth0());
    }

    private void cerrarSesionConAuth0() {
        WebAuthProvider.logout(auth0)
                .withScheme("demo")
                .start(this, new Callback<>() {
                    @Override
                    public void onSuccess(@NonNull Void unused) {
                        Toast.makeText(
                                HomeActivity.this,
                                "Sesión cerrada correctamente",
                                Toast.LENGTH_SHORT
                        ).show();

                        Intent intent = new Intent(HomeActivity.this, MainActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    }

                    @Override
                    public void onFailure(@NonNull AuthenticationException error) {
                        Toast.makeText(
                                HomeActivity.this,
                                "Error al cerrar sesión: " + error.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}
