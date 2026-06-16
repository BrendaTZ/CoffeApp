package com.example.coffeeapp;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper  {

    public static final String DBNAME = "cafeteria.db";
    public DBHelper (@Nullable Context context){
        super(context, DBNAME, null, 1);
    }
    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE pedidos(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT,"+
                "producto TEXT)");
    }
    @Override
    public void  onUpgrade (SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS pedidos");
    }
    public Cursor obtenerPedidos(){
        SQLiteDatabase db = this.getReadableDatabase();
        return  db.rawQuery("SELECT * FROM  pedidos", null);
    }
}
