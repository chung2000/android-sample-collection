package com.github.jetbrains.rssreader.myretrofitapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.github.jetbrains.rssreader.myretrofitapplication.VO.JsonTestVO;
import com.github.jetbrains.rssreader.myretrofitapplication.VO.ReceiveVO;
import com.github.jetbrains.rssreader.myretrofitapplication.retrofit.RetrofitClient;
import com.google.gson.Gson;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    public static final String TAG = MainActivity.class.getSimpleName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //server 에 request
        new Thread() {
            public void run() {
                callServiceTest();
            }
        }.start();
    }




    private void callServiceTest(){
        RetrofitClient.getApiService().getJSONTest().enqueue(new Callback<JsonTestVO>() {
            //server의 response
            //리턴형을 맞추어 놓았기 때문에, json 파싱도 필요없다.
            @Override
            public void onResponse(Call<JsonTestVO> call, Response<JsonTestVO> response) {
                //Toast.makeText(getApplicationContext(), "onResponse id=" + response.body().id, Toast.LENGTH_SHORT).show();

                Log.d(TAG, "response.id = " + response.body().id);



                JsonTestVO jsonTestVO = new JsonTestVO();
                jsonTestVO = response.body();
                Log.d(TAG, "jsonTestVO.id = " + jsonTestVO.id);
                Toast.makeText(getApplicationContext(), "onResponse jsonTestVO id=" + jsonTestVO.id, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onFailure(Call<JsonTestVO> call, Throwable t) {
                Toast.makeText(getApplicationContext(), "onFailure", Toast.LENGTH_SHORT).show();
            }
        });
    }


}