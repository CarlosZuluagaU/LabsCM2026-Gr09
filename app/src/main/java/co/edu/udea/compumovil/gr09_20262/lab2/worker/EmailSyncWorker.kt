package co.edu.udea.compumovil.gr09_20262.lab2.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import co.edu.udea.compumovil.gr09_20262.lab2.ReplyApplication

/**
 * CoroutineWorker que corre en segundo plano y consume el servicio REST.
 *
 * Cumple el objetivo del laboratorio: tarea recurrente en segundo plano
 * que realiza el consumo de un servicio REST.
 */
class EmailSyncWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val app = applicationContext as? ReplyApplication ?: return Result.failure()
        return try {
            val newCount = app.container.replyRepository.refreshFromRemote()
            if (newCount > 0) {
                NotificationHelper.showNewEmailsNotification(applicationContext, newCount)
            }
            Result.success()
        } catch (e: Exception) {
            // Si falla la red, WorkManager reintentara mas tarde.
            Result.retry()
        }
    }
}
