package com.example.babynames;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class CheckNameActivity extends AppCompatActivity {

    EditText inputOne, inputTwo;
    TextView outputMethod1, outputMethod2;
    Button btnCheck;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check_name);

        inputOne = findViewById(R.id.inputOne);
        inputTwo = findViewById(R.id.inputTwo);
        outputMethod1 = findViewById(R.id.outputMethod1);
        outputMethod2 = findViewById(R.id.outputMethod2);
        btnCheck = findViewById(R.id.btnCheck);
        MyDatabaseManager db=new MyDatabaseManager(this);
        calculation cal=new calculation();

        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name1 = inputOne.getText().toString().trim();
                String name2 = inputTwo.getText().toString().trim();
                String [] zero={"တ","ထ","ဌ","ဒ","ဓ","န","ဏ"};
                String [] one={"အ","ဦ","ဧ","ဩ","ဥ"};
                String [] two={"က","ခ","ဂ","ဃ","င"};
                String [] three={"ဆ","စ","ဇ","ဈ","ည","ဉ"};
                String [] four={"ရ","ယ","လ","ဝ"};
                String [] five={"ပ","ဖ","ဗ","ဘ","မ"};
                String [] six={"ဟ","သ","ဿ"};
                int bo=0;
                StringBuilder name= new StringBuilder();
                for (int i = 0; i < name2.length(); i++) {
                    String c = name2.charAt(i)+"";
                    for (int j = 0; j < zero.length; j++){
                        if(c.equals(zero[j]))
                            bo=0;
                    }
                    for (int j = 0; j < one.length; j++){
                        if(c.equals(one[j]))
                            bo=1;
                    }
                    for (int j = 0; j < two.length; j++){
                        if(c.equals(two[j]))
                            bo=2;
                    }
                    for (int j = 0; j < three.length; j++){
                        if(c.equals(three[j]))
                            bo=3;
                    }
                    for (int j = 0; j < four.length; j++){
                        if(c.equals(four[j]))
                            bo=4;
                    }
                    for (int j = 0; j < five.length; j++){
                        if(c.equals(five[j]))
                            bo=5;
                    }
                    for (int j = 0; j < six.length; j++){
                        if(c.equals(six[j]))
                            bo=6;
                    }

                        name.append(bo);

                }
                Baby baby=db.getOneBaby();
                if(cal.checkM1(name.toString(),baby.getYear(),baby.getDay())){
                    outputMethod1.setText("✅ဤအမည်သည် မဟာဘုတ်နည်းလမ်းအရ ကိုက်ညီပါသည်");
                }else{
                    outputMethod1.setText("❌ဤအမည်သည် မဟာဘုတ်နည်းလမ်းအရ မကိုက်ညီပါ");
                }



                if(cal.checkM2(name.toString(),baby.getDay())){
                    outputMethod2.setText("✅ဤအမည်သည် အင်္ဂဝိဇ္ဇာနည်းအရ ကိုက်ညီပါသည်");
                }else{
                    outputMethod2.setText("❌ဤအမည်သည် အင်္ဂဝိဇ္ဇာနည်းအရ မကိုက်ညီပါ");
                }





            }
        });
    }
}
