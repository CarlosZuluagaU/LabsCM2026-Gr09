package co.edu.udea.compumovil.gr09_20262.lab2.worker

import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

/**
 * Centraliza la programacion del Worker con WorkManager.
 */
object EmailSyncScheduler {

    private const val PERIODIC_WORK_NAME = "email_sync_periodic"
    private const val ONE_TIME_WORK_NAME = "email_sync_now"

    private val networkConstraints = Constraints.Builder()
        .setRequiredNetworkType(NetworkType.CONNECTED)
        .build()

    /**
     * Tarea recurrente en segundo plano.
     * El intervalo minimo permitido por WorkManager es de 15 minutos.
     */
    fun schedulePeriodicSync(context: Context) {
        val request = PeriodicWorkRequestBuilder<EmailSyncWorker>(15, TimeUnit.MINUTES)
            .setConstraints(networkConstraints)
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            PERIODIC_WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }

    /**
     * Sincronizacion inmediata (una sola vez), usada por el boton "Sincronizar".
     * Util para ver el Worker en accion sin esperar 15 minutos.
     */
    fun syncNow(context: Context) {
        val request = OneTimeWorkRequestBuilder<EmailSyncWorker>()
            .setConstraints(networkConstraints)
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            ONE_TIME_WORK_NAME,
            ExistingWorkPolicy.REPLACE,
            request
        )
    }
}
