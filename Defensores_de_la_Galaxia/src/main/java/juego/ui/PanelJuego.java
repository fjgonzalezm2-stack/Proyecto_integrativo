package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;

import juego.audio.GestorAudios;
import juego.fondo.JuegoFondo;
import logica.Partida;
import modelo.EntidadJuego;

/**
 * Representa la pantalla principal del videojuego durante una partida.
 * Conecta la interfaz gráfica con la lógica del juego, administra
 * los controles del jugador, actualiza el HUD y dibuja las entidades.
 */
public class PanelJuego extends JPanel {

    private JuegoFondo fondoJuego;
    private PanelHud hud;
    private Partida partida;
    private Timer timerJuego;

    // Almacenan el estado de las teclas utilizadas durante la partida.
    private boolean izquierda;
    private boolean derecha;
    private boolean disparando;

    private GestorAudios gestorAudios;

    /**
     * Construye la pantalla de juego, inicializa la partida
     * y configura el bucle principal y los controles del teclado.
     *
     * @param ventana ventana principal encargada de administrar las pantallas.
     */
    public PanelJuego(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);
        gestorAudios = ventana.getGestorAudios();

        // Inicializa la lógica de una nueva partida utilizando el gestor de audio.
        partida = new Partida(gestorAudios);
        partida.iniciarPartida();

        // Incorpora el HUD en la región superior para mostrar
        // la información correspondiente al estado de la partida.
        hud = new PanelHud();
        add(hud, BorderLayout.NORTH);

        // Clase anónima de JuegoFondo que permite conservar
        // la animación de estrellas y dibujar las entidades del videojuego.
        fondoJuego = new JuegoFondo() {

            /**
             * Dibuja el fondo y las entidades activas de la partida,
             * adaptando sus dimensiones al espacio disponible.
             *
             * @param g contexto gráfico utilizado para dibujar.
             */
            @Override
            protected void paintComponent(Graphics g) {

                // Ejecuta el método de la clase padre para dibujar las estrellas.
                super.paintComponent(g);

                // Crea una copia del contexto gráfico para aplicar
                // transformaciones sin modificar el contexto original.
                Graphics2D g2d = (Graphics2D) g.create();

                // Calcula las proporciones entre las dimensiones disponibles
                // y las dimensiones de referencia de 800 por 600 píxeles.
                double escalaX = getWidth() / 800.0;
                double escalaY = getHeight() / 600.0;

                // Selecciona la escala menor para conservar las proporciones
                // de las entidades y evitar deformaciones gráficas.
                double escala = Math.min(escalaX, escalaY);

                // Evita realizar transformaciones con una escala inválida.
                if (escala <= 0) {
                    g2d.dispose();
                    return;
                }

                // Calcula el espacio vertical sobrante y lo divide entre dos
                // para centrar verticalmente el área de juego.
                double desplazamientoY = (getHeight() - 600 * escala) / 2;

                // Desplaza el origen de coordenadas y aplica una escala
                // uniforme sobre los ejes horizontal y vertical.
                g2d.translate(0, desplazamientoY);
                g2d.scale(escala, escala);

                // Recorre todas las entidades mediante polimorfismo.
                // Cada entidad ejecuta su propia implementación de dibujar()
                // sin necesidad de comprobar su tipo concreto.
                for (EntidadJuego entidad : partida.getEntidades()) {
                    if (entidad.isActiva()) {
                        entidad.dibujar(g2d);
                    }
                }

                // Libera los recursos de la copia del contexto gráfico.
                g2d.dispose();
            }
        };

        add(fondoJuego, BorderLayout.CENTER);

        // Bucle principal del videojuego implementado mediante un Timer.
        // Se ejecuta aproximadamente cada 16 milisegundos,
        // buscando alcanzar una frecuencia cercana a los 60 FPS.
        timerJuego = new Timer(16, e -> {

            // Comprueba el estado de las teclas para permitir
            // movimientos y disparos continuos mientras estén presionadas.
            if (izquierda) {
                partida.getJugador().moverIzquierda();
            }

            if (derecha) {
                partida.getJugador().moverDerecha();
            }

            if (disparando) {
                partida.dispararJugador();
            }

            // Actualiza la lógica de la partida, incluyendo entidades,
            // colisiones y condiciones de avance del videojuego.
            partida.actualizar();

            // Sincroniza la información del HUD con el estado de la partida.
            hud.actualizarVidas(partida.getJugador().getVidas());
            hud.actualizarPuntaje(partida.getPuntuacion());
            hud.actualizarOleada(partida.getNivelActual(), partida.getOleadaActual());

            // Solicita el redibujado del área de juego.
            fondoJuego.repaint();

            // Comprueba si el jugador perdió todas sus vidas
            // o si los enemigos alcanzaron la zona de invasión.
            if (partida.getJugador().sinVidas() || partida.isDerrotaPorInvasion()) {

                detenerAnimacion();

                // Detiene los efectos activos y reproduce el sonido de derrota.
                gestorAudios.detenerEfectos();
                gestorAudios.reproducirEfecto("NaveDestruida.wav");

                // Selecciona la pantalla de derrota según el modo de juego.
                if (partida.isModoPesadilla()) {
                    ventana.mostrarDerrotaPesadilla();
                } else {
                    ventana.mostrarPantalla("Derrota");
                }

            // Comprueba si se cumplieron las condiciones de victoria del nivel.
            } else if (partida.isNivelCompletado()) {

                detenerAnimacion();

                // El tercer nivel corresponde al jefe final.
                // Su finalización conduce a la pantalla de victoria definitiva.
                if (partida.getNivelActual() == 3) {
                    ventana.mostrarPantalla("VictoriaFinal");
                } else {
                    ventana.mostrarPantalla("Victoria");
                }
            }
        });

        configurarControles();
    }

    /**
     * Actualiza el ancho lógico del área de juego según las dimensiones
     * disponibles en la interfaz gráfica.
     * Permite aprovechar el espacio horizontal de diferentes pantallas
     * manteniendo las proporciones de las entidades.
     */
    private void actualizarDimensionesJuego() {

        int ancho = fondoJuego.getWidth();
        int alto = fondoJuego.getHeight();

        // Evita realizar cálculos cuando el componente todavía
        // no dispone de dimensiones válidas.
        if (ancho <= 0 || alto <= 0) {
            return;
        }

        // Calcula la misma escala utilizada durante el dibujo de las entidades.
        double escala = Math.min(ancho / 800.0, alto / 600.0);

        // Divide el ancho real por la escala para obtener
        // el ancho equivalente dentro del sistema de coordenadas del juego.
        EntidadJuego.setAnchoJuegoActual((int) (ancho / escala));
    }

    /**
     * Reinicia una partida normal desde el nivel inicial.
     * Crea una nueva instancia de Partida y actualiza el HUD.
     */
    public void reiniciarPartida() {

        detenerAnimacion();
        actualizarDimensionesJuego();

        // Reemplaza la partida anterior por una nueva instancia.
        partida = new Partida(gestorAudios);
        partida.iniciarPartida();

        hud.actualizarVidas(partida.getJugador().getVidas());
        hud.actualizarPuntaje(partida.getPuntuacion());
        hud.actualizarOleada(partida.getNivelActual(), partida.getOleadaActual());

        fondoJuego.repaint();
    }

    /**
     * Inicializa una nueva partida en el modo Pesadilla,
     * donde el jugador se enfrenta a oleadas continuas de enemigos.
     */
    public void reiniciarPesadilla() {

        detenerAnimacion();
        actualizarDimensionesJuego();

        partida = new Partida(gestorAudios);
        partida.iniciarPesadilla();

        // Restablece la información del HUD con los datos de la nueva partida.
        hud.actualizarVidas(partida.getJugador().getVidas());
        hud.actualizarPuntaje(partida.getPuntuacion());
        hud.actualizarOleada(partida.getNivelActual(), partida.getOleadaActual());

        fondoJuego.repaint();
    }

    /**
     * Consulta si la partida actual pertenece al modo Pesadilla.
     *
     * @return true si el modo Pesadilla está activo o false en caso contrario.
     */
    public boolean isModoPesadilla() {
        return partida.isModoPesadilla();
    }

    /**
     * Obtiene la oleada actual de la partida.
     *
     * @return número de la oleada actual.
     */
    public int getOleadaActual() {
        return partida.getOleadaActual();
    }

    /**
     * Sobrecarga del método reiniciarPartida que permite iniciar
     * una partida directamente desde un nivel determinado.
     * Se utiliza para el acceso mediante códigos secretos.
     *
     * @param nivel número del nivel que se desea iniciar.
     */
    public void reiniciarPartida(int nivel) {

        detenerAnimacion();
        actualizarDimensionesJuego();

        partida = new Partida(gestorAudios);
        partida.iniciarPartida(nivel);

        hud.actualizarVidas(partida.getJugador().getVidas());
        hud.actualizarPuntaje(partida.getPuntuacion());
        hud.actualizarOleada(partida.getNivelActual(), partida.getOleadaActual());

        fondoJuego.repaint();
    }

    /**
     * Configura los controles de movimiento y disparo del jugador.
     * Registra eventos independientes para presionar y liberar cada tecla.
     */
    private void configurarControles() {

        // Movimiento hacia la izquierda mediante la flecha izquierda.
        registrarTecla("pressed LEFT", () -> izquierda = true);
        registrarTecla("released LEFT", () -> izquierda = false);

        // Movimiento hacia la derecha mediante la flecha derecha.
        registrarTecla("pressed RIGHT", () -> derecha = true);
        registrarTecla("released RIGHT", () -> derecha = false);

        // Controles alternativos de movimiento mediante las teclas A y D.
        registrarTecla("pressed A", () -> izquierda = true);
        registrarTecla("released A", () -> izquierda = false);

        registrarTecla("pressed D", () -> derecha = true);
        registrarTecla("released D", () -> derecha = false);

        // Activa o desactiva el disparo continuo mediante la barra espaciadora.
        registrarTecla("pressed SPACE", () -> disparando = true);
        registrarTecla("released SPACE", () -> disparando = false);
    }

    /**
     * Registra una tecla y la vincula con una acción específica
     * mediante el sistema Key Bindings de Swing.
     * Utiliza Runnable como interfaz funcional para recibir
     * comportamientos definidos mediante expresiones lambda.
     *
     * @param tecla representación del evento de teclado.
     * @param accion comportamiento que se ejecutará al detectar el evento.
     */
    private void registrarTecla(String tecla, Runnable accion) {

        // InputMap relaciona el evento del teclado con un identificador.
        // WHEN_IN_FOCUSED_WINDOW permite detectar las teclas cuando
        // la ventana está enfocada, sin exigir el foco directo del panel.
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(tecla), tecla);

        // ActionMap relaciona el identificador con una acción.
        // Se utiliza una clase anónima de AbstractAction.
        getActionMap().put(tecla, new AbstractAction() {

            /**
             * Ejecuta la acción registrada únicamente cuando
             * la pantalla está visible y el temporizador está activo.
             *
             * @param e evento asociado a la acción.
             */
            @Override
            public void actionPerformed(ActionEvent e) {

                // Impide controlar la nave mientras la partida está pausada
                // o mientras se muestra otra pantalla.
                if (isShowing() && timerJuego.isRunning()) {
                    accion.run();
                }
            }
        });
    }

    /**
     * Activa la animación del fondo y el bucle principal del videojuego.
     */
    public void iniciarAnimacion() {
        fondoJuego.iniciarAnimacion();
        timerJuego.start();
    }

    /**
     * Avanza al siguiente nivel mediante la lógica de Partida
     * y actualiza la información correspondiente en la interfaz.
     */
    public void avanzarNivel() {

        partida.siguienteNivel();

        hud.actualizarOleada(partida.getNivelActual(), partida.getOleadaActual());

        fondoJuego.repaint();
    }

    /**
     * Detiene la animación del fondo y el bucle principal del videojuego.
     * Restablece los estados del teclado para evitar movimientos
     * o disparos involuntarios al continuar la partida.
     */
    public void detenerAnimacion() {

        fondoJuego.detenerAnimacion();
        timerJuego.stop();

        izquierda = false;
        derecha = false;
        disparando = false;
    }

    /**
     * Obtiene el nivel actual de la partida.
     *
     * @return número del nivel actual.
     */
    public int getNivelActual() {
        return partida.getNivelActual();
    }

    /**
     * Obtiene la puntuación acumulada durante la partida.
     *
     * @return cantidad de puntos obtenidos por el jugador.
     */
    public int getPuntuacion() {
        return partida.getPuntuacion();
    }

    /**
     * Actualiza el nombre del jugador mostrado en el HUD.
     *
     * @param nombre nombre ingresado por el jugador.
     */
    public void actualizarNombreJugador(String nombre) {
        hud.actualizarJugador(nombre);
    }
}