package co.edu.udea.compumovil.gr09_20262.lab2.ui.navigation

/**
 * Rutas usadas por el modulo de navegacion de Compose.
 */
object ReplyDestinations {
    const val INBOX = "inbox"
    const val UPDATES = "updates"

    const val DETAIL = "detail"
    const val DETAIL_ARG = "emailId"
    const val DETAIL_ROUTE = "$DETAIL/{$DETAIL_ARG}"

    fun detailRoute(emailId: String) = "$DETAIL/$emailId"
}
