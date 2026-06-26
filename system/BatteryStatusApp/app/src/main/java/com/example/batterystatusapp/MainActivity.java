package com.example.batterystatusapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

public class MainActivity extends AppCompatActivity {
    private String TAG = MainActivity.class.getSimpleName();

    private Context mContext;

    private ImageView batteryImg;
    TextView valueText;
    TextView isChargingText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate");
        mContext = getApplicationContext();

        startBatteryChangedBroadcastReceiver();
        startPowerConnectionReceiver();
        setContentView(R.layout.activity_main);
        onCreatedView();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
        //if (!EventBus.getDefault().isRegistered(this)) EventBus.getDefault().register(this);
        onResumedView();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "lifecycle onPause");
        //if (EventBus.getDefault().isRegistered(this)) EventBus.getDefault().unregister(this);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        return super.onKeyDown(keyCode, event);
    }

    private void onCreatedView() {
        batteryImg = findViewById(R.id.batteryImg);
        valueText = findViewById(R.id.batteryValue);
        isChargingText = findViewById(R.id.batteryIsCharging);
    }

    private void onResumedView() {

    }

    private int DELAY_TIME = 3000;
    int mLastSystemUiVis;
    // 자동으로 숨기기 위한 Runnable를 생성
    private Runnable mNavHider = new Runnable() {
        @Override
        public void run() {
            setNavVisibility(false);
        }
    };

    // newVis를 View의 상태에 따라서 설정
    void setNavVisibility(boolean visible) {
        int newVis = View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_STABLE;
        if (!visible) {
            newVis |= View.SYSTEM_UI_FLAG_LOW_PROFILE
                    | View.SYSTEM_UI_FLAG_FULLSCREEN
                    | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION;
        }

        // DELAY_TIME 이후에 핸들러를 다시 동작
        if (visible) {
            Handler h = new Handler(getMainLooper());//getHandler();
            if (h != null) {
                h.removeCallbacks(mNavHider);
                h.postDelayed(mNavHider, DELAY_TIME);
            }
        }
        // 새로운 UiVisibility 로 변경
        getWindow().getDecorView().setSystemUiVisibility(newVis);
    }



    private final BroadcastReceiver mBroadcastReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent batteryStatus) {
            if (batteryStatus.getAction().equals(Intent.ACTION_BATTERY_CHANGED)) {
                Log.d(TAG, "onReceive ACTION_BATTERY_CHANGED");

                // Are we charging / charged?
                int status = batteryStatus.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
                boolean isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                        status == BatteryManager.BATTERY_STATUS_FULL;

                // How are we charging?
                int chargePlug = batteryStatus.getIntExtra(BatteryManager.EXTRA_PLUGGED, -1);
                boolean usbCharge = chargePlug == BatteryManager.BATTERY_PLUGGED_USB;
                boolean acCharge = chargePlug == BatteryManager.BATTERY_PLUGGED_AC;
                boolean wirelessCharge = chargePlug == BatteryManager.BATTERY_PLUGGED_WIRELESS;

                Log.d(TAG, "isCharging : " + isCharging);
                Log.d(TAG, "usbCharge : " + usbCharge);
                Log.d(TAG, "acCharge : " + acCharge);
                Log.d(TAG, "wirelessCharge : " + wirelessCharge);

                if (isCharging) {
                    isChargingText.setVisibility(View.VISIBLE);
                    Log.i(TAG, "Charging");
                } else {
                    isChargingText.setVisibility(View.GONE);
                    Log.i(TAG, "DisCharging");
                }

                if (usbCharge) {
                    Toast.makeText(getApplicationContext(), "usbCharge", Toast.LENGTH_SHORT).show();
                } else if (acCharge) {
                    Toast.makeText(getApplicationContext(), "acCharge", Toast.LENGTH_SHORT).show();
                } else if (wirelessCharge) {
                    Toast.makeText(getApplicationContext(), "wirelessCharge", Toast.LENGTH_SHORT).show();
                }


                int level = batteryStatus.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
                int scale = batteryStatus.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
                Log.d(TAG, "level : " + level);
                Log.d(TAG, "scale : " + scale);

                int batteryPct = (int)(level * 100 / scale);//.toInt();
                if (batteryPct > -1) {
                    Log.d(TAG, "#1 Get Battery Status : " + batteryPct);
                    String s = batteryPct + "%";
                    valueText.setText(s);
                }

                if (batteryPct != -1f) {
                    if (isCharging) {
                        setDrawable(context, R.drawable.battery_charging);
                    } else if (batteryPct == 100f) {
                        setDrawable(context, R.drawable.battery_full);
                    } else if (batteryPct < 100f && batteryPct > 84.5) {
                        setDrawable(context, R.drawable.battery_6);
                    } else if (batteryPct < 84.5 && batteryPct > 67.5) {
                        setDrawable(context, R.drawable.battery_5);
                    } else if (batteryPct < 67.5 && batteryPct > 50.5) {
                        setDrawable(context, R.drawable.battery_4);
                    } else if (batteryPct < 50.5 && batteryPct > 33.5) {
                        setDrawable(context, R.drawable.battery_3);
                    } else if (batteryPct < 33.5 && batteryPct > 16.5) {
                        setDrawable(context, R.drawable.battery_2);
                    } else if (batteryPct < 16.5 && batteryPct > 5f) {
                        setDrawable(context, R.drawable.battery_1);
                    } else if (batteryPct < 5f && batteryPct > 0f) {
                        setDrawable(context, R.drawable.battery_caution);
                    } else {
                        setDrawable(context, R.drawable.battery_empty);
                    }
                }

            }
        }
    };

    private void setDrawable(Context context, int drawable) {
        batteryImg.setImageDrawable(
                ResourcesCompat.getDrawable(
                        context.getResources(),
                        drawable,
                        null
                )
        );
    }

    private void startBatteryChangedBroadcastReceiver() {
        Log.d(TAG, "startBatteryChangedBroadcastReceiver");
        IntentFilter ifilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        Intent batteryStatus = getApplicationContext().registerReceiver(mBroadcastReceiver, ifilter);
    }



    PowerConnectionReceiver powerConnectionReceiver = null;
    private void startPowerConnectionReceiver() {
        Log.d(TAG, "startPowerConnectionReceiver");
        // PowerConnectionReceiver 객체 생성
        powerConnectionReceiver = new PowerConnectionReceiver();
        IntentFilter filter = new IntentFilter();
        filter.addAction(Intent.ACTION_POWER_CONNECTED);
        filter.addAction(Intent.ACTION_POWER_DISCONNECTED);
        registerReceiver(powerConnectionReceiver, filter);
    }
}
