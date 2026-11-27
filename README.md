# Labs20262-Gr09 — Lab 2: Workers y consumo de servicios REST

App Android (Jetpack Compose + Material 3) basada en el ejemplo **Reply** de
[compose-samples](https://github.com/android/compose-samples). Usa un **Worker**
(WorkManager) que corre en segundo plano y consume un **servicio REST** con
**Retrofit** (JSONPlaceholder), navegación con **Navigation Compose** y soporte
para **2 idiomas** (español e inglés).

> Computación Móvil — Universidad de Antioquia. Paquete:
> `co.edu.udea.compumovil.gr09_20262.lab2`
>
> Repositorio: <https://github.com/CarlosZuluagaU/LabsCM2026-Gr09>

---

## 1. Requisitos

- Android Studio (Ladybug 2024.2.1 o superior).
- JDK 17 o 21 (el JBR que trae Android Studio sirve).
- Un emulador o dispositivo con Android 7.0 (API 24) o superior.

## 2. Abrir y ejecutar

1. Abre Android Studio → **Open** → selecciona esta carpeta.
2. Espera el **Gradle Sync** (descarga dependencias automáticamente).
3. Pulsa **Run ▶** sobre un emulador o dispositivo.

## 3. Servicio REST

La app consume el servicio REST público **JSONPlaceholder** (no requiere cuenta):

`GET https://jsonplaceholder.typicode.com/comments?postId={n}`

Cada "comment" se transforma en un correo (`email` → remitente, `name` → asunto,
`body` → cuerpo). En cada ejecución el Worker pide el siguiente lote (`postId`
1..100), así siempre llegan correos nuevos y se ve la notificación.

La URL base está en `data/remote/NetworkModule.kt` → `ApiConfig.BASE_URL`.

## 4. Qué está implementado

- **Worker / CoroutineWorker** (`worker/EmailSyncWorker.kt`): tarea recurrente
  (cada 15 min, mínimo de WorkManager) que descarga correos del servicio REST,
  los mezcla con los locales y lanza una **notificación** si llegan nuevos.
  Se programa en `ReplyApplication` y hay un botón **"Sincronizar"** que dispara
  una ejecución inmediata (OneTimeWorkRequest).
- **Consumo REST con Retrofit** (`data/remote/`): interfaz `ReplyApiService`,
  DTO `EmailDto`, cliente con OkHttp + logging.
- **Navigation Compose** (`ui/ReplyApp.kt`): barra inferior con dos destinos
  (Entrada / Novedades) + pantalla de detalle con argumento.
- **Funcionalidades del ejemplo Reply:**
  1. Lista de correos (Entrada) + navegación al **detalle** de cada correo.
  2. **Búsqueda / filtrado** de correos por remitente, asunto o cuerpo.
  3. Pantalla **Novedades** con los datos traídos del servidor por el Worker.
- **Material 3** con tema claro/oscuro y color dinámico (Android 12+).
- **2 idiomas**: `res/values/strings.xml` (inglés) y `res/values-es/strings.xml`
  (español). Cambia el idioma del emulador para verlo.

## 5. Antes de entregar

- [ ] Completa `INTEGRANTES.md` con los integrantes y sus cuentas de GitHub.
- [ ] Genera el **APK firmado**: `Build → Generate Signed App Bundle / APK → APK`.
- [ ] Commits periódicos y por cada integrante según su aporte.

## 6. Comandos Git

```bash
git add .
git commit -m "mensaje"
git push origin master
```
