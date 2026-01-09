package com.example.ticona_borja_persistenciadedatos_unidad6.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ticona_borja_persistenciadedatos_unidad6.R;

public class DetailsActivity  extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        ImageView imageViewBack = findViewById(R.id.btBack);
        imageViewBack.setOnClickListener(v ->{
            finish();
        });

        Intent intent = getIntent();
        String title = intent.getStringExtra("Title");
        String category = intent.getStringExtra("Category");
        String description = intent.getStringExtra("Description");

        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvCategory = findViewById(R.id.tvCategory);
        TextView tvDescription = findViewById(R.id.tvDescription);

        tvTitle.setText(title);
        tvCategory.setText(category);
        tvDescription.setText(description);

    }
}
