package com.example.myviewslidedownapplication;

import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class AnimationDrawableActivity extends AppCompatActivity {
    private AnimationDrawable animationDrawable;
    private ImageView iv_loading;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animation_drawable);

        iv_loading = findViewById(R.id.iv_loading);
        iv_loading.setImageResource(R.drawable.anim_loading);
        animationDrawable = ((AnimationDrawable) iv_loading.getDrawable());
        animationDrawable.start();
    }
}
