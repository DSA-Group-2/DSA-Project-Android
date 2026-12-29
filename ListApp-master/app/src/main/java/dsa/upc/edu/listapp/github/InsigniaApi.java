package dsa.upc.edu.listapp.github;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface InsigniaApi {
    @GET("user/{username}/badges")
    Call<List<Insignia>> insignias(
            @Path("username") String username
    );

}

