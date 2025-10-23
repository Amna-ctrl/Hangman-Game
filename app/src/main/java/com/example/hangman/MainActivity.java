package com.example.hangman;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button DailyActivity;
    Button Twoplayer;
    Button btnplay;
    private static final String PREFS_NAME = "MyPrefs";
    private static final String KEY_LAST_CLICK_DATE="lastClickDate";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        DailyActivity=findViewById(R.id.dailyActivityButton);
        Twoplayer=findViewById(R.id.twoplay);
        btnplay=findViewById(R.id.play);

        SharedPreferences sharedPreferences=getSharedPreferences(PREFS_NAME,MODE_PRIVATE);
        String lastClickDate = sharedPreferences.getString(KEY_LAST_CLICK_DATE, "");
        String currentDate = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());

        if(currentDate.equals(lastClickDate)){
            DailyActivity.setEnabled(false);
            DailyActivity.setBackgroundColor(getResources().getColor(R.color.click));
            Toast.makeText(this, "Daily Activity will be enabled tomorrow", Toast.LENGTH_LONG).show();
        }else {
            DailyActivity.setEnabled(true);
        }

        DailyActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(KEY_LAST_CLICK_DATE, currentDate);
                editor.apply();
                DailyActivity.setEnabled(false);
                Intent intent=new Intent(MainActivity.this, Game.class);
                startActivity(intent);
            }
        });

        Twoplayer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this, Twoplayer.class);
                startActivity(intent);
            }
        });

        btnplay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this, Playgame.class);
                startActivity(intent);
            }
        });
    }
}