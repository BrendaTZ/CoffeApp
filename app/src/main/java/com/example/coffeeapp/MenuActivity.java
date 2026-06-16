package com.example.coffeeapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MenuActivity extends AppCompatActivity {

    CardView cardAmericano,
            cardCapuchino,
            cardLatte,
            cardFrappe,
            cardChocolate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        cardAmericano = findViewById(R.id.cardAmericano);
        cardCapuchino = findViewById(R.id.cardCapuchino);
        cardLatte = findViewById(R.id.cardLatte);
        cardFrappe = findViewById(R.id.cardFrappe);
        cardChocolate = findViewById(R.id.cardChocolate);

        cardAmericano.setOnClickListener(v -> {

            Intent intent =
                    new Intent(MenuActivity.this,
                            PedidoActivity.class);

            intent.putExtra("producto",
                    "Americano");

            startActivity(intent);
        });

        cardCapuchino.setOnClickListener(v -> {

            Intent intent =
                    new Intent(MenuActivity.this,
                            PedidoActivity.class);

            intent.putExtra("producto",
                    "Capuchino");

            startActivity(intent);
        });

        cardLatte.setOnClickListener(v -> {

            Intent intent =
                    new Intent(MenuActivity.this,
                            PedidoActivity.class);

            intent.putExtra("producto",
                    "Latte");

            startActivity(intent);
        });

        cardFrappe.setOnClickListener(v -> {

            Intent intent =
                    new Intent(MenuActivity.this,
                            PedidoActivity.class);

            intent.putExtra("producto",
                    "Frappé");

            startActivity(intent);
        });

        cardChocolate.setOnClickListener(v -> {

            Intent intent =
                    new Intent(MenuActivity.this,
                            PedidoActivity.class);

            intent.putExtra("producto",
                    "Chocolate");

            startActivity(intent);
        });
    }
}