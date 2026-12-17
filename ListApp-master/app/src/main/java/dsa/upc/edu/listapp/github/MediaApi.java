package dsa.upc.edu.listapp.github;


import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface MediaApi {

    @GET("media")
    Call<List<Media>> getVideos();

}

