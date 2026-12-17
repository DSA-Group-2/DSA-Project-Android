package dsa.upc.edu.listapp.github;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import java.util.HashMap;
import retrofit2.http.GET;
import retrofit2.http.Path;
import java.util.List;

public interface ForoApi {

    @GET("forum")
    Call<List<Foro>> getMessages();

}