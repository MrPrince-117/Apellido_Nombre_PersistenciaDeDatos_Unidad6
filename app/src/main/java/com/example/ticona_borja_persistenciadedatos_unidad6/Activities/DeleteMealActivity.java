package com.example.ticona_borja_persistenciadedatos_unidad6.Activities;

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

public class DeleteMealActivity extends AppCompatActivity {

    private MealAdapter adapter; //Adaptador de la lista
    private final List<String> data = new ArrayList<>(); //Lista de datos

    protected void onCreate(@Nullable Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_meal);

        ImageView imageViewBack = findViewById(R.id.btBack); //Flecha atras
        ListView listView = findViewById(R.id.listViewMealsDelete); //Lista de meals
        Button btDelete = findViewById(R.id.btDelete);//bt borrar

        imageViewBack.setOnClickListener(v ->{
            finish();//Cierra la actividad
        });

        //Carga inicial de datos desde BD
        loadData();

        //Crea el adaptador con la lista actual
        adapter = new MealAdapter(this, data);
        listView.setAdapter( adapter);

        btDelete.setOnClickListener(v ->{
            String selected = adapter.getSelectedMeal();
            if (selected == null){
                Toast.makeText(this, "Selecciona una meal", Toast.LENGTH_SHORT).show();
                return;
            }
            //selected = "title - description - category" -> extrae el titulo
            String title = selected.split(" - ")[0].trim();

            MealDatabaseHelper db = new MealDatabaseHelper(this);
            db.deleteMeal(title);//Elimina el meal por titulo
            Toast.makeText(this, "Meal eliminado", Toast.LENGTH_SHORT).show();

            //Recarga la lista
            loadData();
            adapter.clearSelection();//Limpia seleccion
            adapter.notifyDataSetChanged();//Refresca la vista
        });

    }


    private void loadData(){
        try (MealDatabaseHelper db = new MealDatabaseHelper(this)){
            data.clear();
            data.addAll(db.getAllMeals());//Vuelve a traer los datos
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
