
---

Enlace:
```
https://github.com/DSA-Group-2/DSA-Project-Android/tree/Sara
```

## A REALITZAR:

Nueva funcionalidad que permita realizar una notificación de un abuso/denúncia en la aplicación. Y una segunda pantalla en la que se muestren todas las comunicaciones de abuso realizadas. 

- T1. En la App Android, añadir una nueva actividad que proporcione un pequeño formulario para notificar una denuncia 
- T2. Nueva ruta (POST) en el backend que reciba la denuncia y una segunda ruta (GET) que retorne un listado de issues con datos “dummies”

---

## FILES:

- Layout
	- activity_notif_denuncia (PRIMERA PANTALLA)
	- activity_denuncias (SEGUNDA PANTALLA)
- Denuncia.java
- DenunciaActivity.java
- Manifest
- DenunciasActivity.java


## PROCEDIMIENTO (I COSES FETES)

### ANDROID
1. Primero he creado los xml a partir de otros que teniamos del proyecto, con los que más se tenian que parecer en cuanto a estructura.
2. Creado la clase denuncia java con los atributos que piden
3. DenunciaActivity.java, a partir de login.java, aunque era más facill el registro.java
4. Incorporado al activity menu el boton para denunciar, con el intent que toca. lo he puesto en el menu pk me parecía mas facil.
5. Declarada denunciaactivity en el manifest
6. creado el post para enviar la denuncia, en userApi con las otras
7. Parte de la segunda pantalla: get de denuncias en user api
8. Crear el denuncias activity a partir del inventory (listado)
9. denuncias activity en el manifest y otro boton para ver todas las dnuncias en el menu

### BACKEND:
1. Creada la clase denuncia con todos los seters y geters
2. El denunciasSergice con get para pedir la lista y post


## PER ACABAR:
lo añadir datos dummy que no se donde hay que hacerlo y no me da tiempo
