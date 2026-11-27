## PEDRO GONZÁLEZ NAVARRO
# "App Quiz Tinença Responsable"

INTRO:
Tal como se me comentó en Proyecto 1 con el Virtual Pet, mi idea con esta práctica era hacer una app con "java.swing" y +.
A continuación detallaré que otras cosas extra he hecho y como las he implementado...

AÑADIDOS E IMPLEMENTACIÓN:
- Como comentaba, mi idea era volver a hacer una app con "swing" pero con una estructura mucho mejor:
+ Al tener el manual de identidad hecho antes de esta actividad, quería aplicar todos los elementos de mi diseño (como los assets hechos a mano, los colores, las formas, etc. etc.).
+ Creo que ha quedado bastante bien, aunque swing me ha dado problemas con varias cosas, como la distribución de los elementos en pantalla, el hacer que o no se vean como menus de Win98 y otras cosas.
+ En cuanto a tema de estructura decidí hacer una gestión mediante un manager y una clase con herencia que me permitiera intercambiar diferentes interfaces guardadas en un hashmap, como un selector de estados.
+ Sumado a eso tuve que hacer una clase factory para que todos los elementos de swing compartieran formato para que se viera consistente y un archivo de estilo para aplicar los colores y fuentes que definí en el manual como decía antes.
+ Tanto "UsrIntFactory.java" como partes especificas de las diferentes "Screens" las he codificado con IA para poder hacer que la app estuviera adecuadamente formateada...
+ ...es una libreria basada en interfaces tan "viejas" que hacer que haga lo que yo quisiera estaba siendo un dolor de cabeza, además de que mucho del código de definición de los elementos de swing son lo mismo de diferentes formas una y otra vez...

- Paz nos comentó que podiamos añadir funcionalidades de lectura y escritura de lenguaje de marcas, por lo que yo decidí hacer parsing de json para...:
+ Leer la lista de preguntas y aplicarle un json schema para poder formatearlo a mano más comodamente (he hecho dos categorias, perros y gatos, con 20 preguntas cada una como se pedía; de momento no más porque como digo lo estaba haciendo a mano).
+ Escritura de los Game Records desde "QuizEngine.java" en "WriteRecords()" para poder recuperarlos en cada sesión desde la función "LoadRecords()".

- En cuanto a la estructura de las clases del enunciado:
+ El main en consecuencia con todos estos añadidos, simplemente instancia el quiz y el manager de interfaces y estos se encargan del resto
+ "Answer(s)", "Question(s)" y "GameRecord(s)" cuentan con la misma estructura, más definida pero muy similar.
+ En "QuestionBank.java" añadí las funcionalidades de "ReadFile()", "ParseQuestions()", "ParseQuestion()" y "ParseAnswer()" para poder cargar "QuestionsDataBase.json".
+ También implementé "GetRandomQuestions()" en esa clase para hacer que en evz te toque el "A, B & C" en el mismo orden las preguntas cambiaran de posición para que el juego fuera más interesante.
+ "QuizEngine.java" es la clase con más funcionalidades de las de la estructura original, desde seters, geters y comprovantes como "IsGameOver" de todo tipo...
+ ...hasta metodos para el gameloop que las interfaces (sobretodo "ScreenQuiz.java") utilizan para que el juego funcione.

- Otras cuestiones relacionadas con el flujo:
+ Mientras que en la propuesta del enunciado se proponia un flujo lineal de las interfaces (cosa que en esta app también es posible) se ha añadido la posibilidad de ir de ciertos menus a otros cuando tiene lógica que sea el caso.
+ También se ha añadido un menú "pop-up" de retry dentro de la propia partida; era algo que no me había gustado mucho como me había quedado en el proyecto anterior en otro contexto y queria mejorarlo.
+ Según juegas el quiz he decidido que al selecionar una respuesta aparezca la correcta y la falsa (en caso de haber fallado) y pase a la siguiente en un tiempo elevado...
+ ...he preferido que vaya con tiempo y no un botón porque añadir un botón de forma dinámica, tener uno oculto o añadir un pop-up no me convencia ni a nivel estético ni a swing le apetecía no cargarse opr completo el ratio de los elementos en pantalla.

POSTMORTEM:
No está diseñado de forma excelente, ni a nivel de codigo, entre otras cosas porque he tenido que usar IA para lo del formating de "swing", ni a nivel de estético porque la app es un poco sobría, ni a nivel de juego porque podría tener más preguntas o contar con cosas que había planteado como una contrarregloj o un botón de "pasar a la siguiente pregunta"...
Pero creo que por lo general ha quedado bastante bien y me ha permitido mejorar sobre las bases de java y swing del proyecto anterior.
Mi principal aprendizaje es que swing sirve si quieres hacer apps esquemáticas, pero para seguir manuales de identidad de diseños más modernos, puede ser un quebradero de cabeza.
Para la siguiente buscaré más opciones pero que se adapten a mi estilo de trabajo.

[BORRAR CUANDO TODO ESTÉ ACABADO] ToDos:
+ Wireframe usando el resultado como base
+ Copiar estilo en figma
+ Hacer capturas de esta app resultante
+ Meter estas tres ultimas cosas en el doc de postmortem de diseño
+ Hacer test cases en el doc de software testing
+ Intentar generar ejecutable de esta app (tendré que hacer que la lectura y escritura de jsons se guarde en alguna parte...)
+ Entregarlo todo (diseño, los docs, el https del repo y este workspace en .zip)