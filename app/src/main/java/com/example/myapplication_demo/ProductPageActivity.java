package com.example.myapplication_demo;

import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import android.os.Bundle;

public class ProductPageActivity extends AppCompatActivity {
    private TextView textViewProductName, textViewProductPrice;
    private Button buttonAddToCart, buttonPlaceholder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_page);

        textViewProductName = findViewById(R.id.textViewProductName);
        textViewProductPrice = findViewById(R.id.textViewProductPrice);
        buttonAddToCart = findViewById(R .id.buttonAddToCart);
        buttonPlaceholder = findViewById(R.id.buttonPlaceholder);

        // Set product details
        textViewProductName.setText("Sample Product");
        textViewProductPrice.setText("Price: $19.99");

        buttonAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Logic to add the product to the cart
                Toast.makeText(ProductPageActivity.this, "Product added to cart", Toast.LENGTH_SHORT).show();
            }
        });

        buttonPlaceholder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Placeholder button action
                Toast.makeText(ProductPageActivity.this, "Placeholder button clicked", Toast.LENGTH_SHORT).show();
            }
        });
    }
}