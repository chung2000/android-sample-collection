package com.example.mywebviewbridge;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mywebviewbridge.clientcore.IntentParamActivity;
import com.example.mywebviewbridge.htcomponent.Html;

public class MyWebViewLoadData extends AppCompatActivity {
    private String TAG = MyWebViewLoadData.class.getSimpleName();

    private WebView webView = null;
    private WebChromeClient mWebChromeClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_webview);
    }

    @Override
    protected void onResume() {
        super.onResume();
        onResumedView();
    }

    private void onCreatedView() {

    }

    private void onResumedView() {
        initView();
    }

    private void initView() {
        webView = (WebView) findViewById(R.id.mywebview);
        webView.setWebViewClient(webViewClient);  // 새 창 띄우기 않기
        webView.setWebChromeClient(new WebChromeClient());
        webView.setDownloadListener(new DownloadListener(){
            @Override
            public void onDownloadStart(String s, String s1, String s2, String s3, long l) {
                //TODO
            }
        });  // 파일 다운로드 설정
        webView.getSettings().setLoadWithOverviewMode(true);  // WebView 화면크기에 맞추도록 설정 - setUseWideViewPort 와 같이 써야함
        webView.getSettings().setUseWideViewPort(true);  // wide viewport 설정 - setLoadWithOverviewMode 와 같이 써야함
        webView.getSettings().setSupportZoom(false);  // 줌 설정 여부
        webView.getSettings().setBuiltInZoomControls(false);  // 줌 확대/축소 버튼 여부
        webView.getSettings().setJavaScriptEnabled(true); // 자바스크립트 사용여부
        webView.addJavascriptInterface(new MyWebViewJavaScriptInterface(getApplicationContext()), "MyWebView");
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true); // javascript가 window.open()을 사용할 수 있도록 설정
        webView.getSettings().setSupportMultipleWindows(true); // 멀티 윈도우 사용 여부
        webView.getSettings().setDomStorageEnabled(true);  // 로컬 스토리지 (localStorage) 사용여부
        webView.setWebContentsDebuggingEnabled(true);

        //웹페이지 호출
//        String webUrlLocal = "file:///android_asset/mobile_web_html.html";
//        webView.loadUrl(webUrlLocal);



//        //String unencodedHtml = "<html><body>'%28' is the code for '('</body></html>";
//        String unencodedHtml = "<html><head>\n" +
//                "    <meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\" />\n" +
//                "    <meta name=\"viewport\" content=\"user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0, width=device-width\" /></head><body>'%28' is the code for '('</body></html>";
//        unencodedHtml = unencodedHtml.replaceAll("\n", "");
//        String encodedHtml = Base64.encodeToString(unencodedHtml.getBytes(), Base64.NO_PADDING);
//        webView.loadData(encodedHtml, "text/html", "base64");




        //TODO
        Html html = new Html();
        String strHtml = html.getStringHtml();
        Log.d(TAG, "strHtml = " + strHtml);
        strHtml = Base64.encodeToString(strHtml.getBytes(), Base64.NO_PADDING);
        webView.loadData(strHtml, "text/html", "base64");
    }





    private WebViewClient webViewClient = new WebViewClient() {
        @Override
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            //return super.shouldOverrideUrlLoading(view, url);
            view.loadUrl(url);
            return true;
        }

        @Override
        public void onPageFinished(WebView view, String url) {
            //webViewOnPageFinished(view);
            super.onPageFinished(view, url);
        }
    };

    //@chungsoo.lee
    //WebView 입력값을 Toast로 출력하기.
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private class MyWebViewJavaScriptInterface {
        private Context ctx;

        public MyWebViewJavaScriptInterface(Context ctx) {
            this.ctx = ctx;
        }

        private Toast toast;
        @JavascriptInterface
        public void showToast(String message) {
            if (!BuildConfig.DEBUG) return;

            Context context = getApplicationContext();

            if (toast == null) {
                toast = Toast.makeText(context, message, Toast.LENGTH_SHORT);
                toast.setGravity(Gravity.CENTER, 0, 0);

                Runnable runnable = new Runnable() {
                    @Override
                    public void run() {
                        if ( toast != null) {
                            toast.cancel();
                            toast = null;
                        }
                    }
                };
                new Handler(context.getMainLooper()).postDelayed(runnable, 2900);

            } else {
                toast.setText(message);
            }
            toast.show();
        }

        @JavascriptInterface
        public void setActivity(String num) {
            //Toast.makeText(getApplicationContext(), num, Toast.LENGTH_SHORT).show();

            //intent 송신 처리.
            Intent intent = new Intent(getApplicationContext(), IntentParamActivity.class);
            intent.putExtra(IntentParamActivity.INTENT_STRING_EXTRA, num);
            startActivity(intent);
        }
    }

    private final String showInputData = "javascript:function showInputData() {\n" +
            "\t\t\t\tvar uid = document.getElementById(\"uid\");\n" +
            "\t\t\t\tvar upw = document.getElementById(\"upw\");\n" +
            "   \t\t\t\t\n" +
            "   \t\t\t\tuid.addEventListener('input', function (evt) {\n" +
            "   \t\t\t\t\tvar uid_value = document.getElementById(\"uid\").value;\n" +
            "\t                var message = 'id : ' + uid_value;\n" +
            "\t                showToast(message);\n" +
            "\t            });\n" +
            "\t            upw.addEventListener('input', function (evt) {\n" +
            "\t            \tvar upw_value = document.getElementById(\"upw\").value;\n" +
            "\t\t\t\t\tvar message = 'pw : ' + upw_value;\n" +
            "\t                showToast(message);\n" +
            "\t            });\n" +
            "\t\t\t};\n" +
            "\n" +
            "\t\t\tfunction showToast(message) {\n" +
            "\t\t\t\twindow.MyWebView.showToast(message);\n" +
            "\t\t\t};\n" +
            "showInputData();".replaceAll("\t", "").replaceAll("\n", "");


    private void webViewOnPageFinished(WebView view) {
        if (view != null) {
            Log.d(TAG, "webViewOnPageFinished");
            view.loadUrl(showInputData);
        }
    }



    private Toast toast;
    public void makeToast(String message) {
        makeToast(null, message);
    }
    public void makeToast(Context context, String message) {
        if (!BuildConfig.DEBUG) return;

        if(context == null) {
            context = getApplicationContext();
        }
        if (toast == null) {
            toast = Toast.makeText(context, message, Toast.LENGTH_SHORT);
            toast.setGravity(Gravity.CENTER, 0, 0);
        } else {
            toast.setText(message);
        }
        toast.show();
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
}
