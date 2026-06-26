package com.example.myviewslidedownapplication.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;

import com.example.myviewslidedownapplication.R;

import java.util.List;

public class TSnackbarUtils {
    private static final String TAG = TSnackbarUtils.class.getSimpleName();

    private static Context context;

    private static ViewDataBinding mBinding = null;//ActivityMainBinding
    private static ViewDataBinding mCommonInfoLayoutBinding = null;
    private static AppCompatActivity mActivity;

    /**
     * Using for UI App Interface
     */
    private static TSnackbarUtils mThisTSnackbarUtils = null;
    /**
     * for calling library TSnackBar
     */
    private static TSnackbar mSuperTsnackbar = null;

    private OnClickListener mClickListener = null;

    public static final int LENGTH_INDEFINITE = TSnackbar.LENGTH_INDEFINITE;//-2;
    public static final int LENGTH_SHORT      = TSnackbar.LENGTH_SHORT;     //-1;
    public static final int LENGTH_LONG       = TSnackbar.LENGTH_LONG;      //0;

    private String mTitleText = "";

    public static final int SCREEN_WIDTH = (1280 - 80);// 좌/우 40px씩 들어간다.
    private static final int SCREEN_START_POS_Y = 0;

    private static boolean mIsShowingTrigger = false;

    public static TSnackbarUtils getInstance() {
        if (mThisTSnackbarUtils == null) {
            mThisTSnackbarUtils = new TSnackbarUtils();
        }
        return mThisTSnackbarUtils;
    }

    /**
     * ActivityMainBinding에 붙여야 전체 화면상에서 상단 Snackbar가 나온다.
     * @param binding
     */
    public static void setBinding(ViewDataBinding binding) {
        mBinding = binding;//ActivityMainBinding
        mThisTSnackbarUtils = getInstance();
    }

    public static void setActivity(AppCompatActivity activity) {
        mActivity = activity;
    }

    /**
     * CommonInfoActivity의 binding을 저장하기 위한 값.
     * @param binding
     */
    public static void setCommonInfoLayoutBinding(ViewDataBinding binding) {
        mCommonInfoLayoutBinding = binding;
        mThisTSnackbarUtils = getInstance();
    }

    public static void setSecondMainActivityBinding(ViewDataBinding binding) {

    }
    public static void setSecondCommonInfoLayoutBinding(ViewDataBinding binding) {

    }

    private TSnackbarUtils() {

    }

    //TI trigger 영역을 터치/(드래그?)했을때 보여주는 상단스낵바를 위하여.
    //출력된 문자열이 없으면 출력안함.
    public static TSnackbarUtils make() {
        if (mThisTSnackbarUtils != null) {
            String titleText = mThisTSnackbarUtils.getText();
            if (!titleText.isEmpty()) {
                mSuperTsnackbar = TSnackbar.make(mThisTSnackbarUtils.getRoot(), titleText, TSnackbar.LENGTH_LONG);
            }

            mThisTSnackbarUtils.setTextColor();
            mThisTSnackbarUtils.setGravity();
            mThisTSnackbarUtils.setCallback(mThisTSCallback);
        }

        return mThisTSnackbarUtils;
    }

    public static TSnackbarUtils make(String titleText) {
        if (mThisTSnackbarUtils != null) {
            if (!titleText.isEmpty()) {
                mThisTSnackbarUtils.setText(titleText);
            }
        }

        mSuperTsnackbar = TSnackbar.make(mThisTSnackbarUtils.getRoot(), titleText, TSnackbar.LENGTH_LONG);
        if (mThisTSnackbarUtils != null) {
            //mThisTSnackbarUtils.setActionTextColor();
            mThisTSnackbarUtils.setTextColor();
            mThisTSnackbarUtils.setGravity();
            mThisTSnackbarUtils.setCallback(mThisTSCallback);
        }

        return mThisTSnackbarUtils;
    }

    public static TSnackbarUtils make(int resId) {
        //Context context = BasicApp.getInstance().getContext();
        return make(context.getString(resId));
    }

    public static TSnackbarUtils make(ViewDataBinding binding, int resId) {
        //Context context = BasicApp.getInstance().getContext();
        return make(binding, context.getString(resId));
    }

    /**
     * commonModule의 fragment에서 사용. AlertUtil로 호출되는 Fragment들에 사용.<BR>
     * <BR>
     * SecondMainActivity, SecondCommonInfoActivity의 mBinding을 매개변수로 넘겨주면
     * dual screen에서도 사용은 할수 있을 것.
     * <BR>
     * @param binding 매개변수로 직접 받을 Activity들의 mBinding
     * @param titleText 상단스낵바에 표현될 문구
     * @return
     */
    public static TSnackbarUtils make(ViewDataBinding binding, String titleText) {
        if (mThisTSnackbarUtils != null) {
            if (!titleText.isEmpty()) {
                mThisTSnackbarUtils.setText(titleText);
            }
        }

        mSuperTsnackbar = TSnackbar.make(binding.getRoot(), titleText, TSnackbar.LENGTH_LONG);
        if (mThisTSnackbarUtils != null) {
            //mThisTSnackbarUtils.setActionTextColor();
            mThisTSnackbarUtils.setTextColor();
            mThisTSnackbarUtils.setGravity();
        }

        return mThisTSnackbarUtils;
    }

    public static TSnackbarUtils make(View view, int resId) {
        //Context context = BasicApp.getInstance().getContext();
        return make(view, context.getString(resId));
    }

    public static TSnackbarUtils make(View view, String titleText) {
        mThisTSnackbarUtils = getInstance();
        mSuperTsnackbar = TSnackbar.make(view, titleText, TSnackbar.LENGTH_LONG);
        if (mThisTSnackbarUtils != null) {
            //mThisTSnackbarUtils.setActionTextColor();
            mThisTSnackbarUtils.setTextColor();
            mThisTSnackbarUtils.setGravity();
        }

        return mThisTSnackbarUtils;
    }

    public static TSnackbarUtils make(@NonNull CharSequence text, @TSnackbar.Duration int duration) {
        mSuperTsnackbar = TSnackbar.make(mThisTSnackbarUtils.getRoot(), text, duration);
        if (mThisTSnackbarUtils != null) {
            //mThisTSnackbarUtils.setActionTextColor();
            mThisTSnackbarUtils.setTextColor();
            mThisTSnackbarUtils.setGravity();
        }

        return mThisTSnackbarUtils;
    }

    public static TSnackbarUtils make(int resId, OnClickListener listener) {
        //Context context = BasicApp.getInstance().getContext();
        return make(context.getString(resId), listener);
    }

    public static TSnackbarUtils make(String titleText, OnClickListener listener) {
        mSuperTsnackbar = TSnackbar.make(mThisTSnackbarUtils.getRoot(), titleText, TSnackbar.LENGTH_LONG);

        if (mThisTSnackbarUtils != null) {
            //mThisTSnackbarUtils.setActionTextColor();
            mThisTSnackbarUtils.setTextColor();
            mThisTSnackbarUtils.setGravity();
            mThisTSnackbarUtils.setListener(listener);
        }

        return mThisTSnackbarUtils;
    }

    /**
     * commonModule의 fragment에서 사용. AlertUtil로 호출되는 Fragment들에 사용.
     * (deprecated 예정 : binding 파라미터 없어도 됨)
     * @param binding
     * @param resId
     * @param listener
     * @return
     */
    public static TSnackbarUtils make(ViewDataBinding binding, int resId, OnClickListener listener) {
        //Context context = BasicApp.getInstance().getContext();
        return make(binding, context.getString(resId), listener);
    }

    public static TSnackbarUtils make(ViewDataBinding binding, String titleText, OnClickListener listener) {
        mSuperTsnackbar = TSnackbar.make(binding.getRoot(), titleText, TSnackbar.LENGTH_LONG);

        if (mThisTSnackbarUtils != null) {
            //mThisTSnackbarUtils.setActionTextColor();
            mThisTSnackbarUtils.setTextColor();
            mThisTSnackbarUtils.setGravity();

            //TSnackbar 확장 예) 버튼 확장
            //mTitleText = titleText;
            mThisTSnackbarUtils.setListener(listener);
        }

        return mThisTSnackbarUtils;
    }


    public TSnackbarUtils setText(int resId) {
        //Context context = BasicApp.getInstance().getContext();
        return setText(context.getString(resId));
    }

    public TSnackbarUtils setText(String text) {
        mTitleText = text;

        return mThisTSnackbarUtils;
    }

    public String getText() {
        return mTitleText;
    }

    public static String getTitleText() {
        return mThisTSnackbarUtils.mTitleText;
    }
    private void setTitleText(String text) {
        if (getTextView() != null) {
            getTextView().setText(text);
        }
    }

    /**
     *
     * @param duration 스낵바의 출력기간을 설정하는 값
     * @return
     *
     * 예)  HTSnackbar.make("배송이 완료되었습니다.\n반품한 물품이 있으니 확인해 주세요.")
     *                .setDuration(HTSnackbar.LENGTH_INDEFINITE)
     *                .show();
     */
    public TSnackbarUtils setDuration(int duration) {
        if (mSuperTsnackbar != null) {
            mSuperTsnackbar.setDuration(duration);
        }

        return mThisTSnackbarUtils;
    }

    /**
     * timer 돌아가는 스낵바를 위해서
     */
    public TSnackbarUtils setTimer(int timeMs) {
        if (mSuperTsnackbar != null) {
            mSuperTsnackbar.setTimer(timeMs);
        }

        return mThisTSnackbarUtils;
    }
    //타이머 콜백을 위하여
    public TSnackbarUtils setTimer(int timeMs, OnTimerListener onTimerListener) {
        if (mSuperTsnackbar != null) {
            mSuperTsnackbar.setTimer(timeMs, onTimerListener);
        }

        return mThisTSnackbarUtils;
    }

    public int getTimer() {
        if (mSuperTsnackbar != null) {
            return mSuperTsnackbar.getTimer();
        }
        return TSnackbar.TSNACBAR_TIMER_NONE;
    }
    public boolean hasTimer() {
        if (mSuperTsnackbar != null) {
            return mSuperTsnackbar.hasTimer();
        }
        return false;
    }

    public TSnackbarUtils killTimer() {
        if (mSuperTsnackbar != null) {
            mSuperTsnackbar.killTimer();
        }

        return mThisTSnackbarUtils;
    }

    //not used
    public TSnackbarUtils setAction(CharSequence text, final View.OnClickListener listener) {
        if (mSuperTsnackbar != null) {
            mSuperTsnackbar.setAction(text, listener);
        }

        return mThisTSnackbarUtils;
    }


    /**
     * TSnacbar show : TSnacbar 열기
     */
    public void show() {
        Logger.d(TAG, "show()");
        if (mSuperTsnackbar != null) {
            mSuperTsnackbar.show();
        }
    }

    public void show(boolean isSpeak) {
        if (isSpeak) {
            showAndSpeak();
        } else {
            show();
        }
    }

    //TI 출력할때, TTS speak을 같이 한다. //기존 함수 대신에 테스트용.
    public void talkshow() {
        Logger.d(TAG, "talkshow() " + getText());
        if (mSuperTsnackbar != null) {
            //speak 처리 //eventbus를 통해서 app module로 발화할 문자열과 함께 이벤트를 던진다.
            //RobotEventManager.getInstance().getEventBus().post(new TIEvents.DoSpeak(getText()));
            mSuperTsnackbar.show();
        }
    }

    //TODO
    //이건 사용 안하려나.....
    public void show(String ttsText) {
        Logger.d(TAG, "show() " + ttsText);//String ttsText, String stringName
        if (mSuperTsnackbar != null) {
            //speak 처리
            //DeliveryTTSManager.getInstance().speak(ttsText, SystemUtil.getStringName(ttsText));
            mSuperTsnackbar.show();
        }
    }

    public void showAndSpeak() {
        Logger.d(TAG, "show Speak " + getText());
        if (mSuperTsnackbar != null) {
            //speak 처리
            //DeliveryTTSManager.getInstance().speak(mThisTSnackbarUtils.mTitleText, SystemUtil.getStringName(mThisTSnackbarUtils.mTitleText));
            mSuperTsnackbar.show();
        }
    }

    public boolean isShown() {
        if (mSuperTsnackbar != null) {
            return mSuperTsnackbar.isShown();
        }
        return false;
    }

    /**
     * TSnacbar hide : TSnacbar 닫기
     */
    public static void hide() {
        if (mThisTSnackbarUtils != null) {
            mThisTSnackbarUtils.dismiss();
        }
    }

    public void dismiss() {
        if (mSuperTsnackbar != null) {
            mSuperTsnackbar.dismiss();
            mSuperTsnackbar.killTimer();
        }
    }

    private static TSnackbar.Callback tScallback = null;
    public void interCallback(TSnackbar.Callback callback) {
        tScallback = callback;
    }

    private static TSnackbar.Callback mThisTSCallback = new TSnackbar.Callback() {
        @Override
        public void onDismissed(TSnackbar snackbar, int event) {
            super.onDismissed(snackbar, event);
            Logger.d(TAG, "mThisTSCallback onDismissed");

            setTriggerVisibility(View.VISIBLE);
            if (tScallback != null) {
                tScallback.onDismissed(snackbar, event);
                tScallback = null;
            }
        }

        @Override
        public void onShown(TSnackbar snackbar) {
            super.onShown(snackbar);
            Logger.d(TAG, "mThisTSCallback onShown");
            if (tScallback != null) {
                tScallback.onShown(snackbar);
            }
            setTriggerVisibility(View.GONE);
        }
    };

    public TSnackbarUtils setCallback(TSnackbar.Callback callback) {
        if (mThisTSCallback != callback) {
            interCallback(callback);
        }
        if (mSuperTsnackbar != null) {
            mSuperTsnackbar.setCallback(mThisTSCallback);
        }
        return mThisTSnackbarUtils;
    }

    //내부 함수
//    private void setActionTextColor(@ColorInt int color) {
//        if (mSuperTsnackbar != null) {
//            mSuperTsnackbar.setActionTextColor(color);
//        }
//    }
//    public void setActionTextColor() {
//        setActionTextColor(Color.LTGRAY);
//    }

    private void setTextColor(@ColorInt int color) {
        if (getTextView() != null) {
            getTextView().setTextColor(color);
        }
    }
    private void setTextColor() {
        setTextColor(Color.WHITE);//텍스트 : 하얀색
    }

    private void setGravity(int gravity) {
        if (getTextView() != null) {
            getTextView().setGravity(gravity);
        }
    }
    private void setGravity() {
        setGravity(View.TEXT_ALIGNMENT_GRAVITY);//가운데 정렬
    }

    public TSnackbarUtils setListener(OnClickListener listener) {
        Logger.d(TAG, "setListener");

        mClickListener = listener;

        if (listener != null) {
            getView().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Logger.d(TAG, "setListener to onClick : 스낵바 버튼 클릭");
                    if (mClickListener != null) {
                        mClickListener.onClick();
                        mClickListener = null;
                    }
                    if (mSuperTsnackbar != null) {
                        mSuperTsnackbar.killTimer();
                    }
                    dismiss();
                }
            });
        }

        return mThisTSnackbarUtils;
    }
    public OnClickListener getListener() {
        return mClickListener;
    }

    private View getView() {
        if (mSuperTsnackbar == null) {
            return null;
        }

        View view = mSuperTsnackbar.getView();
        if (view == null) {
            return null;
        }

        return view;
    }

    private TextView getTextView() {
        if (mSuperTsnackbar == null) {
            return null;
        }

        View view = getView();
        if (view == null) {
            return null;
        }
        return (TextView) view.findViewById(R.id.snackbar_text);
    }

    private ImageView getTimerView() {
        if (mSuperTsnackbar == null) {
            return null;
        }

        View view = getView();
        if (view == null) {
            return null;
        }

        return null;//(ImageView) view.findViewById(R.id.snackbar_timerCountImage);
    }



    public ViewDataBinding getBinding() {
        ViewDataBinding binding = null;

        //Context context = BasicApp.getInstance().getContext();
        ActivityManager manager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        List<ActivityManager.RunningTaskInfo> info = manager.getRunningTasks(1);
        ComponentName componentName= info.get(0).topActivity;
        String topActivityName = componentName.getShortClassName().substring(1);
        if (!TextUtils.isEmpty(topActivityName)) {
//            if (topActivityName.contains("MainActivity")) {
//                binding = mBinding;
//            } else if(topActivityName.contains(CommonInfoActivity.class.getSimpleName())) {
//                binding = mCommonInfoLayoutBinding;
//            } else {
//                binding = mBinding; // 임시 코드 (Runtime Exception 발생)
//            }
        }

        return binding;
    }
    public View getRoot() {
        ViewDataBinding binding = getBinding();
        if (binding != null) {
            return binding.getRoot();
        }
        return null;
    }

    public interface OnClickListener {
        void onClick();
    }

    public interface OnTimerListener {
        void OnTimerExpired();
    }


    //====================================================================================
    //====================================================================================
    //슬라이드 가로 폭
    private static int mNarrowWidth = 0;
    private static int mWideWidth = 0;

    //private static TiTriggerLayoutBinding mTriggerLayout;
    private static Button mTriggerButton;
    private static int mVisibility = View.VISIBLE;

    //Will be No Usage
    public static void showWideDown() {
        Logger.d(TAG, "showWideDown");

        if (mThisTSnackbarUtils != null) {
            mThisTSnackbarUtils.setCallback(new TSnackbar.Callback() {
                @Override
                public void onDismissed(TSnackbar snackbar, int event) {
                    super.onDismissed(snackbar, event);
                    setTriggerVisibility(View.VISIBLE);
                    slideNarrow(mTriggerButton, SCREEN_WIDTH, mNarrowWidth);
                }
            });
        }
        View triggerBtn = TSnackbarUtils.getTriggerButton();
        startAnimationWide(triggerBtn.getWidth(), SCREEN_WIDTH);
    }

    public static void startAnimationWide(String title, View view, int narrowWidth, int wideWidth, OnClickListener listener) {
        mNarrowWidth = narrowWidth;
        mWideWidth = wideWidth;

        slideWide(title, view, narrowWidth, wideWidth, listener);
    }

    public static void startAnimationWide(int narrowWidth, int wideWidth) {
        mNarrowWidth = narrowWidth;
        mWideWidth = wideWidth;

        slideWide(narrowWidth, wideWidth);
    }

    //No Usage now
    private static void slideWide(String title, View view, int currentWidth, int newWidth, OnClickListener listener) {
        Logger.d(TAG, "slideWide currentWidth= " + currentWidth + ", newWidth= " + newWidth);

        ValueAnimator slideAnimator = ValueAnimator
                .ofInt(currentWidth, newWidth)
                .setDuration(500);

        /* We use an update listener which listens to each tick
         * and manually updates the height of the view  */

        slideAnimator.addUpdateListener(animation1 -> {
            Integer value = (Integer) animation1.getAnimatedValue();
            view.getLayoutParams().width = value.intValue();
            view.requestLayout();
        });

        /*  We use an animationSet to play the animation  */

        AnimatorSet animationSet = new AnimatorSet();
        animationSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animationSet.play(slideAnimator);
        animationSet.start();
        animationSet.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) {

            }

            @Override
            public void onAnimationEnd(Animator animation) {
                Logger.d(TAG, "slideWide : onAnimationEnd");
                setTriggerVisibility(View.GONE);
            }

            @Override
            public void onAnimationCancel(Animator animation) {

            }

            @Override
            public void onAnimationRepeat(Animator animation) {

            }
        });
    }

    //No Usage now
    private static void slideWide(int currentWidth, int newWidth) {
        Logger.d(TAG, "slideWide currentWidth= " + currentWidth + ", newWidth= " + newWidth);

        View view = mTriggerButton;

        ValueAnimator slideAnimator = ValueAnimator
                .ofInt(currentWidth, newWidth)
                .setDuration(500);

        /* We use an update listener which listens to each tick
         * and manually updates the height of the view  */

        slideAnimator.addUpdateListener(animation1 -> {
            Integer value = (Integer) animation1.getAnimatedValue();
            view.getLayoutParams().width = value.intValue();
            view.requestLayout();
        });

        /*  We use an animationSet to play the animation  */

        AnimatorSet animationSet = new AnimatorSet();
        animationSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animationSet.play(slideAnimator);
        animationSet.start();
        animationSet.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) {

            }

            @Override
            public void onAnimationEnd(Animator animation) {
                Logger.d(TAG, "slideWide : onAnimationEnd");
                if (mThisTSnackbarUtils != null) {
                    mThisTSnackbarUtils.show();
                }
//                if (mTriggerLayout != null) {
//                    mTriggerLayout.getRoot().setVisibility(View.GONE);
//                }
            }

            @Override
            public void onAnimationCancel(Animator animation) {

            }

            @Override
            public void onAnimationRepeat(Animator animation) {

            }
        });
    }

    public static void slideNarrow(View view, int currentWidth, int newWidth) {
        Logger.d(TAG, "slideNarrow currentWidth= " + currentWidth + ", newWidth= " + newWidth);

        ValueAnimator slideAnimator = ValueAnimator
                .ofInt(currentWidth, newWidth)
                .setDuration(500);

        /* We use an update listener which listens to each tick
         * and manually updates the height of the view  */

        slideAnimator.addUpdateListener(animation1 -> {
            Integer value = (Integer) animation1.getAnimatedValue();
            view.getLayoutParams().width = value.intValue();
            view.requestLayout();
        });

        /*  We use an animationSet to play the animation  */

        AnimatorSet animationSet = new AnimatorSet();
        animationSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animationSet.play(slideAnimator);
        animationSet.start();
    }

//    public static void setTriggerLayout(TiTriggerLayoutBinding triggerLayout) {
//        mTriggerLayout = triggerLayout;
//    }
//    public static TiTriggerLayoutBinding getTriggerLayout() {
//        return mTriggerLayout;
//    }

    /**
     * Button을 MainActivity에서 할당 받는다.
     * @param button
     */
//    public static void setTriggerButton(Button button) {
//        mTriggerButton = button;
//    }
    public static Button getTriggerButton() {
        return mTriggerButton;
    }

    public static void setTriggerVisibility(int visibility) {
        setVisibility(visibility);
    }
    public static void setVisibility(int visibility) {
        Logger.d(TAG, "mTriggerLayout setVisibility = " + visibility);
        mVisibility = visibility;
//        if (mTriggerLayout != null && mTriggerLayout.getRoot() != null) {
//            mTriggerLayout.getRoot().setVisibility(visibility);
//        }
    }
    public static int isVisibility() {
        return mVisibility;
    }

    public static void triggerHide() {
//        Logger.d(TAG, "mThisTSnackbarUtils triggerHide");
//        if (mThisTSnackbarUtils != null) {
//            mThisTSnackbarUtils.setText("");
//            mThisTSnackbarUtils.setTriggerVisibility(View.GONE);
//        }
    }
    //====================================================================================
    //====================================================================================
}
