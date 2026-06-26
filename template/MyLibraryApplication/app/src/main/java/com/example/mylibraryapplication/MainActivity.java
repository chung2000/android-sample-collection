package com.example.mylibraryapplication;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;

import com.example.mylibrary.SuperStaticToast;
import com.example.mylibrary.SuperToast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //CardView card_view = findViewById(R.id.card_view);
        //card_view.setOnClickListener(view -> SuperStaticToast.show(getApplicationContext(),"This is Library Toast!!!!"));

        LinearLayout name = findViewById(R.id.name);
        name.setOnClickListener(view -> SuperStaticToast.show(getApplicationContext(),"Static Call Test"));

        LinearLayout content = findViewById(R.id.content);
        content.setOnClickListener(view -> {
            SuperToast superToast = new SuperToast();
            superToast.show(getApplicationContext(), "Member Call Test");
        });
    }


}
