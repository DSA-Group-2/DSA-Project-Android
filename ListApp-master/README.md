
SEGUNDO MÍNIMO LEIRE GOMÀ MIRAS
En este segundo mínimo se tenia que implementar en mi caso un foro para los jugadores donde se 
muestran los distintos mensajes.
En el Backend se ha creado una nueva ruta GET /forum que devuelve una lista de mensajes con el usuario,
la fecha y el contenido del mensaje.
En Android se ha añadido un botón en el menú principal que permite acceder a la actividad del foro. Los mensajes
se obtienen mediante Retrofit y se muestran en pantalla.
Se ha probado usando localhost
No se ha modificado la base de datos, ya que los mensajes son ficitios (Estan en memoria)
Està todo implementado! 