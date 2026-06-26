package com.example.mywebviewbridge.htcomponent;

public class DocType implements IPayload {
    private String pre_tag = "";

    private String attribute;
    private String payload;
    private String html;

    private Document document;

    public DocType() {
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
        payload = "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\">";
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
    }

    @Override
    public String getStringHtml() {
        //return String.format(tag, getPayload());
        return html;
    }
}
