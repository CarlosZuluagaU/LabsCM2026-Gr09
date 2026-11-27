package co.edu.udea.compumovil.gr09_20262.lab2.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import co.edu.udea.compumovil.gr09_20262.lab2.ReplyApplication
import co.edu.udea.compumovil.gr09_20262.lab2.data.Email
import co.edu.udea.compumovil.gr09_20262.lab2.data.ReplyRepository
import co.edu.udea.compumovil.gr09_20262.lab2.worker.EmailSyncScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class ReplyViewModel(
    private val repository: ReplyRepository,
    private val appContext: Context
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query

    /** Lista filtrada por el texto de busqueda (funcionalidad de busqueda). */
    val emails: StateFlow<List<Email>> =
        combine(repository.emails, _query) { list, q ->
            if (q.isBlank()) {
                list
            } else {
                list.filter {
                    it.subject.contains(q, ignoreCase = true) ||
                        it.sender.contains(q, ignoreCase = true) ||
                        it.body.contains(q, ignoreCase = true)
                }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = repository.emails.value
        )

    /** Solo los correos traidos del servidor (pantalla "Novedades"). */
    val remoteEmails: StateFlow<List<Email>> = repository.remoteEmails

    val lastSyncMillis: StateFlow<Long?> = repository.lastSyncMillis

    fun onQueryChange(value: String) {
        _query.value = value
    }

    fun getEmailById(id: String): Email? = repository.getEmailById(id)

    /** Lanza el Worker de sincronizacion inmediata. */
    fun syncNow() = EmailSyncScheduler.syncNow(appContext)

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as ReplyApplication
                ReplyViewModel(
                    repository = app.container.replyRepository,
                    appContext = app.applicationContext
                )
            }
        }
    }
}
