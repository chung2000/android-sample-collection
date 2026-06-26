package com.example.mycardviewapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class SubActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sub);

        MaterialButton materialButton1 = findViewById(R.id.m_button1);
        materialButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(), "m_button 1", Toast.LENGTH_SHORT).show();
            }
        });

        MaterialButton materialButton2 = findViewById(R.id.m_button2);
        materialButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(), "m_button 2", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void onClick(){

    }
}

