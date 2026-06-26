package com.github.jetbrains.rssreader.myretrofitapplication.VO;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

@Deprecated
public class SupportVO {
    @SerializedName("url")
    @Expose
    public String url;

    @SerializedName("text")
    @Expose
    public String text;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }



    public SupportVO(String url, String text){
        this.url = url;
        this.text = text;
    }

    @Override
    public String toString() {
        return "SupportVO [url=" + url + ", text=" + text + "]";
    }
}
