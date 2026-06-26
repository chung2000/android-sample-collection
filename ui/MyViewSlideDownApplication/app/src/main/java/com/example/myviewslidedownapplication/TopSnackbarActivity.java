package com.example.myviewslidedownapplication;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;

import com.example.myviewslidedownapplication.databinding.ActivityThirdBinding;
import com.example.myviewslidedownapplication.widget.TSnackbarUtils;

import java.util.zip.Inflater;

public class TopSnackbarActivity extends AppCompatActivity {

    ActivityThirdBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setContentView(R.layout.activity_third);
        binding = ActivityThirdBinding.inflate(getLayoutInflater()); // 1
        setContentView(binding.getRoot()); // 2
    }

    public void onSlideViewButtonClick(View view) {
        TSnackbarUtils.make(binding.getRoot(), "테스트").show();
    }
}
