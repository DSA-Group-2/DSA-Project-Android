package dsa.upc.edu.listapp.github;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ForoApi {
    @GET("foro")
    Call<List<ForoMensaje>> getMensajes();

    @POST("foro")
    Call<Void> publicar(@Body ForoMensaje mensaje);
}
