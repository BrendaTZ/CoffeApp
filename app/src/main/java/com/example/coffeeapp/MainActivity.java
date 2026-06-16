package com.example.coffeeapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    Button btnMenu, btnPedidos, btnVerPedidos;
    TextView txtConexion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //Coneccion del boton
        btnMenu = findViewById(R.id.btnMenu);
        btnPedidos = findViewById(R.id.btnPedidos);
        btnVerPedidos = findViewById(R.id.btnVerPedidos);
        txtConexion = findViewById(R.id.txtConexion);

        verificarInternet();

        btnMenu.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    MenuActivity.class);
            startActivity(intent);
        });

        btnPedidos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    PedidoActivity.class);
            startActivity(intent);
        });

        btnVerPedidos.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, VerPedidosActivity.class);
            startActivity(intent);
        });

    }
    private void verificarInternet(){
        String url = "https://jsonplaceholder.typicode.com/posts/1";
        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest request = new StringRequest(
                Request.Method.GET,url,
                response -> {
            txtConexion.setText("Conexión exitosa");
                },
                error -> {
                    txtConexion.setText("Sin conexión");
                });
        queue.add(request);
    }

}
