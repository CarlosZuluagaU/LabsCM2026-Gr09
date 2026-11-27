package co.edu.udea.compumovil.gr09_20262.lab2.data

import android.content.Context
import co.edu.udea.compumovil.gr09_20262.lab2.data.remote.NetworkModule

/**
 * Contenedor simple de dependencias (inyeccion manual, sin Hilt),
 * para mantener el laboratorio sencillo de entender.
 */
interface AppContainer {
    val replyRepository: ReplyRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {
    override val replyRepository: ReplyRepository by lazy {
        ReplyRepository(context.applicationContext, NetworkModule.apiService)
    }
}
