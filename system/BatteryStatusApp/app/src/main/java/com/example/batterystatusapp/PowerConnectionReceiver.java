package com.example.batterystatusapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

public class PowerConnectionReceiver extends BroadcastReceiver {
    private final String TAG = PowerConnectionReceiver.class.getSimpleName();

    @Override
    public void onReceive(Context context, Intent intent) {
        if(intent.getAction().equals(Intent.ACTION_POWER_CONNECTED)) { // 충전기 연결 action 을 받은 경우
            Log.d(TAG, "onReceive: action = " + intent.getAction());
            Toast.makeText(context, "충전기가 연결되었습니다", Toast.LENGTH_SHORT).show();
        }else if(intent.getAction().equals(Intent.ACTION_POWER_DISCONNECTED)) { // 충전기 해제 action 을 받은 경우
            Log.d(TAG, "onReceive: action = " + intent.getAction());
            Toast.makeText(context, "충전기가 해제되었습니다", Toast.LENGTH_SHORT).show();
        }

    }
}
