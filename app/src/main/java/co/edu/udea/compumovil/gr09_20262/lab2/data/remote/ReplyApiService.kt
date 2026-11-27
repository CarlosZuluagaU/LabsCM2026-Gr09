package co.edu.udea.compumovil.gr09_20262.lab2.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Definicion del servicio REST con Retrofit.
 * GET https://jsonplaceholder.typicode.com/comments?postId={postId}
 * Devuelve 5 "comentarios" por postId (postId va de 1 a 100).
 */
interface ReplyApiService {
    @GET("comments")
    suspend fun getEmails(@Query("postId") postId: Int): List<EmailDto>
}
