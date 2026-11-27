package co.edu.udea.compumovil.gr09_20262.lab2.data

/**
 * Datos locales de ejemplo (tomados del espiritu del ejemplo "Reply" de
 * compose-samples). El servicio REST complementa esta lista con mas mensajes.
 */
object LocalEmailsDataSource {
    val sampleEmails: List<Email> = listOf(
        Email(
            id = "local-1",
            sender = "Ana Gomez",
            subject = "Reunion de proyecto",
            body = "Hola, recordatorio de la reunion de manana a las 10:00 am para " +
                "revisar los avances del laboratorio de Computacion Movil.",
            createdAt = "2026-11-20T10:00:00Z"
        ),
        Email(
            id = "local-2",
            sender = "Carlos Perez",
            subject = "Documento adjunto",
            body = "Te comparto el documento con los requerimientos. " +
                "Cualquier duda me avisas.",
            createdAt = "2026-11-19T15:30:00Z"
        ),
        Email(
            id = "local-3",
            sender = "Universidad de Antioquia",
            subject = "Fechas de entrega",
            body = "Recuerda que la entrega del APK firmado y el codigo en el " +
                "repositorio tiene fecha limite. No olvides los commits periodicos.",
            createdAt = "2026-11-18T08:00:00Z"
        ),
        Email(
            id = "local-4",
            sender = "Equipo Compose",
            subject = "Novedades de Jetpack Compose",
            body = "Material 3 y navegacion ya estan integrados en tu proyecto. " +
                "Explora los componentes disponibles.",
            createdAt = "2026-11-17T12:10:00Z"
        )
    )
}
