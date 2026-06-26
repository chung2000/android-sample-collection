package com.github.jetbrains.rssreader.myretrofitapplication.VO;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class JsonTestVO {
    /**
     * 	"userId": 1,
     * 	"id": 1,
     * 	"title": "delectus aut autem",
     * 	"completed": false
     */

    @SerializedName("userId")
    @Expose
    public String userId;

    @SerializedName("id")
    @Expose
    public String id;

    @SerializedName("title")
    @Expose
    public String title;

    @SerializedName("completed")
    @Expose
    public String completed;
}
