package com.example.homework;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class EditItemActivity extends AppCompatActivity {

    private EditText editName;
    private EditText editDescription;
    private EditText editPrice;

    private Button saveButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_item);

        editName = findViewById(R.id.edit_name);
        editDescription = findViewById(R.id.edit_description);
        editPrice = findViewById(R.id.edit_price);
        saveButton = findViewById(R.id.button_save);

        Coffee coffee = (Coffee) getIntent().getSerializableExtra("coffee");

        if (coffee != null) {
            editName.setText(coffee.getName());
            editDescription.setText(coffee.getIngredients());
            editPrice.setText(String.valueOf(coffee.getPrice()));
        }

        saveButton.setOnClickListener(v -> {
            String name = editName.getText().toString();
            String description = editDescription.getText().toString();
            int price = Integer.parseInt(editPrice.getText().toString());
            int imageId = coffee != null ? coffee.getImageId() : R.drawable.espresso; // Default image

            Coffee updatedCoffee = new Coffee(name, description, price, imageId);

            Intent resultIntent = new Intent();
            resultIntent.putExtra("updatedCoffee", updatedCoffee);
            resultIntent.putExtra("position", getIntent().getIntExtra("position", -1));
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}
