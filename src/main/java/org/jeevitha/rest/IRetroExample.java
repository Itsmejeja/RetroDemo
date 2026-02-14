package org.jeevitha.rest;

import org.jeevitha.rest.models.Photo;
import retrofit2.Call;
import retrofit2.http.GET;

import java.util.List;

public interface IRetroExample {
    @GET("v2/list")
    Call<List<Photo>> getPhotos();
}
