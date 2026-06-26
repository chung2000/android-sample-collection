package com.example.mywebviewbridge.htcomponent;

public class HTag implements IPayload {
    //private String pre_tag = "<HTag>%s</HTag>";

    private String attribute;
    private String payload;
    private String html;

    public HTag() {
        setAttribute();
        setPayload();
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
        payload = "";
    }

    @Override
    public String getPayload() {
        return null;
    }

    @Override
    public void setStringHtml() {
        html = "";
    }

    @Override
    public String getStringHtml() {
        return null;
    }
}
