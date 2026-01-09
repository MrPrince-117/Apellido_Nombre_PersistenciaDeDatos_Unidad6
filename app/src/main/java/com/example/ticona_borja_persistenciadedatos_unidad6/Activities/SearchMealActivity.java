package com.example.ticona_borja_persistenciadedatos_unidad6.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ticona_borja_persistenciadedatos_unidad6.R;
import com.example.ticona_borja_persistenciadedatos_unidad6.adapter.MealAdapter;
import com.example.ticona_borja_persistenciadedatos_unidad6.database.MealDatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class SearchMealActivity extends AppCompatActivity {

    private MealAdapter adapter;
    private final List<String> data = new ArrayList<>();
    private EditText etTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_by_title);

        //Vistas
        ImageView imageViewBack = findViewById(R.id.btBack);
        Button btSearch = findViewById(R.id.btSearch);
        Button btSeeDetails = findViewById(R.id.btSeeDetails);
        ListView listView = findViewById(R.id.listViewMealForTitle);
        etTitle = findViewById(R.id.etTitle);

        imageViewBack.setOnClickListener(v ->{finish();});

        //Adaptador inicial vacio
        adapter = new MealAdapter(this, data);
        listView.setAdapter(adapter);

        //Accion BUISCAR: consulta por titulo
        btSearch.setOnClickListener(v -> {
            String titleQuery = etTitle.getText().toString().trim();
            if (titleQuery.isEmpty()){
                Toast.makeText(this, "Introduce un titulo para buscar", Toast.LENGTH_SHORT).show();
                return;
            }
            try (MealDatabaseHelper db = new MealDatabaseHelper(this)){
                data.clear();
                data.addAll(db.getAllMealsForTitle(titleQuery));
            }
            adapter.clearSelection();
            adapter.notifyDataSetChanged();

            if (data.isEmpty()){
               Toast.makeText(this, "No se encontraron resultados", Toast.LENGTH_SHORT).show();
            }
        });

        //Accion VER DETALLES: abre DetailsActivity con los datos del item seleccionado
        btSeeDetails.setOnClickListener(v -> {
            String selected = adapter.getSelectedMeal();
            if (selected == null ){
                Toast.makeText(this, "Selecciona una meal", Toast.LENGTH_SHORT).show();
                return;
            }
            String[] parts = selected.split(" - ");
            String title = parts.length > 0 ? parts[0].trim() : "";
            String category = parts.length > 1 ? parts[1].trim() : "";
            String description = parts.length > 2 ? parts[2].trim() : "";

            Intent i = new Intent(this, DetailsActivity.class);
            i.putExtra("Title", title);
            i.putExtra("Category", category);
            i.putExtra("Description", description);
            startActivity(i);
        });



    }
}
