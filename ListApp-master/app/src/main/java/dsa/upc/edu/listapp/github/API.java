package dsa.upc.edu.listapp.github;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class API {

    //Máquina OpenStack
    //public static String URL = "https://dsa2.upc.edu/dsaApp/";

    //final static String URL = "http://10.4.120.111:8080/dsaApp/";


    final static String URL = "http://10.0.2.2:8080/dsaApp/";
    //PARA PRUEBA EN LOCAL: final static String URL = "http://10.0.2.2:8080/dsaApp/";
    private static Retrofit retrofit;
    private static ProductApi github;
    private static UserApi userApi;
<<<<<<< HEAD
    private static FaqApi faqApi;

    private static ForoApi foroApi;

    private static MediaApi mediaApi;
    private static FaqApi faqApi;
    private static ForoApi foroApi;
    private static MediaApi mediaApi;
    private static QuestionApi questionApi;

    public static Retrofit getRetrofit() {
        if(retrofit==null) {
            HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
            interceptor.setLevel(HttpLoggingInterceptor.Level.BASIC);
            OkHttpClient client = new OkHttpClient.Builder().addInterceptor(interceptor).build();

            retrofit = new retrofit2.Retrofit.Builder()
                    .baseUrl(URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .client(client)
                    .build();
        }
        return retrofit;
    }

    public static ProductApi getGithub() {
        if(github==null) {
            github = getRetrofit().create(ProductApi.class);
        }
        return github;
    }

    public static UserApi getUserApi() {
        if(userApi==null) {
            userApi = getRetrofit().create(UserApi.class);
        }
        return userApi;
    }
    public static ForoApi getForoApi() {
        if(foroApi==null) {
            foroApi = getRetrofit().create(ForoApi.class);
        }
        return foroApi;
    }

    public static FaqApi getFaqApi() {
        if(faqApi==null) {
            faqApi = getRetrofit().create(FaqApi.class);
        }
        return faqApi;
    }

    private static InsigniaApi insigniaApi;

    public static InsigniaApi getInsigniaApi() {
        if (insigniaApi == null)
        {
            insigniaApi = getRetrofit().create(InsigniaApi.class);
        }
        return insigniaApi;
    }
    public static MediaApi getMediaApi() {
        if (mediaApi == null) {
            mediaApi = getRetrofit().create(MediaApi.class);
        }
        return mediaApi;
    }

    public static QuestionApi getQuestionApi() {
        if(questionApi==null) {
            questionApi = getRetrofit().create(QuestionApi.class);
        }
        return questionApi;
    }

}
