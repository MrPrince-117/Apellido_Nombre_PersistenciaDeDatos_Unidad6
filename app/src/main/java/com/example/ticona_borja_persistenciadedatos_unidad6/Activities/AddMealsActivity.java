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

public class AddMealsActivity extends AppCompatActivity {
    private EditText etTitle, etCategory, etDescription;



    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_meals);

        //Vincula vistas
        etTitle = findViewById(R.id.etTitle);
        etCategory = findViewById(R.id.etCategory);
        etDescription = findViewById(R.id.etDescription);
        ImageView imageViewBack = findViewById(R.id.btBack);
        Button btnSave = findViewById(R.id.btnSave);






        //Accion guardar
        btnSave.setOnClickListener(v ->{
            String title = etTitle.getText().toString().trim();

            String category = etCategory.getText().toString().trim();
            String description = etDescription.getText().toString().trim();

            //Validacion simples
            if (TextUtils.isEmpty(title) || TextUtils.isEmpty(category) || TextUtils.isEmpty(description)){
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            //Insetra en bd
            try(MealDatabaseHelper db = new MealDatabaseHelper(this)){
                db.addMeal(title, description, category);//Inseryta
                Toast.makeText(this, "Meal guardado", Toast.LENGTH_SHORT).show();
            }

            //Limpia los campos
            etTitle.setText(""); etCategory.setText(""); etDescription.setText("");
        });

        //Accion volver
        imageViewBack.setOnClickListener(v ->{
            finish();
        });



    }
}
