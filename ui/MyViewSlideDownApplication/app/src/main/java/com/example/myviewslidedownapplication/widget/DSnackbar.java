package com.example.myviewslidedownapplication.widget;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;

import com.example.myviewslidedownapplication.R;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

/**
 * 하단 스낵바
 * DSnackbar를 직접 호출해서 사용 가능.
 */
public class DSnackbar {
    private static final String TAG = DSnackbar.class.getSimpleName();

    private static Context context;

    private static DSnackbar dSnackbar = null;
    public  static Snackbar  snackbar  = null;

    private static ViewDataBinding mBinding                 = null;//ActivityMainBinding
    private static ViewDataBinding mCommonInfoLayoutBinding = null;
    private static ViewDataBinding mActivityIntroBinding    = null;
    private static AppCompatActivity mActivity;

    //duration
    public static final int LENGTH_SHORT = Snackbar.LENGTH_SHORT;
    public static final int LENGTH_LONG  = Snackbar.LENGTH_LONG;


    public DSnackbar() {

    }

    public static DSnackbar getInstance() {
        if (dSnackbar == null) {
            dSnackbar = new DSnackbar();
        }
        return dSnackbar;
    }

    public static void setActivity(AppCompatActivity activity) {
        mActivity = activity;
    }

    public static void setBinding(ViewDataBinding binding) {
        mBinding = binding;
        dSnackbar = getInstance();
    }

    public static void setCommonInfoLayoutBinding(ViewDataBinding binding) {
        mCommonInfoLayoutBinding = binding;
        dSnackbar = getInstance();
    }

    public static void setActivityIntroBinding(ViewDataBinding binding) {
        mActivityIntroBinding = binding;
        dSnackbar = getInstance();
    }


    public static Snackbar make(int stringId) {
        dSnackbar = getInstance();
        snackbar = Snackbar.make(dSnackbar.getRoot(), "", Snackbar.LENGTH_LONG);
        String titleText = context.getString(stringId);
        makeLayout(snackbar, titleText);

        return snackbar;
    }

    public static Snackbar make(String titleText) {
        dSnackbar = getInstance();
        snackbar = Snackbar.make(dSnackbar.getRoot(), "", Snackbar.LENGTH_LONG);//기본 layout에는 문자열을 지정하지 않는다.
        makeLayout(snackbar, titleText);//실제 문자열은 내부의 다른 layout에 지정한다.

        return snackbar;
    }

    public static Snackbar make(String titleText, int duration) {
        dSnackbar = getInstance();
        snackbar = Snackbar.make(dSnackbar.getRoot(), "", Snackbar.LENGTH_LONG);
        makeLayout(snackbar, titleText);

//        if (bSnackbar != null) {
//            bSnackbar.setActionTextColor();
//            bSnackbar.setBackgroundColor();
//            bSnackbar.setTextColor();
//            bSnackbar.setGravity();
//        }

        return snackbar;
    }

    public static DSnackbar make(CharSequence titleText, int duration) {
        dSnackbar = getInstance();
        snackbar = Snackbar.make(dSnackbar.getRoot(), "", duration);
        makeLayout(snackbar, titleText.toString());

        return dSnackbar;
    }

    public static DSnackbar make(int stringId, int duration) {
        dSnackbar = getInstance();
        snackbar = Snackbar.make(dSnackbar.getRoot(), "", duration);
        makeLayout(snackbar, context.getString(stringId));

        return dSnackbar;
    }

    public static DSnackbar make(ViewDataBinding binding, int resId) {
        dSnackbar = make(binding, context.getString(resId));
        return dSnackbar;
    }

    public static DSnackbar make(ViewDataBinding binding, String text) {
        dSnackbar = getInstance();
        snackbar = Snackbar.make(binding.getRoot(), "", Snackbar.LENGTH_LONG);
        makeLayout(snackbar, text);

        return dSnackbar;
    }

    public static DSnackbar make(View view, int resId) {
        //Context context = BasicApp.getInstance().getContext();
        return make(view, context.getString(resId));
    }

    public static DSnackbar make(View view, String text) {
        dSnackbar = getInstance();
        snackbar = Snackbar.make(view, "", Snackbar.LENGTH_LONG);
        makeLayout(snackbar, text);

        return dSnackbar;
    }

    /**
     * Snackbar show : Snackbar 열기
     */
    public void show() {
        Logger.d(TAG, "show()");
        if (snackbar != null) {
            snackbar.show();
        }
    }

    /**
     * Snackbar hide : Snackbar 닫기
     */
    public void hide() {
        dismiss();
    }

    public void dismiss() {
        if (snackbar != null) {
            snackbar.dismiss();
        }
    }



    private static void makeLayout(Snackbar snackbar, String titleText) {
        //anchor view
//        BottomLayoutOneBtnBinding mBottomLayoutOneBtnBinding;
//        LayoutInflater inflater = LayoutInflater.from(mActivity);
//        mBottomLayoutOneBtnBinding = DataBindingUtil.inflate(inflater, R.layout.bottom_layout_one_btn, null, false);
//        View view = mBottomLayoutOneBtnBinding.getRoot().findViewById(R.id.btn_layout);
//        snackbar.setAnchorView(view);


        // inflate the custom_snackbar_view created previously
        View customSnackView = getLayoutInflater().inflate(R.layout.custom_dsnackbar_view, null);

        // set the background of the default snackbar as transparent
        snackbar.getView().setBackgroundColor(Color.TRANSPARENT);

        // now change the layout of the snackbar
        Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) snackbar.getView();

        // set padding of the all corners as 0
        snackbarLayout.setPadding(0, 0, 0, 0);

        // add the custom snack bar layout to snackbar layout
        snackbarLayout.addView(customSnackView, 0);

        //스낵바 커스텀 뷰의 문자
        TextView snackbarTextView = (TextView)customSnackView.findViewById(R.id.text);
        snackbarTextView.setText(titleText);


        //기본 스낵바 뷰를 위해서 얻어 오는 뷰
        View snackbarView = snackbar.getView();

        //글자 위치 정렬
        TextView textView = (TextView)snackbarView.findViewById(com.google.android.material.R.id.snackbar_text);
        textView.setTextAlignment(snackbarView.TEXT_ALIGNMENT_CENTER);
        //textView.setText("");

        // Position snackbar at BOTTOM
        FrameLayout.LayoutParams params = (FrameLayout.LayoutParams)snackbarView.getLayoutParams();
        params.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
        params.width = FrameLayout.LayoutParams.WRAP_CONTENT;//FrameLayout.LayoutParams.MATCH_PARENT;
        snackbarView.setLayoutParams(params);
    }

    private static android.view.LayoutInflater getLayoutInflater() {
        LayoutInflater inflater = LayoutInflater.from(mActivity);
        return inflater;
    }

    public ViewDataBinding getBinding() {
        ViewDataBinding binding = null;

        //Context context = BasicApp.getInstance().getContext();
        ActivityManager manager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        List<ActivityManager.RunningTaskInfo> info = manager.getRunningTasks(1);
        ComponentName componentName= info.get(0).topActivity;
        String topActivityName = componentName.getShortClassName().substring(1);
        //화면 상단에 놓여진 activity에 맞춰서 binding을 찾아주는 로직
//        if (!TextUtils.isEmpty(topActivityName)) {
//            if (topActivityName.contains("MainActivity")) {
//                binding = mBinding;
//            } else if(topActivityName.contains(CommonInfoActivity.class.getSimpleName())) {
//                binding = mCommonInfoLayoutBinding;
//            } else if(topActivityName.contains(IntroActivity.class.getSimpleName())) {
//                binding = mActivityIntroBinding;
//            }
//        }
        binding = mBinding;

        return binding;
    }
    public View getRoot() {
        ViewDataBinding binding = getBinding();
        if (binding != null) {
            return binding.getRoot();
        }
        return null;
    }
    public View getRootView() {
        View rootView = mActivity.getWindow().getDecorView().getRootView();
        return rootView;
    }
}
