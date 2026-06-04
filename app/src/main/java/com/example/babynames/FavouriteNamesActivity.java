package com.example.babynames;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FavouriteNamesActivity extends AppCompatActivity {

    private RecyclerView favRecyclerView;
    private FeedAdapter favAdapter;
    private List<FeedItem> favouriteList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favourite_names);

        // Header

        // RecyclerView
        favRecyclerView = findViewById(R.id.favRecyclerView);
        favRecyclerView.setLayoutManager(new LinearLayoutManager(this));


        favouriteList = new ArrayList<>();
        MyDatabaseManager dbManager = new MyDatabaseManager(this);

        Baby baby=dbManager.getOneBaby();
        List<FeedItem> favouriteList;
        favouriteList =dbManager.getAllFavourites();

        for (FeedItem item : favouriteList) {

                item.setFavourite(true);

            }

        // Reuse your existing FeedAdapter
        FeedAdapter favAdapter = new FeedAdapter(favouriteList, (name, isFav,action) -> {
            if (isFav) {

                dbManager.insertFavourite(name,action);
            } else {
                dbManager.deleteFavourite(name);
            }

            // 👉 custom code here, e.g., save/remove from database
        });


        favRecyclerView.setAdapter(favAdapter);
    }
}
