package com.example.mywebviewbridge;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.example.mywebviewbridge.databinding.ActivityMainBinding;
import com.example.mywebviewbridge.utils.Util;
import com.example.mywebviewbridge.utils.ZLib;

public class MainActivity extends AppCompatActivity {

    // Used to load the 'myapplicationnativec' library on application startup.
    static {
        System.loadLibrary("myapplicationnativec");
    }

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }

    @Override
    protected void onResume() {
        super.onResume();


        TextView helloWebView = binding.helloWebview;
        TextView helloNativeWeb = binding.helloNativeweb;

        View.OnClickListener onClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (view.getId() == R.id.hello_webview) {
                    //Toast.makeText(getApplicationContext(), "go mywebview", Toast.LENGTH_SHORT).show();
                    //Intent intent = new Intent(MainActivity.this, MyWebView.class);
                    //Intent intent = new Intent(MainActivity.this, MyLocalWebView.class);
                    //Intent intent = new Intent(MainActivity.this, MyLocalWebviewBridge.class);
                    //Intent intent = new Intent(MainActivity.this, MySelectWebView.class);
                    Intent intent = new Intent(MainActivity.this, MyWebViewLoadData.class);
                    startActivity(intent);
                } else if (view.getId() == R.id.hello_nativeweb) {
                    Intent intent = new Intent(MainActivity.this, MyWebViewActivity.class);
                    startActivity(intent);
                }
            }
        };
        helloWebView.setOnClickListener(onClickListener);
        helloNativeWeb.setOnClickListener(onClickListener);

        //@TEST
        //Toast.makeText(this, stringFromJNI(), Toast.LENGTH_SHORT).show();

        //압축 테스트
        Util.compress();

        //kotlin 호출테스트
        ZLib.callStatic(this, stringFromJNI());
        ZLib.Companion.callNonStatic();

        //Kotlin 압축 api 호출테스트
        ZLib zLib = new ZLib();
        String text = zLib.zlibDecompress(zLib.zlibCompress("abcdefghijklmnopqrstuvwxyz"));
        Log.d("ZLib", "text= " + text);
    }



    /**
     * A native method that is implemented by the 'myapplicationnativec' native library,
     * which is packaged with this application.
     */
    public static native String stringFromJNI();


//    public static class NativeLib {
//        public String getString() {
//            return stringFromJNI();
//        }
//    }
}