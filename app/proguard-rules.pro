# Reglas de ProGuard por defecto.
# Puedes agregar reglas especificas aqui si habilitas minify en release.

# Retrofit / Gson: conserva los modelos de datos (DTO)
-keep class co.edu.udea.compumovil.gr09_20262.lab2.data.remote.** { *; }
-keepattributes Signature
-keepattributes *Annotation*
