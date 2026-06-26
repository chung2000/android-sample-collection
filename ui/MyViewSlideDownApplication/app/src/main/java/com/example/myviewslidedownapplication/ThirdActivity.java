package com.example.myviewslidedownapplication;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.BaseTransientBottomBar;

public class ThirdActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);



        //dark();

        //DBreadBar.showGoodToast(this);
        DToastBar.make(getWindow().getDecorView().getRootView(), "DToastBar", DToastBar.LENGTH_LONG)
                .setAnimationMode(BaseTransientBottomBar.ANIMATION_MODE_SLIDE)
                .setAnchorView(R.id.my_button)
                .show();
        //SampleToast.createToast(this, "Sample Toast").show();

        //showPopup();
        //Snackbar.make(getWindow().getDecorView().getRootView(), "snackbar", Snackbar.LENGTH_SHORT).show();

        Intent intent = new Intent(this, ObjectAnimatorActivity.class);
        startActivity(intent);
        finish();
    }

    public void onSlideViewButtonClick(View view) {
    }


    int i = 0;
    private void dark() {
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                handler.postDelayed(this, 1000);
                switch (i) {
                    case 0:
                        AnimatedToast.Success(getApplicationContext(), "Success", "Hello this is demo success!", Gravity.TOP, Toast.LENGTH_LONG, AnimatedToast.STYLE_DARK, AnimatedToast.ANIMATION_ROTATE);
                        break;
//                    case 1:
//                        AnimatedToast.Error(getApplicationContext(), "Error", "Hello this is demo error!", Gravity.CENTER, Toast.LENGTH_LONG, AnimatedToast.STYLE_DARK, AnimatedToast.ANIMATION_BLINK);
//                        break;
//
//                    case 2:
//                        AnimatedToast.Info(getApplicationContext(), "Info", "Hello this is demo info!", Gravity.BOTTOM, Toast.LENGTH_LONG, AnimatedToast.STYLE_DARK, AnimatedToast.ANIMATION_FLIP);
//                        break;

                    case 3:
                        AnimatedToast.Warning(getApplicationContext(), "Warning", "Hello this is demo warning!", Gravity.CENTER, Toast.LENGTH_LONG, AnimatedToast.STYLE_DARK, AnimatedToast.ANIMATION_PULSE);
                        break;
                    default:
                        break;

                }
                i++;
            }
        }, 1000);
    }



    private void showPopup() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("This is Title");
        builder.setMessage("여기에는 메세지가 담깁니다.");
        builder.setIcon(android.R.drawable.ic_dialog_alert);

        // Yes 버튼 및 이벤트 생성
        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                //Pass
            }
        });
        //Cancel 버튼 및 이벤트 생성
        builder.setNeutralButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                //Pass
            }
        });

        //No 버튼 및 이벤트 생성
        builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                //Pass
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();

        //Snackbar.make(dialog.getWindow().getDecorView().getRootView(), "snackbar", Snackbar.LENGTH_SHORT).show();
    }
}
