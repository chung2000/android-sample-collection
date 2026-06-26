package com.example.mywebviewbridge.htcomponent;

import android.util.Log;

public class Body_Tag implements IPayload {
    private static final String TAG = Body_Tag.class.getSimpleName();

    private String pre_tag = "<body%s>%s</body>";

    private String attribute;
    private String payload;
    private String html;

    private Img img;
    private A_Tag a_tag;

    public Body_Tag() {
        setChild();

        setStringHtml();
    }

    @Override
    public void setAttribute() {
        attribute = "";
    }

    @Override
    public String getAttribute() {
        return attribute;
    }

    @Override
    public void setPayload() {
        String imgStringHtml = img.getStringHtml();
        payload = "구글 로고 클릭 이벤트 테스트" +
                "<BR>" +
                a_tag.getStringHtml(imgStringHtml);
        Log.d(TAG, "payload = " + payload);
    }

    @Override
    public String getPayload() {
        return payload;
    }

    @Override
    public void setStringHtml() {
        setAttribute();
        setPayload();

        html = String.format(pre_tag, getAttribute(), getPayload());
        Log.d(TAG, "html = " + html);
    }

    @Override
    public String getStringHtml() {
        return html;
    }





    private void setChild() {
        img = new Img();
        a_tag = new A_Tag();
    }

    public A_Tag getA_tag() {
        return a_tag;
    };
}
