package com.example.aplicacion_crud;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aplicacion_crud.data.ApiClient;
import com.example.aplicacion_crud.data.ApiService;
import com.example.aplicacion_crud.data.Contact;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Modificar extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_modificar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btnVolver).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        findViewById(R.id.btnModificar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText etId = findViewById(R.id.etIdModificar);
                EditText etNombre = findViewById(R.id.etNombreModificar);
                EditText etTelefono = findViewById(R.id.etTelefonoModificar);

                String id = etId.getText().toString().trim();
                String nombre = etNombre.getText().toString().trim();
                String telefono = etTelefono.getText().toString().trim();

                if (id.isEmpty()) {
                    Toast.makeText(Modificar.this, "Falta ID", Toast.LENGTH_SHORT).show();
                    return;
                }

                Contact contact = new Contact(null, nombre, telefono);
                ApiService api = ApiClient.getInstance();
                api.updateContact(id, contact).enqueue(new Callback<Contact>() {
                    @Override
                    public void onResponse(Call<Contact> call, Response<Contact> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(Modificar.this, "Actualizado", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(Modificar.this, "Error", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<Contact> call, Throwable t) {
                        Toast.makeText(Modificar.this, "Sin conexion", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}