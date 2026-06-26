package com.example.mywebviewbridge;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mywebviewbridge.htcomponent.Html;

public class MyWebViewActivity extends AppCompatActivity {
    private String TAG = MyWebViewActivity.class.getSimpleName();

    private String attribute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mywebview);
    }

    @Override
    protected void onResume() {
        super.onResume();
        initView();
    }

    private void initView() {
        TextView text = findViewById(R.id.text);
        ImageView seasonal_holidays = findViewById(R.id.seasonal_holidays);


        Html html = new Html();
        attribute = html.getBody_tag().getA_tag().getAttribute();
        attribute = attribute.replaceAll("href=", "").replaceAll("\"", "");
        String payload = html.getBody_tag().getA_tag().getPayload();
        Log.d(TAG, "attribute = " + attribute);
        //Log.d(TAG, "payload = " + payload);

        text.setText("구글 로고 클릭 이벤트 테스트");
        seasonal_holidays.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MyWebViewActivity.this, MyWebView.class);
                intent.putExtra("URL", attribute);
                startActivity(intent);
            }
        });
    }
}
