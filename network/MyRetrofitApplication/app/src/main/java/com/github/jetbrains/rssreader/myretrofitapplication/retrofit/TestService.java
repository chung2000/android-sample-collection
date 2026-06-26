package com.github.jetbrains.rssreader.myretrofitapplication.retrofit;

import com.github.jetbrains.rssreader.myretrofitapplication.VO.JsonTestVO;
import com.github.jetbrains.rssreader.myretrofitapplication.VO.ReceiveVO;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface TestService {

    //@GET("/api/users/2")
    //List<ReceiveVO> getTest();


    @GET("/todos/1")
    Call<JsonTestVO> getJSONTest();

}
