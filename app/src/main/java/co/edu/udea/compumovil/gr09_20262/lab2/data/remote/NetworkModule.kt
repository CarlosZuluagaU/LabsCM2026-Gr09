package co.edu.udea.compumovil.gr09_20262.lab2.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiConfig {
    /**
     * Servicio REST publico (no requiere cuenta ni API key).
     * Debe TERMINAR en "/".
     */
    const val BASE_URL = "https://jsonplaceholder.typicode.com/"
}

/**
 * Construye la instancia de Retrofit y expone el servicio REST.
 */
object NetworkModule {

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .build()

    val apiService: ReplyApiService by lazy {
        Retrofit.Builder()
            .baseUrl(ApiConfig.BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ReplyApiService::class.java)
    }
}
