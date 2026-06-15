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
import com.auth0.android.result.Credentials;

public class MainActivity extends AppCompatActivity {

    private Auth0 auth0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        auth0 = new Auth0(this);

        Button btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(v -> iniciarSesionConAuth0());
    }

    private void iniciarSesionConAuth0() {
        WebAuthProvider.login(auth0)
                .withScheme("demo")
                .start(this, new Callback<>() {
                    @Override
                    public void onSuccess(@NonNull Credentials credentials) {
                        Toast.makeText(
                                MainActivity.this,
                                "¡Login exitoso con Auth0!",
                                Toast.LENGTH_SHORT
                        ).show();

                        Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                        intent.putExtra("access_token", credentials.getAccessToken());
                        startActivity(intent);
                        finish();
                    }

                    @Override
                    public void onFailure(@NonNull AuthenticationException error) {
                        Toast.makeText(
                                MainActivity.this,
                                "Error al iniciar sesión: " + error.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}
