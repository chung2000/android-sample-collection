package com.github.jetbrains.rssreader.myretrofitapplication.VO;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

@Deprecated
public class ReceiveVO {

    @SerializedName("data")
    @Expose
    private DataVO data;
    //private GetJsonItemsModel[] items;

    @SerializedName("support")
    @Expose
    private SupportVO support;
    //private GetJsonItemsModel[] items;

    public DataVO getData() {
        return data;
    }

    public void setData(DataVO data) {
        this.data = data;
    }

    public SupportVO getSupport() {
        return support;
    }

    public void setSupport(SupportVO support) {
        this.support = support;
    }




    public ReceiveVO(DataVO data, SupportVO support){
        this.data = data;
        this.support = support;
    }

    @Override
    public String toString() {
        return "ReceiveVO [data=" + data + ", support=" + support + "]";
    }

    //출처: https://hianna.tistory.com/629#gson6 [어제 오늘 내일]
}
