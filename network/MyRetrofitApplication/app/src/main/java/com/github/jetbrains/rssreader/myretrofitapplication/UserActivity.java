package com.github.jetbrains.rssreader.myretrofitapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.github.jetbrains.rssreader.myretrofitapplication.VO.ReceiveVO;
import com.google.gson.Gson;

import java.util.Map;

public class UserActivity extends AppCompatActivity {

    public static final String TAG = UserActivity.class.getSimpleName();

    private String data;

    private ReceiveVO user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sub);

        getDataIntent();
    }

    private void getDataIntent(){
        Intent intent = getIntent();
        String data = intent.getStringExtra("UserDTO");

        Gson gson = new Gson();
        //user = gson.fromJson(data, ReceiveVO.class);


        // Json 문자열 -> Map
        Map<String, Object> map = gson.fromJson(data, Map.class);
        // Map 출력
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }

        //출처: https://hianna.tistory.com/629#gson6 [어제 오늘 내일]

        //Toast.makeText(this, "", Toast.LENGTH_SHORT).show();
        Log.d(TAG, "id=");
    }
}
