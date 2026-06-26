package com.example.mywebviewbridge.htcomponent;

public class Meta implements IPayload {

    private String pre_tag = "<meta %s />";

    private String attribute;
    private String payload;
    private String html;

    public Meta() {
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
        payload = "<meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\" />" +
                "<meta name=\"viewport\" content=\"user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0, width=device-width\" />";
    }

    @Override
    public String getPayload() {
        return payload;
    }

    @Override
    public void setStringHtml() {
        setAttribute();
        setPayload();

        html = getPayload();
        //return String.format(tag, getPayload());
    }

    @Override
    public String getStringHtml() {
        return html;
    }
}
