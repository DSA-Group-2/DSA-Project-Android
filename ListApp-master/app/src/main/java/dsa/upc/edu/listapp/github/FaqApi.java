package dsa.upc.edu.listapp.github;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface FaqApi {
    @GET("faqs")
    Call<List<Faq>> getFaqs(
            );
}
