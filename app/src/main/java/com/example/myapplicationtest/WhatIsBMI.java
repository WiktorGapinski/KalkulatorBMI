package com.example.myapplicationtest;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WhatIsBMI extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_what_is_bmi);

        TextView info = findViewById(R.id.bmiInfo);

        float bmi = getIntent().getFloatExtra("BMI", 0);

        String opisBMI = "";
        if(bmi < 18.5) opisBMI = "Niedowaga";
        else if(bmi <= 25) opisBMI = "Pożądana masa ciała";
        else opisBMI = "Nadwaga";

        String tekst = "Co to jest BMI:\n" +
                "BMI jest standardowym wskaźnikiem oceny masy ciała wykorzystywanym do oceny porównawczej, " +
                "ponieważ dobrze koreluje z zawartością tkanki tłuszczowej i jest niezależny od wzrostu.\n\n" +
                "Interpretacja wyniku:\n" + opisBMI;

        info.setText(tekst);
    }
}
