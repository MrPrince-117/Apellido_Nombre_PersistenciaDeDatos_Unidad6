package com.example.ticona_borja_persistenciadedatos_unidad6.Activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ticona_borja_persistenciadedatos_unidad6.R;
import com.example.ticona_borja_persistenciadedatos_unidad6.database.MealDatabaseHelper;

public class EditMealActivity extends AppCompatActivity {
    private EditText etTitle, etCategory, etDescription;
    private String originalTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_meal);

        //Vincula vistas
        etTitle = findViewById(R.id.etTitle);
        etCategory = findViewById(R.id.etCategory);
        etDescription = findViewById(R.id.etDescription);
        ImageView imageViewBack = findViewById(R.id.btBack);
        Button btnUpdate = findViewById(R.id.btnUpdate);

        //Obtener los datos del Intent
        if (getIntent() != null){
            originalTitle = getIntent().getStringExtra("Title");
            String category = getIntent().getStringExtra("Category");
            String description = getIntent().getStringExtra("Description");

            if (originalTitle != null) etTitle.setText(originalTitle);
            if (category != null) etCategory.setText(category);
            if (description != null) etDescription.setText(description);
        }

        //Accion actualizar
        btnUpdate.setOnClickListener(v ->{
            String newTitle = etTitle.getText().toString().trim();
            String newCategory = etCategory.getText().toString().trim();
            String newDescription = etDescription.getText().toString().trim();

            //Validacion simple
            if (TextUtils.isEmpty(newTitle) || TextUtils.isEmpty(newCategory) || TextUtils.isEmpty(newDescription)){
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            //Actualizar en BD
            try(MealDatabaseHelper db = new MealDatabaseHelper(this)){
                db.updateMeal(originalTitle, newTitle, newCategory, newDescription);
                Toast.makeText(this, "Meal actualizado", Toast.LENGTH_SHORT).show();
                finish(); //Volver a la pantalla anterior
            } catch (Exception e) {
                Toast.makeText(this, "Error al actualizar: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        //Accion volver
        imageViewBack.setOnClickListener(v ->{
            finish();
        });
    }
}
