package com.example.mywebviewbridge.htcomponent;

import android.util.Log;

public class A_Tag implements IPayload {
    private static final String TAG = A_Tag.class.getSimpleName();

    private String pre_tag = "<a %s>%s</a>";

    //<a href="http://www.tcpschool.com">티씨피스쿨 사이트로 이동!</a>
    private String attribute;
    private String payload;
    private String html;

    private String href;
    private String target;
    private String text;

    public A_Tag() {
        setStringHtml();
    }

    public A_Tag(String payload) {
        setStringHtml(payload);
    }

    @Override
    public void setAttribute() {
        href = "href=\"" + "https://www.google.co.kr" + "\"";
        target = "";//"" target=\"" + "_blank" + "\"";

        attribute = href + target;
    }

    @Override
    public String getAttribute() {
        return attribute;
    }

    @Override
    public void setPayload() {
        text = "구글 링크";
        if (payload == null) payload = text;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    @Override
    public String getPayload() {
        return payload;
    }

    @Override
    public void setStringHtml() {
        setAttribute();
        setPayload();

        html = String.format(pre_tag, attribute, payload);
        Log.d(TAG, "html = " + html);
    }

    public void setStringHtml(String payload) {
        setAttribute();
        setPayload(payload);

        html = String.format(pre_tag, attribute, payload);
        Log.d(TAG, "html = " + html);
    }

    @Override
    public String getStringHtml() {
        return html;
    }

    public String getStringHtml(String payload) {
        html = String.format(pre_tag, attribute, payload);
        return html;
    }
}
