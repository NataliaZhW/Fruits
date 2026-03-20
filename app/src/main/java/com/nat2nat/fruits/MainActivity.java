package com.nat2nat.fruits;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    private ListView listViewFruits;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewFruits = findViewById(R.id.listViewFruits);

        String[] fruitsArray = {
                "Яблоко",
                "Банан",
                "Апельсин",
                "Груша",
                "Виноград",
                "Киви",
                "Ананас",
                "Манго",
                "Персик",
                "Клубника",
                "Арбуз",
                "Лимон"
        };

        ArrayList<String> fruitsList = new ArrayList<>(Arrays.asList(fruitsArray));

        adapter = new ArrayAdapter<>( this, android.R.layout.simple_list_item_1, fruitsList);

        listViewFruits.setAdapter(adapter);

        listViewFruits.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedFruit = adapter.getItem(position);
                Toast.makeText(MainActivity.this,
                        "Вы выбрали: " + selectedFruit,
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}