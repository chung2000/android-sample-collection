package com.example.myfabapplication;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Handler;
import android.util.Log;
import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.myfabapplication.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = MainActivity.class.getSimpleName();

    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;

    private Context mContext;

    private boolean isWide = false;
    private int mMeasureWidth = 0;
    private int mMeasureHeight = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        mContext = this;

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);

        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAnchorView(R.id.fab)
                        .setAction("Action", null).show();
            }
        });

        binding.exFab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d(TAG, "exFab onClick");
                //Toast.makeText(mContext, "exFab onClick", Toast.LENGTH_SHORT).show();
                startAnimation();
            }
        });

        binding.fabAnchor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d(TAG, "fabAnchor onClick");
                Toast.makeText(mContext, "fabAnchor onClick", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }

    private static int DURATION = 125;//150;//300;
    private void startAnimation() {
        if (!isWide) {
            startAnimationExpand();
        } else {
            startAnimationCollapse();
        }
    }

    private void startAnimationExpand() {
        startAnimationExpandWidth();
    }

    private void startAnimationCollapse() {
        startAnimationCollapseHeight();
    }

    private void startAnimationExpandWidth() {
        int width = 0;
        if (!isWide) {
            mMeasureWidth = binding.exFab.getMeasuredWidth();
            mMeasureHeight = binding.exFab.getMeasuredHeight();
            Log.d(TAG, "mMeasureWidth : " + mMeasureWidth);
            Log.d(TAG, "mMeasureHeight : " + mMeasureHeight);

            width = binding.exFab.getMeasuredWidth() + 400;
        } else {
            width = mMeasureWidth;
        }

        ValueAnimator anim = ValueAnimator.ofInt(binding.exFab.getMeasuredWidth(), width);
        anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int val = (Integer) valueAnimator.getAnimatedValue();
                ViewGroup.LayoutParams layoutParams = binding.exFab.getLayoutParams();
                layoutParams.width = val;
                binding.exFab.setLayoutParams(layoutParams);
            }
        });
        anim.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(@NonNull Animator animator) {

            }

            @Override
            public void onAnimationEnd(@NonNull Animator animator) {
                startAnimationExpandHeight();
            }

            @Override
            public void onAnimationCancel(@NonNull Animator animator) {

            }

            @Override
            public void onAnimationRepeat(@NonNull Animator animator) {

            }
        });
        anim.setDuration(DURATION);
        anim.start();
    }

    private void startAnimationExpandHeight() {
        int height = 0;
        if (!isWide) {
            height = binding.exFab.getMeasuredHeight() + 400;
        } else {
            height = mMeasureHeight;
        }

        ValueAnimator anim = ValueAnimator.ofInt(binding.exFab.getMeasuredHeight(), height);
        anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int val = (Integer) valueAnimator.getAnimatedValue();
                ViewGroup.LayoutParams layoutParams = binding.exFab.getLayoutParams();
                layoutParams.height = val;
                binding.exFab.setLayoutParams(layoutParams);
            }
        });
        anim.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(@NonNull Animator animator) {

            }

            @Override
            public void onAnimationEnd(@NonNull Animator animator) {
                onAnimationExpandEnded();
            }

            @Override
            public void onAnimationCancel(@NonNull Animator animator) {

            }

            @Override
            public void onAnimationRepeat(@NonNull Animator animator) {

            }
        });
        anim.setDuration(DURATION);
        anim.start();
    }

    private void onAnimationExpandEnded() {
        isWide = !isWide;
        if (!isWide) return;

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                startAnimationCollapse();
            }
        }, 3000);
    }



    private void startAnimationCollapseHeight() {
        int height = 0;
        if (!isWide) {
            height = binding.exFab.getMeasuredHeight() - 400;
        } else {
            height = mMeasureHeight;
        }

        ValueAnimator anim = ValueAnimator.ofInt(binding.exFab.getMeasuredHeight(), binding.exFab.getMeasuredHeight() - 400);
        anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int val = (Integer) valueAnimator.getAnimatedValue();
                ViewGroup.LayoutParams layoutParams = binding.exFab.getLayoutParams();
                layoutParams.height = val;
                binding.exFab.setLayoutParams(layoutParams);
            }
        });
        anim.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(@NonNull Animator animator) {

            }

            @Override
            public void onAnimationEnd(@NonNull Animator animator) {
                startAnimationCollapseWidth();
            }

            @Override
            public void onAnimationCancel(@NonNull Animator animator) {

            }

            @Override
            public void onAnimationRepeat(@NonNull Animator animator) {

            }
        });
        anim.setDuration(DURATION);
        anim.start();
    }

    private void startAnimationCollapseWidth() {
        int width = 0;
        if (!isWide) {
            width = binding.exFab.getMeasuredWidth() - 400;
        } else {
            width = mMeasureWidth;
        }

        ValueAnimator anim = ValueAnimator.ofInt(binding.exFab.getMeasuredWidth(), width);
        anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int val = (Integer) valueAnimator.getAnimatedValue();
                ViewGroup.LayoutParams layoutParams = binding.exFab.getLayoutParams();
                layoutParams.width = val;
                binding.exFab.setLayoutParams(layoutParams);
            }
        });
        anim.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(@NonNull Animator animator) {

            }

            @Override
            public void onAnimationEnd(@NonNull Animator animator) {
                onAnimationCollpaseEnded();
            }

            @Override
            public void onAnimationCancel(@NonNull Animator animator) {

            }

            @Override
            public void onAnimationRepeat(@NonNull Animator animator) {

            }
        });
        anim.setDuration(DURATION);
        anim.start();
    }

    private void onAnimationCollpaseEnded() {
        isWide = !isWide;
    }
}