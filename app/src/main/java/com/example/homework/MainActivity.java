package com.example.homework;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private CoffeeAdapter adapter;
    private List<Coffee> coffeeList;

    private final ActivityResultLauncher<Intent> editItemLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Coffee updatedCoffee = (Coffee) result.getData().getSerializableExtra("updatedCoffee");
                    int position = result.getData().getIntExtra("position", -1);
                    if (position != -1) {
                        coffeeList.set(position, updatedCoffee);
                        adapter.notifyDataSetChanged();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.list);
        ItemsMockup itemsMockup = new ItemsMockup();
        coffeeList = itemsMockup.getItems();
        adapter = new CoffeeAdapter(this, coffeeList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(MainActivity.this, EditItemActivity.class);
            intent.putExtra("coffee", coffeeList.get(position));
            intent.putExtra("position", position);
            editItemLauncher.launch(intent);
        });
    }
}
