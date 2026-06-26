package com.example.mywebviewbridge.htcomponent;

import android.util.Log;

public class Html implements IPayload {
    private static final String TAG = Html.class.getSimpleName();

    private String pre_tag = "<html>%s</html>";

    private String attribute;
    private String payload;
    private String html;

    private Head head;
    private Body_Tag body_tag;

    public Html() {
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
        payload = head.getStringHtml() + body_tag.getStringHtml();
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
        head = new Head();
        body_tag = new Body_Tag();
    }

    public Body_Tag getBody_tag() {
        return body_tag;
    };
}
