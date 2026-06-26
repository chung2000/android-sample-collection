package com.example.mywebviewbridge.htcomponent;

public class Css implements IPayload {

    private String pre_tag = "<css>%s</css>";

    private String attribute;
    private String payload;
    private String html;

    public Css() {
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
        payload = "";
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
}
