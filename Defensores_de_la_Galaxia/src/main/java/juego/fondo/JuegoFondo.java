
package juego.fondo;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Random;

import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Representa el fondo animado de estrellas del videojuego.
 * Permite generar, actualizar y dibujar estrellas en movimiento,
 * adaptándose a las dimensiones de las diferentes interfaces.
 */
public class JuegoFondo extends JPanel {

    // Arreglos que almacenan las coordenadas y velocidades de las 100 estrellas.
    private final int[] estrellasX = new int[100];
    private final int[] estrellasY = new int[100];
    private final int[] estrellasVelocidad = new int[100];

    // Generador de valores aleatorios para las posiciones y velocidades.
    private final Random random = new Random();

    // Temporizador encargado de actualizar la animación del fondo.
    private final Timer timer;

    /**
     * Construye el fondo animado e inicializa las estrellas
     * con posiciones y velocidades aleatorias.
     * También configura el temporizador y la adaptación
     * a los cambios de tamaño del panel.
     */
    public JuegoFondo() {

        // Genera las posiciones iniciales utilizando
        // una resolución de referencia de 800 por 600 píxeles.
        for (int i = 0; i < 100; i++) {
            estrellasX[i] = random.nextInt(800);
            estrellasY[i] = random.nextInt(600);

            // Genera una velocidad aleatoria entre 1 y 3 píxeles
            // por cada actualización de la animación.
            estrellasVelocidad[i] = random.nextInt(3) + 1;
        }

        // Expresión lambda que actualiza las posiciones de las estrellas
        // y solicita redibujar el fondo cada 16 milisegundos,
        // buscando una frecuencia cercana a los 60 FPS.
        timer = new Timer(16, e -> {
            actualizarFondo();
            repaint();
        });

        // Clase anónima de ComponentAdapter que detecta
        // los cambios en las dimensiones del panel.
        addComponentListener(new ComponentAdapter() {

            /**
             * Redistribuye las estrellas cuando cambia
             * el tamaño del componente.
             *
             * @param e evento de cambio de tamaño.
             */
            @Override
            public void componentResized(ComponentEvent e) {
                redistribuirEstrellas();
            }
        });
    }

    /**
     * Redistribuye aleatoriamente las posiciones de las estrellas
     * utilizando las dimensiones actuales del panel.
     */
    private void redistribuirEstrellas() {

        int ancho = getWidth();
        int alto = getHeight();

        // Evita generar posiciones aleatorias con dimensiones inválidas.
        if (ancho <= 0 || alto <= 0) {
            return;
        }

        // Recorre los arreglos y asigna nuevas coordenadas
        // dentro de los límites actuales del panel.
        for (int i = 0; i < estrellasX.length; i++) {
            estrellasX[i] = random.nextInt(ancho);
            estrellasY[i] = random.nextInt(alto);
        }

        repaint();
    }

    /**
     * Inicia la animación del fondo si el temporizador
     * no se encuentra actualmente en ejecución.
     */
    public void iniciarAnimacion() {

        if (!timer.isRunning()) {
            timer.start();
        }
    }

    /**
     * Detiene el temporizador y suspende el movimiento de las estrellas.
     */
    public void detenerAnimacion() {
        timer.stop();
    }

    /**
     * Obtiene las dimensiones actuales del panel y actualiza
     * las posiciones de las estrellas cuando estas son válidas.
     */
    public void actualizarFondo() {

        int ancho = getWidth();
        int alto = getHeight();

        // Comprueba que el panel tenga dimensiones válidas
        // antes de actualizar las posiciones.
        if (ancho <= 0 || alto <= 0) {
            return;
        }

        // Invoca el método sobrecargado con las dimensiones obtenidas.
        actualizarFondo(ancho, alto);
    }

    /**
     * Actualiza el movimiento vertical de las estrellas
     * según sus velocidades individuales.
     * Cuando una estrella supera el límite inferior,
     * reaparece en la parte superior del fondo.
     *
     * @param ancho ancho disponible para distribuir las estrellas.
     * @param alto altura que delimita el movimiento vertical.
     */
    public void actualizarFondo(int ancho, int alto) {

        for (int i = 0; i < 100; i++) {

            // Incrementa la coordenada vertical según la velocidad
            // asignada a cada estrella, generando su desplazamiento.
            estrellasY[i] += estrellasVelocidad[i];

            // Si la estrella supera el límite inferior,
            // reinicia su posición vertical y genera una nueva
            // coordenada horizontal aleatoria.
            if (estrellasY[i] > alto) {
                estrellasY[i] = 0;
                estrellasX[i] = random.nextInt(ancho);
            }
        }
    }

    /**
     * Dibuja el fondo negro y las estrellas utilizando
     * un contexto gráfico y dimensiones proporcionadas.
     *
     * @param g2d contexto gráfico utilizado para dibujar.
     * @param ancho ancho del área de dibujo.
     * @param alto altura del área de dibujo.
     */
    public void dibujarFondo(Graphics2D g2d, int ancho, int alto) {

        // Dibuja el fondo negro del espacio.
        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, ancho, alto);

        // Establece el color blanco para representar las estrellas.
        g2d.setColor(Color.WHITE);

        for (int i = 0; i < 100; i++) {

            // Utiliza la velocidad como tamaño de la estrella.
            // Las estrellas más grandes se desplazan más rápido,
            // generando una sensación visual de profundidad.
            int tamaño = estrellasVelocidad[i];

            g2d.fillRect(estrellasX[i], estrellasY[i], tamaño, tamaño);
        }
    }

    /**
     * Sobrescribe el método de dibujo de JPanel para representar
     * el fondo animado utilizando las dimensiones actuales del componente.
     *
     * @param g contexto gráfico proporcionado por Swing.
     */
    @Override
    protected void paintComponent(Graphics g) {

        // Ejecuta el comportamiento de dibujo de la clase padre.
        super.paintComponent(g);

        // Convierte el contexto gráfico a Graphics2D.
        Graphics2D g2d = (Graphics2D) g;

        // Dibuja el fondo negro utilizando las dimensiones actuales.
        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        g2d.setColor(Color.WHITE);

        // Dibuja cada estrella según su posición y tamaño.
        for (int i = 0; i < 100; i++) {

            int tamaño = estrellasVelocidad[i];

            g2d.fillRect(estrellasX[i], estrellasY[i], tamaño, tamaño);
        }
    }
}