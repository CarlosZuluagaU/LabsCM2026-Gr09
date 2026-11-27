package co.edu.udea.compumovil.gr09_20262.lab2.data

import android.content.Context
import co.edu.udea.compumovil.gr09_20262.lab2.data.remote.EmailDto
import co.edu.udea.compumovil.gr09_20262.lab2.data.remote.ReplyApiService
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.File

/**
 * Repositorio: unica fuente de verdad de los correos.
 *
 * - Mantiene los datos locales de ejemplo.
 * - Descarga datos del servicio REST (lo invoca el Worker en segundo plano
 *   y tambien el boton "Sincronizar").
 * - Persiste los datos remotos en un archivo JSON para que sobrevivan
 *   a reinicios de la app.
 */
class ReplyRepository(
    private val context: Context,
    private val apiService: ReplyApiService
) {
    private val gson = Gson()

    private val cacheFile: File
        get() = File(context.filesDir, "remote_emails.json")

    private val _remoteEmails = MutableStateFlow<List<Email>>(emptyList())

    /** Lista combinada (remotos + locales) que observa la UI. */
    private val _emails = MutableStateFlow(LocalEmailsDataSource.sampleEmails)
    val emails: StateFlow<List<Email>> = _emails.asStateFlow()

    /** Solo los correos traidos del servidor por el Worker. */
    val remoteEmails: StateFlow<List<Email>> = _remoteEmails.asStateFlow()

    private val _lastSyncMillis = MutableStateFlow<Long?>(null)
    val lastSyncMillis: StateFlow<Long?> = _lastSyncMillis.asStateFlow()

    init {
        loadFromCache()
    }

    fun getEmailById(id: String): Email? = _emails.value.firstOrNull { it.id == id }

    /**
     * Descarga desde el servicio REST, mezcla con lo local, persiste
     * y devuelve cuantos mensajes nuevos llegaron respecto a la vez anterior.
     */
    suspend fun refreshFromRemote(): Int {
        val previous = _remoteEmails.value
        // Cada sincronizacion pide el siguiente "lote" (postId 1..100),
        // asi el Worker trae correos nuevos en cada ejecucion.
        val postId = (previous.size / 5) % 100 + 1
        val dtos: List<EmailDto> = apiService.getEmails(postId)
        val fetched = dtos.map { it.toEmail() }

        val previousIds = previous.map { it.id }.toSet()
        val newCount = fetched.count { it.id !in previousIds }

        // Los nuevos quedan arriba; se conservan como maximo 50.
        val remote = (fetched + previous).distinctBy { it.id }.take(50)
        _remoteEmails.value = remote
        saveToCache(remote)
        recompute()
        _lastSyncMillis.value = System.currentTimeMillis()
        return newCount
    }

    private fun recompute() {
        _emails.value = _remoteEmails.value + LocalEmailsDataSource.sampleEmails
    }

    private fun loadFromCache() {
        runCatching {
            if (cacheFile.exists()) {
                val type = object : TypeToken<List<Email>>() {}.type
                val cached: List<Email> =
                    gson.fromJson(cacheFile.readText(), type) ?: emptyList()
                _remoteEmails.value = cached
                recompute()
            }
        }
    }

    private fun saveToCache(list: List<Email>) {
        runCatching { cacheFile.writeText(gson.toJson(list)) }
    }
}

private fun EmailDto.toEmail(): Email = Email(
    id = "remote-$id",
    sender = email.ifBlank { "Desconocido" },
    subject = name.replaceFirstChar { it.uppercase() }.ifBlank { "(sin asunto)" },
    body = body,
    createdAt = java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", java.util.Locale.US)
        .apply { timeZone = java.util.TimeZone.getTimeZone("UTC") }
        .format(java.util.Date()),
    avatarUrl = null,
    isRemote = true
)
