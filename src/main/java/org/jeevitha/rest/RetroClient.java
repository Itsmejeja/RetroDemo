package org.jeevitha.rest;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetroClient {
    private IRetroExample retro;
    public RetroClient(){
        Retrofit retrofit = new Retrofit.Builder()
                                        .baseUrl("https://picsum.photos/")
                .addConverterFactory(GsonConverterFactory.create())
                .client(new OkHttpClient())
                .build();
        retro = retrofit.create(IRetroExample.class);
    }

    public IRetroExample getApi()
    {
        return retro;
    }
}
