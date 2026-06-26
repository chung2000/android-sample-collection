package com.example.myviewslidedownapplication;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Toast;

import androidx.databinding.DataBindingUtil;

import com.example.myviewslidedownapplication.databinding.ToastSampleBinding;

public class SampleToast {

    public static Toast createToast(Context context, String message) {
        LayoutInflater inflater = LayoutInflater.from(context);
        ToastSampleBinding binding = DataBindingUtil.inflate(inflater, R.layout.toast_sample, null, false);

//        binding.tvSample.text = message;
//
//        return new Toast(context).apply {
//            setGravity(Gravity.BOTTOM or Gravity.CENTER, 0, 16.toPx());
//            duration = Toast.LENGTH_LONG;
//            view = binding.getRoot();
//        }
        Toast toastView = Toast.makeText(context, binding.tvSample.toString(), Toast.LENGTH_SHORT);
        toastView.setGravity(Gravity.BOTTOM|Gravity.CENTER,0,0);
        toastView.setView(binding.getRoot());
        toastView.show();


//        LayoutInflater inflater = getLayoutInflater();
//        View layout = inflater.inflate(R.layout.toast_board, (ViewGroup) findViewById(R.id.toast_layout_root));
//        TextView textView = layout.findViewById(R.id.textboard);
//        textView.setText(text);
//
//        Toast toastView = Toast.makeText(context, text, Toast.LENGTH_SHORT);
//        toastView.setGravity(Gravity.CENTER,0,0);
//        toastView.setView(layout);
//        toastView.show();

        return toastView;
    }

    //private fun Int.toPx(): Int = (this * Resources.getSystem().displayMetrics.density).toInt();
}
