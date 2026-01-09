package com.example.ticona_borja_persistenciadedatos_unidad6.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ticona_borja_persistenciadedatos_unidad6.R;
import com.example.ticona_borja_persistenciadedatos_unidad6.adapter.MealAdapter;
import com.example.ticona_borja_persistenciadedatos_unidad6.database.MealDatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class ListMealActivity extends AppCompatActivity {

    private MealAdapter adapter;
    private final List<String> data = new ArrayList<>();

    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_meals);

        ImageView imageViewBack = findViewById(R.id.btBack);//Back
        ListView listView = findViewById(R.id.listViewMeals);//Lista
        Button btnDetails = findViewById(R.id.btnDetails);//Detalles

        imageViewBack.setOnClickListener(v ->{finish();});//Cierra la actividad

        //Carga inicial de datos desde BD
        try (MealDatabaseHelper db = new MealDatabaseHelper(this)){
            data.addAll(db.getAllMeals());
        }

        //Crea adaptador y los asigna
        adapter = new MealAdapter(this, data);
        listView.setAdapter(adapter);

        //Boton detalles : abre DetailsActivity con los datos del item seleccionado
        btnDetails.setOnClickListener(v -> {
            String selected = adapter.getSelectedMeal();
            if (selected == null ){
                Toast.makeText(this, "Selecciona una meal", Toast.LENGTH_SHORT).show();
                return;
            }
            String[] parts = selected.split(" - ");
            String title = parts.length > 0 ? parts[0].trim() : "";
            String category = parts.length > 1 ? parts[1].trim() : "";
            String description = parts.length > 2 ? parts[2].trim() : "";

            Intent intent = new Intent(this, DetailsActivity.class);
            intent.putExtra("Title", title);
            intent.putExtra("Category", category);
            intent.putExtra("Description", description);
            startActivity(intent);

        });
    }
}
