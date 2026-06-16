package com.example.coffeeapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class PedidoActivity extends AppCompatActivity {

    EditText txtNombre;
    Spinner spinnerProductos;
    Button btnGuardar;

    DBHelper dbHelper;

    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pedido);

        txtNombre = findViewById(R.id.txtNombre);
        spinnerProductos =
                findViewById(R.id.spinnerProductos);
        btnGuardar =
                findViewById(R.id.btnGuardar);

        dbHelper = new DBHelper(this);

        String[] productos = {
                "Americano",
                "Capuchino",
                "Latte",
                "Frappé",
                "Chocolate"
        };

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                productos
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerProductos.setAdapter(adapter);

        // Recibir producto desde MenuActivity

        String productoSeleccionado =
                getIntent().getStringExtra("producto");

        if (productoSeleccionado != null) {

            int posicion =
                    adapter.getPosition(
                            productoSeleccionado
                    );

            spinnerProductos.setSelection(posicion);
        }

        btnGuardar.setOnClickListener(
                v -> guardarPedido()
        );
    }

    private void guardarPedido() {

        String nombre =
                txtNombre.getText().toString().trim();

        if (nombre.isEmpty()) {

            Toast.makeText(
                    this,
                    "Ingrese su nombre",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        SQLiteDatabase db =
                dbHelper.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put(
                "nombre",
                nombre
        );

        values.put(
                "producto",
                spinnerProductos
                        .getSelectedItem()
                        .toString()
        );

        long resultado =
                db.insert(
                        "pedidos",
                        null,
                        values
                );

        if (resultado != -1) {

            Toast.makeText(
                    this,
                    "☕ Pedido Guardado",
                    Toast.LENGTH_SHORT
            ).show();

            txtNombre.setText("");

            spinnerProductos.setSelection(0);

        } else {

            Toast.makeText(
                    this,
                    "Error al guardar pedido",
                    Toast.LENGTH_SHORT
            ).show();
        }

        db.close();
    }
}
