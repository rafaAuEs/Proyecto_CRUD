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

public class CrearActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_crear);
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

        findViewById(R.id.btnGuardar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText etId = findViewById(R.id.etId);
                EditText etNombre = findViewById(R.id.etNombre);
                EditText etTelefono = findViewById(R.id.etTelefono);

                String id = etId.getText().toString().trim();
                String nombre = etNombre.getText().toString().trim();
                String telefono = etTelefono.getText().toString().trim();

                if (nombre.isEmpty() || telefono.isEmpty()) {
                    Toast.makeText(CrearActivity.this, "Faltan datos", Toast.LENGTH_SHORT).show();
                    return;
                }

                Contact contact = new Contact(id.isEmpty() ? null : id, nombre, telefono);
                ApiService api = ApiClient.getInstance();
                api.createContact(contact).enqueue(new Callback<Contact>() {
                    @Override
                    public void onResponse(Call<Contact> call, Response<Contact> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(CrearActivity.this, "OK", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(CrearActivity.this, "Error", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<Contact> call, Throwable t) {
                        Toast.makeText(CrearActivity.this, "Sin conexion", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}