## PEDRO GONZÁLEZ NAVARRO
# App Quiz Tinença Responsable

TODO LIST:
- Hacer 20 preguntas para cada apartado (DOING)
- Aplicar el estilo del Manual de Identidad:
+ Botones, fondos y formas redondeados
+ Hacer que la font Abel se vea bien o si no buscar alternativa similar
+ Aplicar colores mejor (textos, botones, fondo y formas)
+ Hacer que los botones hagan salto de linea con las respuestas (aplicarles un tamaño estandar?)
+ Hacer que la pantalla tenga un aspect ratio invariable y con más sentido en base al contenido
+ Hay que intentar que los selectores también tengan un aspecto redondeado y con la font devida
+ Añadir una descripción en la pantalla de welcome
+ Añadir el logo de la protectora en la pantalla de welcome y hacer una versión simplificada para el icono de la App
+ Aplicar font en el registro de la pantalla de estadisticas
+ ¿Puedo intentar añadir algún tipo de animaciones en los diferentes elementos de la pantalla...?
- Ajustes de programación:
+ Hacer sistema funcional de guardado y lectura de records mediante json
+ Hacer que las respuestas puedan cambiar de posición en la interfaz sin que afecte en el resultado
+ Añadir un switch en la pantalla de inicio que permite activar o no un crontrareloj para hacer las preguntas con tiempo (el modo de juego se tendrá que ver reflejado en el record)
+ Añadir un botón de volver a intentar en la propia partida con una confirmación por si el jugador cree que está fallando mucho
+ En QuizEngine.java estoy usando el tipo StringBuilder en GetStatsText, es necesario?
+ Hacer una limpieza de cuales son los imports que realmente necesito
+ Se debería poner un máximo de preguntas que se puedan hacer (20? repetir cuando no queden más?)
+ Se podría mostrar cual era la correcta de verdad y cual era la falsa en el tiempo de entre preguntas.
- Después de acabar con la App:
+ Wireframe usando el resultado como base
+ Copiar estilo en figma
+ Hacer capturas de esta app resultante
+ Meter estas tres ultimas cosas en el doc de postmortem de diseño
+ Ajustar diagrama de clases en caso de ser necesario
+ Hacer test cases en el doc de software testing
+ Intentar generar ejecutable de esta app (tendré que hacer que la lectura y escritura de jsons se guarde en alguna parte...)
+ Entregarlo todo (diseño, los docs, el https del repo y este workspace en .zip)