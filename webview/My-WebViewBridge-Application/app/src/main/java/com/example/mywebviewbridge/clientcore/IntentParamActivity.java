package com.example.mywebviewbridge.clientcore;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mywebviewbridge.MyWebView;

public class IntentParamActivity extends AppCompatActivity {
    private String TAG = IntentParamActivity.class.getSimpleName();

    private Intent getIntent = null;

    public static String INTENT_STRING_EXTRA = "INTENT_STRING_EXTRA";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //intent 수신 처리.
        getIntent = getIntent();
        if (getIntent.getExtras() != null) {
            String str = getIntent.getStringExtra(INTENT_STRING_EXTRA);

            Toast.makeText(this, "INTENT_STRING_EXTRA : " + str, Toast.LENGTH_SHORT).show();

            int num = Integer.parseInt(str);
            switch(num) {
                case 1:
                    Intent intent = new Intent(this, MyWebView.class);
                    startActivity(intent);
                    break;

                default:
                    break;
            }
        }
    }
}
