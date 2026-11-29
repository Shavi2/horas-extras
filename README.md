# Horas extras — app para Android

App para apuntar horas extras día a día: normales o festivas, diurnas o nocturnas, y horas de Visitors (nocturnas con +40 %), con totales por mes y por año e importe opcional. Funciona sin internet y guarda los datos en el propio móvil.

## Opción A: compilar gratis en GitHub (sin instalar nada)

1. Crea una cuenta en github.com si no tienes.
2. Crea un repositorio nuevo (botón **New**), por ejemplo `horas-extras`.
3. Pulsa **uploading an existing file** y sube **todo el contenido** de esta carpeta (descomprime el .zip primero). Asegúrate de que se sube también la carpeta `.github`.
4. Ve a la pestaña **Actions**. La compilación arranca sola (si no, abre "Compilar APK" y pulsa **Run workflow**).
5. Cuando salga en verde (unos 3–5 minutos), entra en la ejecución y descarga **HorasExtras-apk** desde el apartado *Artifacts*.
6. Descomprime ese .zip en el móvil y abre el archivo `.apk`. Android te pedirá permitir "instalar apps de fuentes desconocidas": acéptalo para esa instalación.

> Si la carpeta `.github` no se sube desde el móvil, créala a mano en GitHub: **Add file → Create new file**, escribe como nombre `.github/workflows/build-apk.yml` y pega el contenido de ese archivo.

## Opción B: con Android Studio (en un ordenador)

1. Instala Android Studio (developer.android.com/studio).
2. **File → Open** y elige esta carpeta.
3. Espera a que termine la sincronización y pulsa **Build → Build App Bundle(s) / APK(s) → Build APK(s)**.
4. El APK queda en `app/build/outputs/apk/`.

## Copia de seguridad

Los datos se guardan en el móvil. Si desinstalas la app se pierden, así que de vez en cuando usa **Copia de seguridad → Compartir copia** (por ejemplo, envíatela por correo o WhatsApp). Para recuperarla, pega ese texto en **Restaurar copia**.

## Publicar en Google Play

El APK va firmado con una clave de pruebas, que sirve para instalarlo en tu móvil. Para subirlo a Google Play hay que firmarlo con una clave propia y subir `targetSdk` al nivel que pida Play en ese momento.
