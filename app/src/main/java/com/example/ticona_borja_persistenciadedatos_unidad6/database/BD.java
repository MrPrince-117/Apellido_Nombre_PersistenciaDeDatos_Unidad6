package com.example.ticona_borja_persistenciadedatos_unidad6.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class BD extends SQLiteOpenHelper {

    //Nombre de la base de daTOS
    private static final String NOMBRE_BD = "mealdb";
    private static final int VERSION = 1;

    //Nombre de tablas y columnas
    private static final String TABLA_MEALS = "meals";
    private static final String COLUMNA_ID = "id";
    private static final String COLUMNA_TITTLE = "title";
    private static final String COLUMNA_CATEGORY = "category";
    private static final String COLUMNA_DESCRIPTION = "description";


    public BD(Context context){
        super(context, "bd", null, 1);
    }

    //Sentencia sql1
    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLA_MEALS + "("
                + COLUMNA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMNA_TITTLE + " TEXT NOT NULL, "
                + COLUMNA_DESCRIPTION + " TEXT NOT NULL, "
                + COLUMNA_CATEGORY + " TEXT NOT NULL)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_MEALS);
        onCreate(db);
    }

    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_MEALS);
        onCreate(db);
    }

    //INSERTAR UN NUEVO MEAL
    public void addMeal(String title, String description, String category){
        SQLiteDatabase db = this.getWritableDatabase(); //Version escritura
        ContentValues values = new ContentValues();
        values.put(COLUMNA_TITTLE, title);
        values.put(COLUMNA_DESCRIPTION, description);
        values.put(COLUMNA_CATEGORY, category);

        db.insert(TABLA_MEALS, null, values);
        db.close();
    }

    //Devuelvo todos los meals, con el orden de texto: titulo - categoria - descripcion
    public List<String> getAllMeals(){
        List<String> mealList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();//BD

        Cursor cursor = db.rawQuery(
                "SELECT " + COLUMNA_TITTLE + ", " + COLUMNA_CATEGORY
                        + ", " + COLUMNA_DESCRIPTION +
                        " FROM " + TABLA_MEALS, null);

        if (cursor.moveToFirst()){
            do {
                String title = cursor.getString(0);
                String category = cursor.getString(1);
                String description = cursor.getString(2);

                mealList.add(title + " - " + category + " - " + description);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return mealList;
    }

    //Eliminar un meal por su titulo
    public void deleteMeal(String title){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLA_MEALS, COLUMNA_TITTLE + "=?", new String[]{title});
        db.close();
    }

    //Devuelve todas las meals que coincidan con un titulo en especifico
    public List<String> getAllMealsForTitle(String titleUser){
        List<String> mealList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();//BD en m,odo lectura

        Cursor cursor = db.query(TABLA_MEALS,
                new String[]{COLUMNA_TITTLE, COLUMNA_CATEGORY, COLUMNA_DESCRIPTION},
                COLUMNA_TITTLE + " = ?",
                new String[]{titleUser},
                null, null, null);

        if (cursor.moveToFirst()){
            do {
                String title = cursor.getString(0);
                String category = cursor.getString(1);
                String description = cursor.getString(2);

                mealList.add(title + " - " + category + " - " + description);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return mealList;

    }



}
