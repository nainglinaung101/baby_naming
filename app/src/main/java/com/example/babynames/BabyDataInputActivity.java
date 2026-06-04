package com.example.babynames;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;

public class BabyDataInputActivity extends AppCompatActivity {

    private EditText etYear;
    private RadioGroup rgGender;
    private RadioButton rbMale, rbFemale;
    private Spinner spDay;
    private Button btnSave;
    MyDatabaseManager dbManager = new MyDatabaseManager(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_baby_data_input);

        // Toolbar back action
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // Bind Views
        etYear = findViewById(R.id.etYear);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        spDay = findViewById(R.id.spDay);
        btnSave = findViewById(R.id.btnSave);

        // Setup Spinner from strings.xml
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.days_of_week,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDay.setAdapter(adapter);

        // 1️⃣ Placeholder values when page loads
       if( dbManager.isBabyTableNotEmpty()) {
           String arr[]= dbManager.getOneBabyRow();
           etYear.setText(arr[0]);
           if(arr[1].equals("Male"))
           rbMale.setChecked(true);
           else
               rbFemale.setChecked(true);

           switch (arr[2]) {
               case "Sunday":
                   spDay.setSelection(0);
                   break;

               case "Monday":
                   spDay.setSelection(1);
                   break;

               case "Tuesday":
                   spDay.setSelection(2);
                   break;

               case "Wednesday":
                   spDay.setSelection(3);
                   break;

               case "Thursday":
                   spDay.setSelection(4);
                   break;

               case "Friday":
                   spDay.setSelection(5);
                   break;

               case "Saturday":
                   spDay.setSelection(6);

                   break;

               default:
                   // Optional: fallback if no match
                   spDay.setSelection(0);
                   break;
           }
       }
        // 2️⃣ Save button click listener
        btnSave.setOnClickListener(v -> {
            // Get year
            String birthYear = etYear.getText().toString().trim();

            // Get gender
            String gender = "";
            int selectedId = rgGender.getCheckedRadioButtonId();
            if (selectedId == R.id.rbMale) {
                gender = "Male";
            } else if (selectedId == R.id.rbFemale) {
                gender = "Female";
            }

            // Get day
            String day = spDay.getSelectedItem().toString();
            int modu = Integer.parseInt(birthYear) % 7;
            int[] arr1 = {1, 4, 0, 3, 6, 2, 5};
            int[] arr2 = new int[7];
            int r = 0;
            int dayy=0;
            int mo=0;
            String[] days = {
                    "Saturday", "Sunday", "Monday",
                    "Tuesday", "Wednesday", "Thursday", "Friday" };

            for (int i = 0; i < 7; i++) {
                if (days[i].equals(day))
                    dayy = i;
            }
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] == modu)
                    mo=i;


            }
            for (int i = mo; i < arr1.length; i++) {
                arr2[r] = arr1[i];
                r++;

            }
            for (int i = 0; i < mo; i++) {

                arr2[r] = arr1[i];
                r++;

            }
            int bwar=0;
            for (int i = 0; i < arr2.length; i++) {
                if (arr2[i] == dayy)
                    bwar=i;


            }
            String inStr="";
            switch (bwar){
                case 0:
                    inStr="ဘင်္ဂဖွား";
                    break;
                case 1:
                    inStr="မရဏဖွား";
                    break;
                case 2:
                    inStr="အထွန်းဖွား";
                    break;
                case 3:
                    inStr="သိုက်ဖွား";
                    break;
                case 4:
                    inStr="ရာဇဖွား";
                    break;
                case 5:
                    inStr="ပုတိဖွား";
                    break;
                case 6:
                    inStr="အဓိပတိဖွား";
                    break;
                default:
            }

            if( dbManager.isBabyTableNotEmpty()){
                dbManager.deleteBaby();
                dbManager.insertBaby(Integer.parseInt(birthYear), gender, day,inStr);

            }else{
            dbManager.insertBaby(Integer.parseInt(birthYear), gender, day,inStr);}
            // For now, just show as Toast (later save to SQLite)
            Toast.makeText(this,
                    "Successfully save",
                    Toast.LENGTH_LONG).show();
            finish();
        });
    }
}



