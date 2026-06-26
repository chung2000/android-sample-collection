package com.example.mylibrary;

import android.content.Context;
import android.widget.Toast;

public class SuperStaticToast {
    public static void show(Context c, String s){
        Toast.makeText(c, s, Toast.LENGTH_SHORT).show();
    }
}
