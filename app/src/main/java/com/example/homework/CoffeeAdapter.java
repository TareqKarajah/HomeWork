package com.example.homework;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class CoffeeAdapter extends ArrayAdapter<Coffee> {

    public CoffeeAdapter(Context context, List<Coffee> coffees) {
        super(context, 0, coffees);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item, parent, false);
        }

        Coffee coffee = getItem(position);

        ImageView imageView = convertView.findViewById(R.id.image);
        TextView titleView = convertView.findViewById(R.id.title);
        TextView descriptionView = convertView.findViewById(R.id.description);
        TextView priceView = convertView.findViewById(R.id.price);

        imageView.setImageResource(coffee.getImageId());
        titleView.setText(coffee.getName());
        descriptionView.setText(coffee.getIngredients());
        priceView.setText(String.valueOf(coffee.getPrice()) + "$");

        return convertView;
    }
}
