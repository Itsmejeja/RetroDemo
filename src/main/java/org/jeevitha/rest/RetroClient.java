package org.jeevitha.rest;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetroClient {
    private IRetroExample retro;
    public RetroClient(){
        Retrofit retrofit = new Retrofit.Builder()
                                        .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        retro = retrofit.create(IRetroExample.class);
    }

    public IRetroExample getApi()
    {
        return retro;
    }
}
