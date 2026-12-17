# Repositorio de vídeos de soporte
 
Ampliación de EETAC - The Last Exam para mostrar los vídeos de soporte del sistema en la app Android.
 
## Android 17/12/2026
 
En el menú principal hay un botón **VIDEOS** que abre la lista.
 
- `MenuActivity`: abre `MediaActivity`.
- `MediaActivity`: pide los vídeos al backend y los muestra en un `RecyclerView`. Avisa con un `Toast` si hay un error.
- `MediaAdapter`: rellena cada fila (`row_media.xml`) con la descripción y el enlace.
- `MediaApi`: llamada `GET media` con Retrofit.
- `Media`: modelo de los datos recibidos.
- `activity_media.xml`: diseño de la pantalla, con el botón para volver.
 
Los vídeos solo se listan, no se reproducen.
 
