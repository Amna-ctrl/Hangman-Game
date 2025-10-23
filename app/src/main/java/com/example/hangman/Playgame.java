package com.example.hangman;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Playgame extends AppCompatActivity {

    private MaterialButton btnplayagain,btnA,btnB,btnC,btnD,btnE,btnF,btnG,btnH,btnI,btnJ,btnK,btnL,btnM,btnN,btnO,btnP,btnQ,btnR,btnS,btnT,btnU,btnV,btnW,btnX,btnY,btnZ;
    private ImageButton btnhome;
    private TextView txtTriesLeft;
    private TextView txtWordtobeGuessed;
    private char key;
    private List<String> hangmanwords=new ArrayList<>();
    private String word="";
    private char[] guess;
    private char[] wordguess;
    private String str="";
    private int count = 10;
    DatabaseReference databaseReference;

    private void initializegame(@NonNull String word){

        guess = new char[word.length()];
        wordguess = new char[word.length()];

        for(int j=0; j<word.length(); j++){
            wordguess[j] = word.charAt(j);
        }
        for(int i =0; i<guess.length; i++)
        {
            guess[i]='_';
        }
        str=String.valueOf(guess);
        txtWordtobeGuessed.setText(str);
        txtTriesLeft.setText("Tries left = "+ count);
    }

    private void check(char key){
        int c = 0;
        int i = 0;
        while ( i<word.length())
        {
            if(key==wordguess[i]){
                guess[i]=key;
                i++;
            }else{
                i++;
                c++;
            }
        }
        if(c == word.length()){
            count--;
        }
        str=String.valueOf(guess);
        if(str.equals(word))
        {
            txtWordtobeGuessed.setText(str);
            txtTriesLeft.setText("Game Won");
            gameend();
        }
        else
        {
            txtWordtobeGuessed.setText(str);
            gamecheck(count);
        }
    }

    private void gamecheck(int count){
        if(count <= 0){
            txtTriesLeft.setText("Game Lost");
            gameend();
        }
        else{
            txtTriesLeft.setText("Tries Left = "+ count);
        }
    }
    private void gameend(){
        btnplayagain.setVisibility(View.VISIBLE);
        btnplayagain.setEnabled(true);
        btnA.setEnabled(false);
        btnA.setBackgroundColor(getResources().getColor(R.color.click));
        btnB.setEnabled(false);
        btnB.setBackgroundColor(getResources().getColor(R.color.click));
        btnC.setEnabled(false);
        btnC.setBackgroundColor(getResources().getColor(R.color.click));
        btnD.setEnabled(false);
        btnD.setBackgroundColor(getResources().getColor(R.color.click));
        btnE.setEnabled(false);
        btnE.setBackgroundColor(getResources().getColor(R.color.click));
        btnF.setEnabled(false);
        btnF.setBackgroundColor(getResources().getColor(R.color.click));
        btnG.setEnabled(false);
        btnG.setBackgroundColor(getResources().getColor(R.color.click));
        btnH.setEnabled(false);
        btnH.setBackgroundColor(getResources().getColor(R.color.click));
        btnI.setEnabled(false);
        btnI.setBackgroundColor(getResources().getColor(R.color.click));
        btnJ.setEnabled(false);
        btnJ.setBackgroundColor(getResources().getColor(R.color.click));
        btnK.setEnabled(false);
        btnK.setBackgroundColor(getResources().getColor(R.color.click));
        btnL.setEnabled(false);
        btnL.setBackgroundColor(getResources().getColor(R.color.click));
        btnM.setEnabled(false);
        btnM.setBackgroundColor(getResources().getColor(R.color.click));
        btnN.setEnabled(false);
        btnN.setBackgroundColor(getResources().getColor(R.color.click));
        btnO.setEnabled(false);
        btnO.setBackgroundColor(getResources().getColor(R.color.click));
        btnP.setEnabled(false);
        btnP.setBackgroundColor(getResources().getColor(R.color.click));
        btnQ.setEnabled(false);
        btnQ.setBackgroundColor(getResources().getColor(R.color.click));
        btnR.setEnabled(false);
        btnR.setBackgroundColor(getResources().getColor(R.color.click));
        btnS.setEnabled(false);
        btnS.setBackgroundColor(getResources().getColor(R.color.click));
        btnT.setEnabled(false);
        btnT.setBackgroundColor(getResources().getColor(R.color.click));
        btnU.setEnabled(false);
        btnU.setBackgroundColor(getResources().getColor(R.color.click));
        btnV.setEnabled(false);
        btnV.setBackgroundColor(getResources().getColor(R.color.click));
        btnW.setEnabled(false);
        btnW.setBackgroundColor(getResources().getColor(R.color.click));
        btnX.setEnabled(false);
        btnX.setBackgroundColor(getResources().getColor(R.color.click));
        btnY.setEnabled(false);
        btnY.setBackgroundColor(getResources().getColor(R.color.click));
        btnZ.setEnabled(false);
        btnZ.setBackgroundColor(getResources().getColor(R.color.click));
    }

    private void getdata(){
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                hangmanwords.clear();
                for(DataSnapshot postSnapshot : snapshot.getChildren()){
                    String wordfromlist = postSnapshot.child("word").getValue(String.class);
                    if(wordfromlist!=null){
                        hangmanwords.add(wordfromlist);
                    }
                }
                String randomword = getRandomWord();
                word=randomword.toUpperCase();
                if(randomword!=null){
                    initializegame(word);
                }else{
                    Toast.makeText(Playgame.this, "No words available", Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(Playgame.this,"Fail to get data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String getRandomWord(){
        if(hangmanwords.isEmpty()){
            return null;
        }
        Random random = new Random();
        return hangmanwords.get(random.nextInt(hangmanwords.size()));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_playgame);
        databaseReference=FirebaseDatabase.getInstance().getReference("words");
        getdata();

        txtTriesLeft=findViewById(R.id.triesLeft);
        txtWordtobeGuessed=findViewById(R.id.wordtobeguessed);
        btnhome=findViewById(R.id.home);
        btnplayagain=findViewById(R.id.playagain);
        btnplayagain.setEnabled(false);
        btnplayagain.setVisibility(View.GONE);
        btnA=findViewById(R.id._A);
        btnB=findViewById(R.id._B);
        btnC=findViewById(R.id._C);
        btnD=findViewById(R.id._D);
        btnE=findViewById(R.id._E);
        btnF=findViewById(R.id._F);
        btnG=findViewById(R.id._G);
        btnH=findViewById(R.id._H);
        btnI=findViewById(R.id._I);
        btnJ=findViewById(R.id._J);
        btnK=findViewById(R.id._K);
        btnL=findViewById(R.id._L);
        btnM=findViewById(R.id._M);
        btnN=findViewById(R.id._N);
        btnO=findViewById(R.id._O);
        btnP=findViewById(R.id._P);
        btnQ=findViewById(R.id._Q);
        btnR=findViewById(R.id._R);
        btnS=findViewById(R.id._S);
        btnT=findViewById(R.id._T);
        btnU=findViewById(R.id._U);
        btnV=findViewById(R.id._V);
        btnW=findViewById(R.id._W);
        btnX=findViewById(R.id._X);
        btnY=findViewById(R.id._Y);
        btnZ=findViewById(R.id._Z);

//        initializegame(word);

        btnplayagain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(Playgame.this, Playgame.class);
                startActivity(intent);
            }
        });

        btnhome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Playgame.this, MainActivity.class);
                startActivity(intent);
            }
        });

        btnA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'A';
                check(key);
                btnA.setEnabled(false);
                btnA.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });
        btnB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'B';
                check(key);
                btnB.setEnabled(false);
                btnB.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });
        btnC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'C';
                check(key);
                btnC.setEnabled(false);
                btnC.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'D';
                check(key);
                btnD.setEnabled(false);
                btnD.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'E';
                check(key);
                btnE.setEnabled(false);
                btnE.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'F';
                check(key);
                btnF.setEnabled(false);
                btnF.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnG.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'G';
                check(key);
                btnG.setEnabled(false);
                btnG.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'H';
                check(key);
                btnH.setEnabled(false);
                btnH.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'I';
                check(key);
                btnI.setEnabled(false);
                btnI.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnJ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'J';
                check(key);
                btnJ.setEnabled(false);
                btnJ.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'K';
                check(key);
                btnK.setEnabled(false);
                btnK.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'L';
                check(key);
                btnL.setEnabled(false);
                btnL.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'M';
                check(key);
                btnM.setEnabled(false);
                btnM.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'N';
                check(key);
                btnN.setEnabled(false);
                btnN.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnO.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'O';
                check(key);
                btnO.setEnabled(false);
                btnO.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'P';
                check(key);
                btnP.setEnabled(false);
                btnP.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnQ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'Q';
                check(key);
                btnQ.setEnabled(false);
                btnQ.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'R';
                check(key);
                btnR.setEnabled(false);
                btnR.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'S';
                check(key);
                btnS.setEnabled(false);
                btnS.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'T';
                check(key);
                btnT.setEnabled(false);
                btnT.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnU.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'U';
                check(key);
                btnU.setEnabled(false);
                btnU.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'V';
                check(key);
                btnV.setEnabled(false);
                btnV.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnW.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'W';
                check(key);
                btnW.setEnabled(false);
                btnW.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnX.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'X';
                check(key);
                btnX.setEnabled(false);
                btnX.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnY.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'Y';
                check(key);
                btnY.setEnabled(false);
                btnY.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });

        btnZ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'Z';
                check(key);
                btnZ.setEnabled(false);
                btnZ.setBackgroundColor(getResources().getColor(R.color.click));
            }
        });
    }
}