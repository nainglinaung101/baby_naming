package com.example.babynames; // change package to yours

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Method1Activity extends AppCompatActivity {

    private RecyclerView recyclerView;
    TextView headerText ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_method1);


        recyclerView = findViewById(R.id.recyclerView);
        headerText = findViewById(R.id.headerText);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
calculation cal=new calculation();

        MyDatabaseManager dbManager = new MyDatabaseManager(this);
        Baby baby=dbManager.getOneBaby();
        List<FeedItem> temp;
        List<FeedItem> feedList = new ArrayList<>();
        String str="မဟာဘုတ်("+baby.getInfo()+")";

        headerText.setText(str);
        String [] des=cal.calculate(baby.getYear(),baby.getDay());
        if(Objects.equals(baby.getGender(), "Male"))
           temp = dbManager.getMale(des);
        else
         temp = dbManager.getFemale(des);
        for (int i = 0; i < temp.size(); i++) {
            if (!dbManager.isInFav(temp.get(i).getName()))
                feedList.add(temp.get(i));
        }

        FeedAdapter adapter = new FeedAdapter(feedList, (name, isFav,action) -> {
            if (isFav) {

                dbManager.insertFavourite(name,"မဟာဘုတ်");
            } else {
                dbManager.deleteFavourite(name);
            }

            // 👉 custom code here, e.g., save/remove from database
        });


        recyclerView.setAdapter(adapter);
    }
}
