package com.example.babynames;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    MyDatabaseManager dbManager = new MyDatabaseManager(this);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Baby Data Input
        findViewById(R.id.card_baby_data).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, BabyDataInputActivity.class))
        );

        // Method 1
        findViewById(R.id.card_method1).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Method1Activity.class))
        );

        // Method 2
        findViewById(R.id.card_method2).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Method2Activity.class))
        );

        // Check Name
        findViewById(R.id.card_check_name).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CheckNameActivity.class))
        );

        // Favourite Names
        findViewById(R.id.card_favourite).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, FavouriteNamesActivity.class))
        );

        // About Us
        findViewById(R.id.card_about_us).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, InfoActivity.class))
        );
    }
}
