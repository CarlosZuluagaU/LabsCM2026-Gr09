package co.edu.udea.compumovil.gr09_20262.lab2

import android.app.Application
import co.edu.udea.compumovil.gr09_20262.lab2.data.AppContainer
import co.edu.udea.compumovil.gr09_20262.lab2.data.DefaultAppContainer
import co.edu.udea.compumovil.gr09_20262.lab2.worker.EmailSyncScheduler

/**
 * Clase Application: crea el contenedor de dependencias y programa
 * la tarea recurrente en segundo plano (Worker) al iniciar la app.
 */
class ReplyApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)

        // Programa el Worker periodico que consume el servicio REST.
        EmailSyncScheduler.schedulePeriodicSync(this)
    }
}
