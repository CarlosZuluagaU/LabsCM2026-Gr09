package co.edu.udea.compumovil.gr09_20262.lab2.data

/**
 * Modelo de dominio de un correo.
 * [isRemote] indica si el dato proviene del servicio REST (lo trajo el Worker)
 * o si es uno de los datos locales de ejemplo.
 */
data class Email(
    val id: String,
    val sender: String,
    val subject: String,
    val body: String,
    val createdAt: String,
    val avatarUrl: String? = null,
    val isRemote: Boolean = false
)
