# Defensores de la Galaxia
## Descripción
Videojuego arcade inspirado en Space Invaders, desarrollado en Java swing como parte del proyecto integrativo de ingeniería informática.
El objetivo es controlar una nave espacial, superar las oleadas de enemigos y derrotar al jefe final.
## Requisitos
- Java 21 o superior.
- Sistema operativo compatible con Java.
## Instalación
1. Instalar Java 21 o superior.
2. Descargar el archivo ejecutable (.jar).
3. Guardar el archivo en una carpeta del equipo.
## Generación del JAR
Para generar el archivo ejecutable desde el repositorio, abrir una terminal en la carpeta principal del repositorio y ejecutar los siguientes comandos:
```bash
git pull origin main
cd Defensores_de_la_Galaxia
mvn clean package
```
El archivo `defensores-de-la-galaxia-1.0-SNAPSHOT.jar` se generará automáticamente dentro de la carpeta `target`.
## Ejecución
Hacer doble clic sobre el archivo JAR o abrir una terminal en la carpeta donde se encuentra el archivo y ejecutar el siguiente comando:
```bash
java -jar defensores-de-la-galaxia-1.0-SNAPSHOT.jar
```
También se puede ejecutar directamente desde la carpeta del proyecto mediante el siguiente comando:
```bash
java -jar target/defensores-de-la-galaxia-1.0-SNAPSHOT.jar
```
Todos los recursos gráficos, sonidos, música y fuentes tipográficas se encuentran incluidos dentro del JAR.
## Controles del juego
| Tecla | Acción |
|---|---|
| Flecha izquierda / A | Mover hacia la izquierda |
| Flecha derecha / D | Mover hacia la derecha |
| Espacio | Disparar |
| P | Pausar o continuar |
| ESC | Regresar al menú (con confirmación) |
## Equipo de desarrollo
- Isaac Millalén.
- Francisco Gonzalez.
- Javiera Pareja.
- Joaquin León.
- Nicolas Reyes.