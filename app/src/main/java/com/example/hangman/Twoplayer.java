package com.example.hangman;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.Objects;

public class Twoplayer extends AppCompatActivity {

    private MaterialButton btnenter, btndelete;
    private TextView txtwordentered;
    private MaterialButton btnA,btnB,btnC,btnD,btnE,btnF,btnG,btnH,btnI,btnJ,btnK,btnL,btnM,btnN,btnO,btnP,btnQ,btnR,btnS,btnT,btnU,btnV,btnW,btnX,btnY,btnZ;
    private char key;

    private char[] word= new char[20];
    private String str="";
    private int c = 0;

    private void initializeword(char key){
        if(c >= 0){
            word[c]=key;
            str = new String(word).trim();
            txtwordentered.setText(str);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_twoplayer);

        txtwordentered=findViewById(R.id.enterword);
        btnenter=findViewById(R.id.enter);
        btndelete=findViewById(R.id.del);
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


        btnenter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String userword = str;
                if(userword.isEmpty()){
                    Toast.makeText(Twoplayer.this, "Enter a word", Toast.LENGTH_LONG).show();
                }
                else{
                    Intent in = new Intent(Twoplayer.this, Twoplayergame.class);
                    in.putExtra("message_key", userword);
                    startActivity(in);
                }
            }
        });

        btndelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(c > 0){
                    word[c] = '\0';
                    c = c - 1;
                    word[c]='\0';
                    str = new String(word).trim();
                    txtwordentered.setText(str);
                }else{
                    Toast.makeText(Twoplayer.this, "No more letter to be deleted", Toast.LENGTH_LONG).show();
                }

            }
        });

        btnA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'A';
                initializeword(key);
                ++c;
            }
        });
        btnB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'B';
                initializeword(key);
                ++c;
            }
        });
        btnC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'C';
                initializeword(key);
                ++c;
            }
        });

        btnD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'D';
                initializeword(key);
                ++c;
            }
        });

        btnE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'E';
                initializeword(key);
                ++c;
            }
        });

        btnF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'F';
                initializeword(key);
                ++c;
            }
        });

        btnG.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'G';
                initializeword(key);
                ++c;
            }
        });

        btnH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'H';
                initializeword(key);
                ++c;
            }
        });

        btnI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'I';
                initializeword(key);
                ++c;
            }
        });

        btnJ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'J';
                initializeword(key);
                ++c;
            }
        });

        btnK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'K';
                initializeword(key);
                ++c;
            }
        });

        btnL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'L';
                initializeword(key);
                ++c;
            }
        });

        btnM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'M';
                initializeword(key);
                ++c;
            }
        });

        btnN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'N';
                initializeword(key);
                ++c;
            }
        });

        btnO.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'O';
                initializeword(key);
                ++c;
            }
        });

        btnP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'P';
                initializeword(key);
                ++c;
            }
        });

        btnQ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'Q';
                initializeword(key);
                ++c;
            }
        });

        btnR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'R';
                initializeword(key);
                ++c;
            }
        });

        btnS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'S';
                initializeword(key);
                ++c;
            }
        });

        btnT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'T';
                initializeword(key);
                ++c;
            }
        });

        btnU.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'U';
                initializeword(key);
                ++c;
            }
        });

        btnV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'V';
                initializeword(key);
                ++c;
            }
        });

        btnW.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'W';
                initializeword(key);
                ++c;
            }
        });

        btnX.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'X';
                initializeword(key);
                ++c;
            }
        });

        btnY.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'Y';
                initializeword(key);
                ++c;
            }
        });

        btnZ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                key = 'Z';
                initializeword(key);
                ++c;
            }
        });
    }
}