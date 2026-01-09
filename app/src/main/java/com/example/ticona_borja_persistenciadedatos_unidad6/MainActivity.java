package com.example.ticona_borja_persistenciadedatos_unidad6;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.ticona_borja_persistenciadedatos_unidad6.Activities.AddMealsActivity;
import com.example.ticona_borja_persistenciadedatos_unidad6.Activities.DeleteMealActivity;
import com.example.ticona_borja_persistenciadedatos_unidad6.Activities.ListMealActivity;
import com.example.ticona_borja_persistenciadedatos_unidad6.Activities.SearchMealActivity;
import com.example.ticona_borja_persistenciadedatos_unidad6.Activities.UpdateMealActivity;


public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Boton agregar Meal
        Button btAddMeal = findViewById(R.id.btAddmeals);
        btAddMeal.setOnClickListener(v -> {
            Intent intentStart = new Intent(MainActivity.this, AddMealsActivity.class);
            intentStart.putExtra("Title", "Paella Valenciana");
            intentStart.putExtra("Category", "Comida Española");
            intentStart.putExtra("Description", "Arroz tradicional español");
            startActivity(intentStart);
        });

        //Boton 2
        Button btDeleteMeal = findViewById(R.id.btDeletemeals);
        btDeleteMeal.setOnClickListener(v ->{
            startActivity(new Intent(this, DeleteMealActivity.class));
        });

        //Boton 3
        Button btListMeal = findViewById(R.id.btListallmeals);
        btListMeal.setOnClickListener(v ->{
            startActivity(new Intent(this, ListMealActivity.class));
        });

        //Boton 4
        Button btSearchMeal = findViewById(R.id.btListmealsbytitle);
        btSearchMeal.setOnClickListener(v ->{
            startActivity(new Intent(this, SearchMealActivity.class));
        });

        //Boton 5 - Modificar comida
        Button btUpdateMeal = findViewById(R.id.btUpdatemeals);
        btUpdateMeal.setOnClickListener(v ->{
            startActivity(new Intent(this, UpdateMealActivity.class));
        });
    }



}