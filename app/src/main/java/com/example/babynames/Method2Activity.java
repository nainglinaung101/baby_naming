package com.example.babynames; // change package to yours

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Method2Activity extends AppCompatActivity {

    private RecyclerView recyclerView2;
    private String selectedName2 = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_method2);

        recyclerView2 = findViewById(R.id.recyclerView2);
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        calculation cal=new calculation();

        MyDatabaseManager dbManager = new MyDatabaseManager(this);
        Baby baby=dbManager.getOneBaby();
        List<FeedItem> feedList2=new ArrayList<>();
        List<FeedItem> temp;
        String [] des=cal.calculate2(baby.getDay());
        if(Objects.equals(baby.getGender(), "Male"))
            temp = dbManager.getMale(des);
        else
            temp = dbManager.getFemale(des);
        for (int i = 0; i < temp.size(); i++) {
            if (!dbManager.isInFav(temp.get(i).getName()))
                feedList2.add(temp.get(i));
        }
        // Example data (different from method1)

        FeedAdapter adapter = new FeedAdapter(feedList2, (name, isFav,action) -> {
            if (isFav) {

                dbManager.insertFavourite(name,"အင်္ဂဝိဇ္ဇာ");
            } else {
                dbManager.deleteFavourite(name);
            }


            // 👉 custom code here, e.g., save/remove from database
        });

        recyclerView2.setAdapter(adapter);
    }

}
