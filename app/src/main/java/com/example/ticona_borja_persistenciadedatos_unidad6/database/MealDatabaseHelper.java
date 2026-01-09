package com.example.ticona_borja_persistenciadedatos_unidad6.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class MealDatabaseHelper extends SQLiteOpenHelper {

    //Nombre y version de la base de datos
    private static final String DATABASE_NAME = "mealDB";
    private static final int DATABASE_VERSION = 1;


    //Nombre de la tabla y columnas
    private static final String TABLE_MEALS = "meals";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_TITTLE = "title";
    private static final String COLUMN_CATEGORY = "category";
    private static final String COLUMN_DESCRIPTION = "description";

    public MealDatabaseHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEALS);
        onCreate(db);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        //SQL para crear tabla meal
        String CREATE_TABLE = "CREATE TABLE " + TABLE_MEALS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_TITTLE + " TEXT NOT NULL, "
                + COLUMN_DESCRIPTION + " TEXT NOT NULL, "
                + COLUMN_CATEGORY + " TEXT NOT NULL)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEALS);
        onCreate(db);
    }

    // ----INSERT----
    //aGREGAR UN NUEVO MEAL
    public void addMeal(String title, String description, String catergory) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        //Asignar valores a las columnas correspondientes
        values.put(COLUMN_TITTLE, title);
        values.put(COLUMN_CATEGORY, catergory);
        values.put(COLUMN_DESCRIPTION, description);

        db.insert(TABLE_MEALS, null, values);
        db.close();
    }

    //----SELECT----
    //Obtener todos los meals
    public List<String> getAllMeals(){
        List<String> mealList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();//aCCEDER BASE DE DATOS

        //Traer 3 columnas
        Cursor cursor = db.rawQuery(
                "SELECT " + COLUMN_TITTLE + ", " + COLUMN_CATEGORY
                        + ", " + COLUMN_DESCRIPTION +
                        " FROM " + TABLE_MEALS, null);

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

    //----DELETE----
    //Eliminar un meal por su ID o titulo
    public void deleteMeal(String title){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_MEALS, COLUMN_TITTLE + "=?", new String[]{title});
        db.close();
    }


    //----SELECT con filtro----
    //Devuelve todas las meals que coincidan con un titulo en especifico
    public List<String> getAllMealsForTitle(String titleUser){
        List<String> mealList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        //Consulta con clausula WHERE
        Cursor cursor = db.query(TABLE_MEALS,
                new String[]{COLUMN_TITTLE, COLUMN_CATEGORY, COLUMN_DESCRIPTION},
                COLUMN_TITTLE + " = ?",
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

    //----UPDATE----
    //Actualizar un meal existente
    public void updateMeal(String oldTitle, String newTitle, String newCategory, String newDescription){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITTLE, newTitle);
        values.put(COLUMN_CATEGORY, newCategory);
        values.put(COLUMN_DESCRIPTION, newDescription);

        db.update(TABLE_MEALS, values, COLUMN_TITTLE + " = ?", new String[]{oldTitle});
        db.close();
    }
}
