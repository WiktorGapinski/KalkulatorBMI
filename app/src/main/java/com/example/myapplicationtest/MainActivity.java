package com.example.myapplicationtest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText weight, height;
    private TextView result;
    private Button calculateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        weight = findViewById(R.id.weight);
        height = findViewById(R.id.height);
        result = findViewById(R.id.bmiResult);
        calculateButton = findViewById(R.id.calculateButton);

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(weight.getText().toString().trim().isEmpty()){
                    result.setText("Podaj wagę");
                    return;
                }
                if(height.getText().toString().trim().isEmpty()){
                    result.setText("Podaj wzrost");
                    return;
                }

                float w = Float.parseFloat(weight.getText().toString());
                float h = Float.parseFloat(height.getText().toString()) / 100f;
                float bmi = w / (h * h);

                result.setText(String.format("%.2f", bmi));
            }
        });

        result.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = result.getText().toString();
                if(text.equals("Podaj wagę") || text.equals("Podaj wzrost")) return;

                Intent intent = new Intent(MainActivity.this, WhatIsBMI.class);
                intent.putExtra("BMI", Float.parseFloat(text));
                startActivity(intent);
            }
        });
    }
}
