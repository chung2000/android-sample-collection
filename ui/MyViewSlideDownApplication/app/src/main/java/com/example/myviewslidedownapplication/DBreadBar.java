package com.example.myviewslidedownapplication;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import com.example.myviewslidedownapplication.databinding.DialogGoodBinding;
import com.example.myviewslidedownapplication.databinding.ToastSampleBinding;

public class DBreadBar {

    private static Toast mGoodToast;

    private static ObjectAnimator mObjectAnimator;

    //View view;

//    public DBreadBar(int animationFadeInDuration, int animationFadeOutDuration, int animationSlideDuration, TimeInterpolator animationSlideInterpolator, TimeInterpolator animationScaleInterpolator) {
//        this.animationFadeInDuration = animationFadeInDuration;
//        this.animationFadeOutDuration = animationFadeOutDuration;
//        this.animationSlideDuration = animationSlideDuration;
//        this.animationSlideInterpolator = animationSlideInterpolator;
//        this.animationScaleInterpolator = animationScaleInterpolator;
//    }

    public static void showGoodToast(Context context) {
        if (mGoodToast == null) {
            mGoodToast = new Toast(context);
            mGoodToast.setGravity(Gravity.CENTER, 0, 0);
            mGoodToast.setDuration(Toast.LENGTH_LONG);

            //View view = LayoutInflater.from(context).inflate(R.layout.dialog_good, null, false);
            //AppCompatTextView textView = view.findViewById(R.id.tvMessage);
            LayoutInflater inflater = LayoutInflater.from(context);
            DialogGoodBinding binding = DataBindingUtil.inflate(inflater, R.layout.dialog_good, null, false);
            TextView textView = binding.tvMessage;

            //mObjectAnimator = ObjectAnimator.ofFloat(binding.dialogLayout, "rotation", 5000);
            //Float height = new Float(view.getHeight());
            mObjectAnimator = ObjectAnimator.ofFloat(binding.dialogLayout, "translationY", (float) -40f/*height.floatValue()*/);
            //mObjectAnimator = ObjectAnimator.ofFloat(binding.dialogLayout, "translationY", -40.0f);
            mObjectAnimator.setInterpolator(new LinearInterpolator());
            mObjectAnimator.setDuration(30000);
            mGoodToast.setGravity(Gravity.BOTTOM|Gravity.CENTER /*Gravity.FILL*/, 0, 0);
            mGoodToast.setView(binding.getRoot());
            //mGoodToast.getView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);//토스트가 시스템 상태 표시줄 아래에 배치되도록 설정
        }

        if (!mObjectAnimator.isRunning()) {
            mObjectAnimator.start();
        }

        mGoodToast.show();
    }


//    private static final boolean USE_OFFSET_API =
//            (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN)
//                    && (Build.VERSION.SDK_INT <= Build.VERSION_CODES.KITKAT);
//
//    private final int animationFadeInDuration;
//    private final int animationFadeOutDuration;
//    private final int animationSlideDuration;
//    private final TimeInterpolator animationSlideInterpolator;
//    private final TimeInterpolator animationScaleInterpolator;
//
//    private void startSlideInAnimation() {
//        final int translationYBottom = getTranslationYBottom();
//        if (USE_OFFSET_API) {
//            ViewCompat.offsetTopAndBottom(view, translationYBottom);
//        } else {
//            view.setTranslationY(translationYBottom);
//        }
//
//        ValueAnimator animator = new ValueAnimator();
//        animator.setIntValues(translationYBottom, 0);
//        animator.setInterpolator(animationSlideInterpolator);
//        animator.setDuration(animationSlideDuration);
//        animator.addListener(
//                new AnimatorListenerAdapter() {
//                    @Override
//                    public void onAnimationStart(Animator animator) {
//                        //contentViewCallback.animateContentIn(animationSlideDuration - animationFadeInDuration, animationFadeInDuration);
//                    }
//
//                    @Override
//                    public void onAnimationEnd(Animator animator) {
//                        //onViewShown();
//                    }
//                });
//        animator.addUpdateListener(
//                new ValueAnimator.AnimatorUpdateListener() {
//                    private int previousAnimatedIntValue = translationYBottom;
//
//                    @Override
//                    public void onAnimationUpdate(@NonNull ValueAnimator animator) {
//                        int currentAnimatedIntValue = (int) animator.getAnimatedValue();
//                        if (USE_OFFSET_API) {
//                            // On JB/KK versions of the platform sometimes View.setTranslationY does not
//                            // result in layout / draw pass
//                            ViewCompat.offsetTopAndBottom(
//                                    view, currentAnimatedIntValue - previousAnimatedIntValue);
//                        } else {
//                            view.setTranslationY(currentAnimatedIntValue);
//                        }
//                        previousAnimatedIntValue = currentAnimatedIntValue;
//                    }
//                });
//        animator.start();
//    }
//
//    private void startSlideOutAnimation(final int event) {
//        ValueAnimator animator = new ValueAnimator();
//        animator.setIntValues(0, getTranslationYBottom());
//        animator.setInterpolator(animationSlideInterpolator);
//        animator.setDuration(animationSlideDuration);
//        animator.addListener(
//                new AnimatorListenerAdapter() {
//                    @Override
//                    public void onAnimationStart(Animator animator) {
//                        //contentViewCallback.animateContentOut(0, animationFadeOutDuration);
//                    }
//
//                    @Override
//                    public void onAnimationEnd(Animator animator) {
//                        //onViewHidden(event);
//                    }
//                });
//        animator.addUpdateListener(
//                new ValueAnimator.AnimatorUpdateListener() {
//                    private int previousAnimatedIntValue = 0;
//
//                    @Override
//                    public void onAnimationUpdate(@NonNull ValueAnimator animator) {
//                        int currentAnimatedIntValue = (int) animator.getAnimatedValue();
//                        if (USE_OFFSET_API) {
//                            // On JB/KK versions of the platform sometimes View.setTranslationY does not
//                            // result in layout / draw pass
//                            ViewCompat.offsetTopAndBottom(
//                                    view, currentAnimatedIntValue - previousAnimatedIntValue);
//                        } else {
//                            view.setTranslationY(currentAnimatedIntValue);
//                        }
//                        previousAnimatedIntValue = currentAnimatedIntValue;
//                    }
//                });
//        animator.start();
//    }
//
//    private int getTranslationYBottom() {
//        int translationY = view.getHeight();
//        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
//        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
//            translationY += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
//        }
//        return translationY;
//    }
}
