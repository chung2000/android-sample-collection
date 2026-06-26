package com.example.myviewslidedownapplication;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MotionLayoutActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setContentView(R.layout.activity_motion_layout);
        setContentView(R.layout.activity_motion_layout_ex02);
    }

    public void onSlideViewButtonClick(View view) {
    }
}
