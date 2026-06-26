package com.example.mywebviewbridge.htcomponent;

public class Script implements IPayload {

    private String pre_tag = "<script>%s</script>";

    private String attribute;
    //private String body;
    private String payload;
    private String html;

    public Script() {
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
