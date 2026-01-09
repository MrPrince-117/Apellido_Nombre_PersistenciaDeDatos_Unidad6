package com.example.ticona_borja_persistenciadedatos_unidad6.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.ticona_borja_persistenciadedatos_unidad6.R;

import java.util.List;

public class MealAdapter extends ArrayAdapter<String> {

    private final Context context;
    private final List<String> mealList;
    private int selectedPosition = -1;

    //Constructor
    public MealAdapter(Context context, List<String> mealList) {
        super(context, 0, mealList);
        this.context = context;
        this.mealList = mealList;
    }

    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        if (convertView == null){
            convertView = LayoutInflater.from(context).
                    inflate(R.layout.item_meal, parent, false);
        }

        //Referencias a los elelementos del loytaut
        TextView tvTitle = convertView.findViewById(R.id.tvTitle);
        TextView tvCategory = convertView.findViewById(R.id.tvDescription);
        RadioButton radioButton = convertView.findViewById(R.id.radioButton);

        //Obtener el elemento de la lista en la posición actual
        String mealItem = getItem(position);

        //Separar el texto por - para obtener titulo, categoria y descripcion
        //"Paella - Arroz - Mediterranea" ---> ["Paella", "Arroz", "Mediterranea"]
        String[] parts = mealItem.split(" - ");
        //Asignar valores a nuestro TextView
        tvTitle.setText(parts.length > 0 ? parts[0] : "Sin título");
        tvCategory.setText(parts.length > 2 ? parts[2] : "Sin categoría");


        //Marcar el RadioButton si corresponde a la posición seleccionada
        radioButton.setChecked(position == selectedPosition);
        //Listener para que solo se marque un RadioButton
        radioButton.setOnClickListener(v -> {
            selectedPosition = position;
            notifyDataSetChanged();
        });

        return convertView;
    }

    public String getSelectedMeal() {
        return selectedPosition != -1 ? getItem(selectedPosition) : null;
    }

    public void clearSelection() {
        selectedPosition = -1;
        notifyDataSetChanged();
    }

}
