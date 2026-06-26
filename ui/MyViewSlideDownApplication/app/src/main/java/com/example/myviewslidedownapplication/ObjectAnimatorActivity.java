package com.example.myviewslidedownapplication;

import com.example.myviewslidedownapplication.R.*;
import com.example.myviewslidedownapplication.databinding.ActivityObjectAnimatorBinding;
import com.example.myviewslidedownapplication.databinding.ActivityThirdBinding;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ObjectAnimatorActivity extends AppCompatActivity {
    TextView textView1, textView2;
    ImageView imageView;
    Animator anim1;
    ObjectAnimator anim2,anim3;
    boolean falg=true;

    ActivityObjectAnimatorBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setContentView(layout.activity_object_animator);
        binding = ActivityObjectAnimatorBinding.inflate(getLayoutInflater()); // 1
        setContentView(binding.getRoot()); // 2

        textView1 = findViewById(id.tv1);
        textView2 = findViewById(id.tv2);
        imageView = findViewById(id.iv);

        // XML 사용
        anim1 = AnimatorInflater.loadAnimator(this, animator.translation);
        anim1.setTarget(textView1);

        // 코드 사용
        anim2 = ObjectAnimator.ofFloat(textView2, "translationX", 0F, 550);
        anim2.setDuration(6000).setInterpolator(new BounceInterpolator());
        anim2.setRepeatCount(3);

        // rotationY를 하면 Y축으로 rotationX를 하면 X축으로 회전하게 됩니다.
        // 0 << 시작할 각도
        // 720 << 애니메이션이 종료될 시점의 각도를 넣으셔서 처리하시면 됩니다.
        // 회전축을 정하고 싶으시면 imageView에
        // .setPivotX .setPivotY로 미리 지정해두면됩니다.

        anim3 = ObjectAnimator.ofFloat(imageView, "rotationY", 0, 180);
        anim3.setDuration(2000);
        // 애니메이션 종료시리스너 지정(그림 변경)
        anim3.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                if(falg)
                    imageView.setImageResource(drawable.images2);
                else
                    imageView.setImageResource(drawable.images);
                falg = !falg;
            }
        });

        binding.btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(! anim1.isStarted())  anim1.start();
            }
        });
        binding.btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(anim1.isStarted())  anim1.cancel();
            }
        });
        binding.btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(! anim2.isStarted())  anim2.start();
            }
        });
        binding.btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(anim2.isStarted())  anim2.cancel();
            }
        });
        binding.btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(! anim3.isStarted())  anim3.start();
            }
        });
        binding.btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(anim3.isStarted())  anim3.cancel();
            }
        });
    }



    public void animation(View view) {
        int id = view.getId();
//        switch (id) {
//            case R.id.btn1:
//                if(! anim1.isStarted())  anim1.start();
//                break;
//            case R.id.btn2:
//                if(anim1.isStarted())  anim1.cancel();
//                break;
//            case R.id.btn3:
//                if(! anim2.isStarted())  anim2.start();
//                break;
//            case R.id.btn4:
//                if(anim2.isStarted())  anim2.cancel();
//                break;
//            case R.id.btn5:
//                if(! anim3.isStarted())  anim3.start();
//                break;
//            case R.id.btn6:
//                if(anim3.isStarted())  anim3.cancel();
//                break;
//        }
    }
}
