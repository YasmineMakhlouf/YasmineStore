package com.example.yasminestore;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LaptopDetails extends AppCompatActivity {
    ImageView image;
    TextView name, brand, description, price;
    RatingBar rating;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_laptop_details);

        Laptop laptop = (Laptop) getIntent().getSerializableExtra("laptop");

        image = (ImageView) findViewById(R.id.imageViewLarge);
        name = (TextView) findViewById(R.id.name);
        brand = (TextView) findViewById(R.id.brand);
        description = (TextView) findViewById(R.id.description);
        price = (TextView) findViewById(R.id.price);
        rating = (RatingBar) findViewById(R.id.ratingBar);

        image.setImageResource(laptop.getImageResId());
        name.setText(laptop.getName());
        brand.setText(laptop.getBrand());
        description.setText(laptop.getDescription());
        price.setText("$" + laptop.getPrice());
        rating.setRating(laptop.getRating());
    }
}
