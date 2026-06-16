package com.example.coffeeapp;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
public class VerPedidosActivity extends AppCompatActivity{
    TextView txtPedidos;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_pedidos);

        txtPedidos = findViewById(R.id.txtPedidos);

        dbHelper = new DBHelper(this);

        mostrarPedidos();
    }
    private void mostrarPedidos() {

        Cursor cursor = dbHelper.obtenerPedidos();

        StringBuilder datos = new StringBuilder();

        while (cursor.moveToNext()) {

            datos.append("ID: ")
                    .append(cursor.getInt(0))
                    .append("\n");

            datos.append("Cliente: ")
                    .append(cursor.getString(1))
                    .append("\n");

            datos.append("Producto: ")
                    .append(cursor.getString(2))
                    .append("\n\n");
        }

        txtPedidos.setText(datos.toString());
    }
}

