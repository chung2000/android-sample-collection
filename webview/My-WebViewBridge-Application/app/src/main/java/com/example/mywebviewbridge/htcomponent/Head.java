package com.example.mywebviewbridge.htcomponent;

import android.util.Log;

public class Head implements IPayload {
    private static final String TAG = Head.class.getSimpleName();

    private String pre_tag = "<head>%s</head>";

    private String attribute;
    private String payload;
    private String html;

    private Meta meta;
    private Title title;

    public Head() {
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
        payload = meta.getStringHtml() + title.getStringHtml();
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

        html = String.format(pre_tag, getPayload());
    }

    @Override
    public String getStringHtml() {
        return html;
    }



    private void setChild() {
        meta = new Meta();
        title = new Title();
    }
}
