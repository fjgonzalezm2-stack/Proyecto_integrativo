/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.JWindow;
import javax.swing.SwingConstants;
import javax.swing.Timer;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

/**
 * Representa la pantalla de carga inicial del videojuego.
 * Presenta una animación de progreso con un diseño arcade
 * antes de mostrar la ventana principal.
 */
public class PantallaCarga {

    private JProgressBar barra;
    private JLabel lbltextoCarga;
    private JLabel lblPorcentaje;

    // Almacena el porcentaje de progreso de la animación.
    private int progreso = 0;

    /**
     * Construye y muestra la pantalla de carga.
     * Configura sus componentes gráficos y temporizadores
     * para realizar la transición hacia la ventana principal.
     */
    public void mostrarCarga() {

        // JWindow permite crear una ventana sin barra de título
        // ni botones de minimizar, maximizar o cerrar.
        JWindow winCarga = new JWindow();

        winCarga.setSize(500, 500);

        // Centra la ventana respecto a la pantalla.
        winCarga.setLocationRelativeTo(null);
        winCarga.setLayout(new BorderLayout());

        // Incorpora el fondo animado de estrellas.
        JuegoFondo pnlCarga = new JuegoFondo();

        // Utiliza posicionamiento absoluto para establecer
        // manualmente las dimensiones y posiciones de los componentes.
        pnlCarga.setLayout(null);
        pnlCarga.setBackground(Color.BLACK);

        // Título principal dividido en dos etiquetas.
        JLabel titulo1 = new JLabel("DEFENSORES", SwingConstants.CENTER);
        titulo1.setFont(GestorFuentes.obtenerFuente(30f));
        titulo1.setForeground(Color.WHITE);
        titulo1.setBounds(0, 125, 500, 45);
        pnlCarga.add(titulo1);

        JLabel titulo2 = new JLabel("DE LA GALAXIA", SwingConstants.CENTER);
        titulo2.setFont(GestorFuentes.obtenerFuente(30f));
        titulo2.setForeground(Color.WHITE);
        titulo2.setBounds(0, 170, 500, 45);
        pnlCarga.add(titulo2);

        // Etiqueta que muestra las diferentes etapas de la animación.
        lbltextoCarga = new JLabel("CARGANDO...", SwingConstants.CENTER);
        lbltextoCarga.setFont(GestorFuentes.obtenerFuente(15f));
        lbltextoCarga.setForeground(Color.GREEN);
        lbltextoCarga.setBounds(50, 255, 400, 30);
        pnlCarga.add(lbltextoCarga);

        // Clase anónima de JProgressBar que permite personalizar
        // el dibujo de la barra de progreso con un estilo segmentado.
        barra = new JProgressBar(0, 100) {

            /**
             * Dibuja la barra de progreso mediante segmentos rectangulares
             * que se activan según el porcentaje de carga alcanzado.
             *
             * @param g contexto gráfico utilizado para dibujar.
             */
            @Override
            protected void paintComponent(Graphics g) {

                // Crea una copia del contexto gráfico para realizar el dibujo
                // sin modificar el contexto original.
                Graphics2D g2d = (Graphics2D) g.create();

                int ancho = getWidth();
                int alto = getHeight();

                // Dibuja el fondo oscuro de la barra.
                g2d.setColor(new Color(0, 20, 5));
                g2d.fillRect(0, 0, ancho, alto);

                // Dibuja el borde verde que delimita la barra.
                g2d.setColor(Color.GREEN);
                g2d.drawRect(0, 0, ancho - 1, alto - 1);

                // Establece la cantidad total de segmentos.
                int segmentos = 20;

                // Calcula el ancho de cada segmento descontando
                // ocho píxeles correspondientes a los márgenes laterales.
                int anchoSegmento = (ancho - 8) / segmentos;

                // Convierte el porcentaje actual en una cantidad
                // proporcional de segmentos activos.
                int segmentosActivos = getValue() * segmentos / 100;

                // Dibuja únicamente los segmentos correspondientes
                // al porcentaje de progreso alcanzado.
                for (int i = 0; i < segmentosActivos; i++) {

                    // Calcula la posición horizontal de cada segmento.
                    // Los márgenes y la separación permiten distinguirlos.
                    g2d.fillRect(4 + i * anchoSegmento, 4, anchoSegmento - 3, alto - 8);
                }

                // Libera los recursos de la copia del contexto gráfico.
                g2d.dispose();
            }
        };

        // Configura la posición y el estado inicial de la barra.
        barra.setBounds(50, 305, 400, 22);
        barra.setValue(0);
        barra.setBorderPainted(false);
        barra.setOpaque(false);
        pnlCarga.add(barra);

        // Etiqueta que representa numéricamente el porcentaje de progreso.
        lblPorcentaje = new JLabel("0%", SwingConstants.CENTER);
        lblPorcentaje.setFont(GestorFuentes.obtenerFuente(18f));
        lblPorcentaje.setForeground(Color.GREEN);
        lblPorcentaje.setBounds(50, 340, 400, 30);

        pnlCarga.add(lblPorcentaje);

        // Incorpora el contenido y hace visible la ventana de carga.
        winCarga.add(pnlCarga);
        winCarga.setVisible(true);

        // Inicia la animación de estrellas y restablece el progreso.
        pnlCarga.iniciarAnimacion();

        progreso = 0;

        // Temporizador que simula el progreso de carga.
        // Utiliza una expresión lambda que incrementa el porcentaje
        // aproximadamente cada 33 milisegundos.
        Timer timerCarga = new Timer(33, e -> {

            progreso++;

            // Actualiza la barra gráfica y el porcentaje mostrado.
            barra.setValue(progreso);
            lblPorcentaje.setText(progreso + "%");

            // Modifica el mensaje según la etapa de la animación.
            if (progreso < 30) {

                lbltextoCarga.setText("CARGANDO...");

            } else if (progreso < 70) {

                lbltextoCarga.setText("PREPARANDO RECURSOS...");

            } else {

                lbltextoCarga.setText("INICIANDO...");
            }

            // Comprueba si la animación alcanzó el 100 %.
            if (progreso >= 100) {

                // Obtiene el temporizador que generó el evento
                // mediante una conversión de tipo y lo detiene.
                ((Timer) e.getSource()).stop();

                // Segundo temporizador que mantiene visible la pantalla
                // durante 500 milisegundos adicionales antes de cerrarla.
                Timer espera = new Timer(500, evento -> {

                    // Detiene el fondo animado y libera los recursos
                    // asociados a la ventana de carga.
                    pnlCarga.detenerAnimacion();
                    winCarga.dispose();

                    // Crea y muestra la ventana principal del videojuego.
                    VentanaPrincipal ventana = new VentanaPrincipal();

                    ventana.setVisible(true);
                });

                // Configura el segundo temporizador para ejecutarse
                // una sola vez y evitar crear múltiples ventanas.
                espera.setRepeats(false);
                espera.start();
            }
        });

        // Inicia el temporizador encargado del progreso de carga.
        timerCarga.start();
    }
}