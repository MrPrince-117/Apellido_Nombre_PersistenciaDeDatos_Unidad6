package com.example.ticona_borja_persistenciadedatos_unidad6.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ticona_borja_persistenciadedatos_unidad6.R;
import com.example.ticona_borja_persistenciadedatos_unidad6.adapter.MealAdapter;
import com.example.ticona_borja_persistenciadedatos_unidad6.database.MealDatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class UpdateMealActivity extends AppCompatActivity {

    private MealAdapter adapter;
    private final List<String> data = new ArrayList<>();

    protected void onCreate(@Nullable Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_meal);

        ImageView imageViewBack = findViewById(R.id.btBack);
        ListView listView = findViewById(R.id.listViewMealsUpdate);
        Button btModify = findViewById(R.id.btModify);

        imageViewBack.setOnClickListener(v ->{
            finish();
        });

        //Carga inicial de datos desde BD
        loadData();

        //Crea el adaptador con la lista actual
        adapter = new MealAdapter(this, data);
        listView.setAdapter(adapter);

        btModify.setOnClickListener(v ->{
            String selected = adapter.getSelectedMeal();
            if (selected == null){
                Toast.makeText(this, "Selecciona una meal", Toast.LENGTH_SHORT).show();
                return;
            }
            //selected = "title - category - description" -> extrae los datos
            String[] parts = selected.split(" - ");
            String title = parts.length > 0 ? parts[0].trim() : "";
            String category = parts.length > 1 ? parts[1].trim() : "";
            String description = parts.length > 2 ? parts[2].trim() : "";

            //Navegar a la pantalla de edición
            Intent intent = new Intent(this, EditMealActivity.class);
            intent.putExtra("Title", title);
            intent.putExtra("Category", category);
            intent.putExtra("Description", description);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        //Recargar datos cuando volvemos de la pantalla de edición
        loadData();
        if (adapter != null) {
            adapter.clearSelection();
            adapter.notifyDataSetChanged();
        }
    }

    private void loadData(){
        try (MealDatabaseHelper db = new MealDatabaseHelper(this)){
            data.clear();
            data.addAll(db.getAllMeals());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
