package co.edu.udea.compumovil.gr09_20262.lab2.data.remote

import com.google.gson.annotations.SerializedName

/**
 * Objeto que mapea la respuesta JSON del servicio REST publico
 * JSONPlaceholder (https://jsonplaceholder.typicode.com/comments).
 *
 * Cada "comment" se convierte en un correo de la app Reply:
 *  - email -> remitente
 *  - name  -> asunto
 *  - body  -> cuerpo
 */
data class EmailDto(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("postId") val postId: Int = 0,
    @SerializedName("name") val name: String = "",
    @SerializedName("email") val email: String = "",
    @SerializedName("body") val body: String = ""
)
