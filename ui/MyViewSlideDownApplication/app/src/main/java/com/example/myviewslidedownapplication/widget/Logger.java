package com.example.myviewslidedownapplication.widget;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class Logger {

    public static int d(@Nullable String tag, @NonNull String msg) {
        return Log.d(tag, msg);
    }

//    public static int d(@android.annotation.Nullable String tag, @android.annotation.Nullable String msg, @android.annotation.Nullable Throwable tr) {
//        //throw new RuntimeException("Stub!");
//    }
}
