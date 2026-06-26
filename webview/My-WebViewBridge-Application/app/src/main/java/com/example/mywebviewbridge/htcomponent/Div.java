package com.example.mywebviewbridge.htcomponent;

public class Div implements IPayload {

    private String pre_tag = "<div>%s</div>";

    private String attribute;
    private String payload;
    private String html;

    public Div() {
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
