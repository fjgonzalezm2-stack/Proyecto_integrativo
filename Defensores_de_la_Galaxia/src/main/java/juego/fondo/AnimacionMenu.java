package juego.fondo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.io.IOException;
import java.util.Random;

import juego.pruebajuego.AnimacionSprite;
import juego.pruebajuego.TipoSprite;

/**
 * Administra las animaciones ambientales del menú principal.
 * Genera eventos aleatorios protagonizados por las diferentes
 * naves y enemigos del videojuego, incluyendo movimientos,
 * persecuciones, formaciones y disparos decorativos.
 */
public class AnimacionMenu {

    // Enumeración que define los cinco eventos disponibles.
    private enum Evento {NAVE, PATRULLA, PERSECUCION, FORMACION, JEFE}

    private final Random random = new Random();

    // Sprites utilizados en las diferentes animaciones.
    private AnimacionSprite nave;
    private AnimacionSprite enemigo;
    private AnimacionSprite tirador;
    private AnimacionSprite kamikaze;
    private AnimacionSprite jefe;

    // Evento que se encuentra actualmente en ejecución.
    private Evento evento;

    // Coordenadas y variables de control de las animaciones.
    private double x;
    private double y;
    private int direccion;
    private int espera;
    private int contador;
    private int tiempoEvento;

    /**
     * Inicializa los sprites utilizados en las animaciones
     * y establece el estado inicial del sistema de eventos.
     */
    public AnimacionMenu() {

        // Carga los recursos gráficos correspondientes a cada nave.
        try {
            nave = new AnimacionSprite(TipoSprite.JUGADOR, true);
            enemigo = new AnimacionSprite(TipoSprite.EN_COMUN, true);
            tirador = new AnimacionSprite(TipoSprite.EN_TIRADOR, true);
            kamikaze = new AnimacionSprite(TipoSprite.EN_KAMIKASE, true);
            jefe = new AnimacionSprite(TipoSprite.EN_JEFE, true);

        } catch (IOException e) {

            // Controla posibles errores durante la carga de los sprites.
            System.out.println("Error al cargar sprites del menu: " + e.getMessage());
        }

        reiniciar();
    }

    /**
     * Restablece el estado de las animaciones del menú.
     * Elimina el evento activo y reinicia los contadores
     * antes de comenzar una nueva animación.
     */
    public void reiniciar() {
        evento = null;
        espera = 30;
        contador = 0;
        tiempoEvento = 0;
    }

    /**
     * Selecciona aleatoriamente un evento y configura
     * sus coordenadas iniciales y dirección de movimiento.
     *
     * @param ancho ancho disponible del menú.
     * @param alto altura disponible del menú.
     */
    private void iniciarEvento(int ancho, int alto) {

        // El jefe posee una probabilidad de aparición del 10 %.
        // El 90 % restante se distribuye entre los otros cuatro eventos.
        if (random.nextInt(100) < 10) {
            evento = Evento.JEFE;
        } else {
            Evento[] eventos = {Evento.NAVE, Evento.PATRULLA, Evento.PERSECUCION, Evento.FORMACION};
            evento = eventos[random.nextInt(eventos.length)];
        }

        // Operador ternario que selecciona aleatoriamente
        // una dirección positiva o negativa.
        direccion = random.nextBoolean() ? 1 : -1;

        // Selecciona una posición cercana a uno de los costados.
        // Los porcentajes permiten adaptar la posición al ancho del menú.
        x = random.nextBoolean() ? ancho * 0.12 : ancho * 0.82;

        // Reinicia el tiempo transcurrido del nuevo evento.
        tiempoEvento = 0;

        // Configura la posición inicial según el evento seleccionado.
        switch (evento) {

            case NAVE:

                // La nave comienza fuera del límite inferior.
                y = alto + 64;
                break;

            case PATRULLA:

                // El enemigo comienza fuera de uno de los límites laterales.
                x = direccion == 1 ? -64 : ancho;
                y = alto * 0.15;
                break;

            case PERSECUCION:

                // La persecución comienza desde la parte inferior.
                y = alto + 64;
                break;

            case FORMACION:

                // La formación comienza fuera del límite superior.
                y = -64;
                break;

            case JEFE:

                // Selecciona uno de los costados para la entrada del jefe.
                x = direccion == 1 ? ancho * 0.10 : ancho * 0.80;

                // Limita la coordenada horizontal para evitar
                // que el sprite de 128 píxeles exceda el área disponible,
                // siempre que el panel tenga un ancho suficiente.
                x = Math.max(0, Math.min(x, ancho - 128));

                // El jefe comienza fuera del límite superior.
                y = -128;
                break;
        }
    }

    /**
     * Actualiza el estado del evento activo, sus movimientos
     * y los fotogramas de los sprites.
     * Si no existe un evento activo, controla el tiempo de espera
     * antes de seleccionar uno nuevo.
     *
     * @param ancho ancho actual del menú.
     * @param alto altura actual del menú.
     */
    public void actualizar(int ancho, int alto) {

        // Evita realizar cálculos con dimensiones inválidas.
        if (ancho <= 0 || alto <= 0) {
            return;
        }

        // Controla el intervalo de espera entre eventos.
        if (evento == null) {

            espera--;

            if (espera <= 0) {
                iniciarEvento(ancho, alto);
            }

            return;
        }

        // Incrementa los contadores de animación y duración del evento.
        contador++;
        tiempoEvento++;

        // Cambia los fotogramas cada ocho ciclos de actualización
        // para controlar la velocidad de animación de los sprites.
        if (contador >= 8) {

            avanzarSprite(nave);
            avanzarSprite(enemigo);
            avanzarSprite(tirador);
            avanzarSprite(kamikaze);
            avanzarSprite(jefe);

            contador = 0;
        }

        // Actualiza el movimiento correspondiente a cada evento.
        switch (evento) {

            case NAVE:

                // Desplaza la nave hacia arriba a tres píxeles por ciclo.
                y -= 3;

                // Finaliza cuando la nave abandona el área visible.
                if (y < -64) {
                    finalizarEvento();
                }

                break;

            case PATRULLA:

                // Multiplica la velocidad por la dirección para determinar
                // si el enemigo se desplaza hacia la izquierda o derecha.
                x += direccion * 3;

                // Finaliza cuando el enemigo supera los límites laterales.
                if (x > ancho + 64 || x < -128) {
                    finalizarEvento();
                }

                break;

            case PERSECUCION:

                // Desplaza la nave y su perseguidor hacia arriba.
                y -= 4;

                // Considera una distancia adicional para permitir
                // que el enemigo perseguidor también salga de la pantalla.
                if (y < -200) {
                    finalizarEvento();
                }

                break;

            case FORMACION:

                // Desplaza la formación de enemigos hacia abajo.
                y += 2;

                // Considera la separación entre los enemigos
                // para finalizar cuando toda la formación salga del menú.
                if (y > alto + 214) {
                    finalizarEvento();
                }

                break;

            case JEFE:

                // Primera etapa: entrada vertical del jefe.
                if (tiempoEvento < 120) {

                    // Math.min limita la coordenada vertical a 60 píxeles,
                    // evitando que el jefe continúe descendiendo.
                    y = Math.min(60, y + 2);

                } else if (tiempoEvento < 360) {

                    // Segunda etapa: movimiento horizontal del jefe.
                    x += direccion * 2;

                    // Invierte la dirección al alcanzar el límite izquierdo.
                    if (x <= 0) {
                        x = 0;
                        direccion = 1;

                    } else if (x >= ancho - 128) {

                        // Invierte la dirección al alcanzar el límite derecho.
                        x = Math.max(0, ancho - 128);
                        direccion = -1;
                    }

                } else {

                    // Tercera etapa: retirada vertical del jefe.
                    y -= 2;

                    // Finaliza cuando el jefe abandona el límite superior.
                    if (y < -128) {
                        finalizarEvento();
                    }
                }

                break;
        }
    }

    /**
     * Avanza al siguiente fotograma de un sprite.
     * Comprueba que el recurso gráfico se encuentre disponible
     * para evitar errores por referencias nulas.
     *
     * @param sprite sprite cuya animación será actualizada.
     */
    private void avanzarSprite(AnimacionSprite sprite) {

        if (sprite != null) {
            sprite.nextFrame();
        }
    }

    /**
     * Finaliza el evento actual y establece un intervalo
     * de espera aleatorio antes de iniciar el siguiente.
     */
    private void finalizarEvento() {

        evento = null;

        // Genera una espera aleatoria entre 30 y 119 ciclos.
        // Esto evita que los eventos aparezcan en intervalos idénticos.
        espera = 30 + random.nextInt(90);
    }

    /**
     * Dibuja los sprites y efectos visuales correspondientes
     * al evento que se encuentra actualmente activo.
     *
     * @param g2d contexto gráfico utilizado para dibujar.
     * @param ancho ancho disponible del menú.
     * @param alto altura disponible del menú.
     */
    public void dibujar(Graphics2D g2d, int ancho, int alto) {

        // No realiza dibujos durante el intervalo de espera.
        if (evento == null) {
            return;
        }

        switch (evento) {

            case NAVE:

                // Dibuja la nave del jugador con una escala de dos.
                dibujarSprite(nave, g2d, x, y, 2);

                break;

            case PATRULLA:

                // Dibuja al enemigo tirador y sus disparos decorativos.
                dibujarSprite(tirador, g2d, x, y, 2);
                dibujarDisparos(g2d, alto);

                break;

            case PERSECUCION:

                // Dibuja la nave del jugador.
                dibujarSprite(nave, g2d, x, y, 2);

                // Math.sin genera una oscilación horizontal suave.
                // El factor 0.05 controla la frecuencia angular.
                // El valor 25 establece la amplitud del movimiento.
                // La distancia vertical de 110 píxeles mantiene
                // al kamikaze detrás de la nave del jugador.
                dibujarSprite(kamikaze, g2d, x + Math.sin(tiempoEvento * 0.05) * 25, y + 110, 2);

                break;

            case FORMACION:

                // Dibuja tres enemigos separados verticalmente
                // por una distancia de 75 píxeles.
                for (int i = 0; i < 3; i++) {

                    // Aplica una oscilación horizontal de 20 píxeles
                    // para generar un movimiento ondulatorio en la formación.
                    dibujarSprite(enemigo, g2d, x - 32 + Math.sin(tiempoEvento * 0.03) * 20, y - i * 75, 2);
                }

                break;

            case JEFE:

                // Utiliza una escala de cuatro para destacar
                // el tamaño del jefe respecto a las otras naves.
                dibujarSprite(jefe, g2d, x, y, 4);

                // Los disparos solamente aparecen durante
                // la etapa de movimiento horizontal del jefe.
                if (tiempoEvento >= 120 && tiempoEvento < 360) {
                    dibujarDisparosJefe(g2d, alto);
                }

                break;
        }
    }

    /**
     * Simula visualmente los disparos triples del jefe.
     * Calcula sus posiciones mediante el tiempo transcurrido
     * sin crear objetos de tipo proyectil.
     *
     * @param g2d contexto gráfico utilizado para dibujar.
     * @param alto límite vertical del área visible.
     */
    private void dibujarDisparosJefe(Graphics2D g2d, int alto) {

        g2d.setColor(new Color(255, 50, 50));

        // Permite representar hasta tres grupos de disparos.
        for (int i = 0; i < 3; i++) {

            // Resta los 120 ciclos correspondientes a la entrada del jefe.
            // El operador módulo genera un ciclo de disparo de 40 ciclos.
            // El término i * 40 representa grupos de disparos anteriores.
            int edad = (tiempoEvento - 120) % 40 + i * 40;

            // Evita dibujar disparos cuya edad supera el tiempo
            // transcurrido desde el inicio de esta etapa.
            if (edad > tiempoEvento - 120) {
                continue;
            }

            // Los 128 píxeles corresponden a la altura del jefe.
            // La edad multiplicada por seis representa
            // el desplazamiento vertical de los disparos.
            int disparoY = (int) y + 128 + edad * 6;

            // Dibuja los disparos mientras permanezcan dentro
            // del límite inferior del menú.
            if (disparoY < alto) {

                // Distribuye tres disparos horizontalmente
                // utilizando la posición actual del jefe.
                g2d.fillRect((int) x + 24, disparoY, 6, 18);
                g2d.fillRect((int) x + 61, disparoY, 6, 18);
                g2d.fillRect((int) x + 98, disparoY, 6, 18);
            }
        }
    }

    /**
     * Dibuja un sprite utilizando las coordenadas y escala recibidas.
     * Comprueba que el recurso gráfico se encuentre disponible.
     *
     * @param sprite sprite que será dibujado.
     * @param g2d contexto gráfico utilizado para dibujar.
     * @param x coordenada horizontal.
     * @param y coordenada vertical.
     * @param escala factor de ampliación del sprite.
     */
    private void dibujarSprite(AnimacionSprite sprite, Graphics2D g2d, double x, double y, int escala) {

        if (sprite != null) {

            // Convierte las coordenadas decimales a valores enteros
            // requeridos por el método de dibujo del sprite.
            sprite.draw(g2d, (int) x, (int) y, escala);
        }
    }

    /**
     * Simula visualmente los disparos del enemigo tirador.
     * Calcula la posición de cada disparo según su antigüedad
     * y el desplazamiento horizontal del enemigo.
     *
     * @param g2d contexto gráfico utilizado para dibujar.
     * @param alto límite vertical del área visible.
     */
    private void dibujarDisparos(Graphics2D g2d, int alto) {

        g2d.setColor(new Color(255, 70, 70));

        // Permite representar hasta cuatro disparos simultáneos.
        for (int i = 0; i < 4; i++) {

            // El operador módulo genera un ciclo de disparo de 35 ciclos.
            // El término i * 35 permite representar disparos anteriores.
            int edad = tiempoEvento % 35 + i * 35;

            // Evita representar disparos que todavía no han sido generados.
            if (edad > tiempoEvento) {
                continue;
            }

            // Calcula la posición horizontal anterior del enemigo
            // restando la distancia recorrida desde el disparo.
            // El valor 30 permite aproximar el centro del sprite.
            int disparoX = (int) (x - direccion * 3 * edad) + 30;

            // Los 64 píxeles corresponden a la altura del sprite.
            // La edad multiplicada por cinco simula la velocidad
            // vertical del disparo.
            int disparoY = (int) y + 64 + edad * 5;

            // Dibuja únicamente los disparos que no han superado
            // el límite inferior del menú.
            if (disparoY < alto) {
                g2d.fillRect(disparoX, disparoY, 4, 15);
            }
        }
    }
}