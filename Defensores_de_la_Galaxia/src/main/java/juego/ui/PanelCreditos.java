package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.Timer;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

/**
 * Representa la pantalla de créditos del videojuego.
 * Presenta a los desarrolladores, reconocimientos, asistencia técnica
 * y recursos utilizados mediante un desplazamiento vertical automático.
 */
public class PanelCreditos extends JPanel {

    private JuegoFondo fondoCreditos;
    private JScrollPane scrollCreditos;
    private Timer timerCreditos;

    /**
     * Construye la pantalla de créditos, organiza su contenido
     * y configura el desplazamiento automático.
     *
     * @param ventana ventana principal encargada de administrar las pantallas.
     */
    public PanelCreditos(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        // Incorpora el fondo animado de estrellas.
        fondoCreditos = new JuegoFondo();
        fondoCreditos.setLayout(new BorderLayout());
        add(fondoCreditos, BorderLayout.CENTER);

        // Contenedor inferior que mantiene visible el botón de regreso
        // mientras los créditos se desplazan.
        JPanel pnlVolver = new JPanel(new FlowLayout());
        pnlVolver.setOpaque(false);
        pnlVolver.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // Configuración del botón con el estilo arcade del videojuego.
        JButton btnVolver = new JButton("VOLVER AL MENÚ");
        btnVolver.setFont(GestorFuentes.obtenerFuente(17f));
        btnVolver.setPreferredSize(new Dimension(340, 45));
        btnVolver.setBackground(new Color(0, 15, 5));
        btnVolver.setForeground(new Color(70, 255, 110));
        btnVolver.setFocusPainted(false);
        btnVolver.setContentAreaFilled(false);
        btnVolver.setOpaque(true);
        btnVolver.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Clase anónima que modifica la apariencia del botón
        // mediante los eventos del ratón.
        btnVolver.addMouseListener(new MouseAdapter() {

            /**
             * Resalta el botón cuando el cursor se posiciona sobre él.
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                btnVolver.setBackground(new Color(0, 65, 15));
                btnVolver.setForeground(Color.WHITE);
                btnVolver.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
            }

            /**
             * Recupera el diseño original cuando el cursor sale del botón.
             */
            @Override
            public void mouseExited(MouseEvent e) {
                btnVolver.setBackground(new Color(0, 15, 5));
                btnVolver.setForeground(new Color(70, 255, 110));
                btnVolver.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
            }
        });

        pnlVolver.add(btnVolver);
        fondoCreditos.add(pnlVolver, BorderLayout.SOUTH);

        // Expresión lambda que permite regresar al menú principal.
        btnVolver.addActionListener(e -> ventana.mostrarPantalla("Menu"));

        // Contenedor principal de los créditos.
        JPanel pnlIntegrantes = new JPanel(new GridBagLayout());
        pnlIntegrantes.setOpaque(false);

        // Agrega espacio al inicio y al final para que los créditos
        // aparezcan y desaparezcan progresivamente durante el desplazamiento.
        pnlIntegrantes.setBorder(BorderFactory.createEmptyBorder(400, 0, 400, 0));

        // Configura la distribución vertical de los componentes.
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 0, 10, 0);

        // Título del videojuego dividido en dos líneas.
        JLabel lblTitulo1 = new JLabel("DEFENSORES");
        lblTitulo1.setFont(GestorFuentes.obtenerFuente(40f));
        lblTitulo1.setForeground(Color.WHITE);
        pnlIntegrantes.add(lblTitulo1, gbc);

        JLabel lblTitulo2 = new JLabel("DE LA GALAXIA");
        lblTitulo2.setFont(GestorFuentes.obtenerFuente(40f));
        lblTitulo2.setForeground(Color.WHITE);

        gbc.gridy++;
        pnlIntegrantes.add(lblTitulo2, gbc);

        // Sección de desarrolladores del videojuego.
        JLabel lblDesarrolladores = new JLabel("DESARROLLADO POR");
        lblDesarrolladores.setFont(GestorFuentes.obtenerFuente(24f));
        lblDesarrolladores.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(70, 0, 25, 0);
        pnlIntegrantes.add(lblDesarrolladores, gbc);

        // Arreglo que almacena los nombres de los integrantes del proyecto.
        String[] integrantes = {
            "Isaac Millalén",
            "Francisco Gonzalez",
            "Javiera Pareja",
            "Joaquin León",
            "Nicolas Reyes"
        };

        // Genera una etiqueta por cada integrante mediante un ciclo for-each,
        // evitando repetir las instrucciones de creación y diseño.
        for (String nombre : integrantes) {

            JLabel lblNombre = new JLabel(nombre);
            lblNombre.setFont(GestorFuentes.obtenerFuente(20f));
            lblNombre.setForeground(Color.WHITE);

            gbc.gridy++;
            gbc.insets = new Insets(10, 0, 10, 0);
            pnlIntegrantes.add(lblNombre, gbc);
        }

        // Sección de reconocimiento a colaboradores del proyecto.
        JLabel lblReconocimiento = new JLabel("RECONOCIMIENTO");
        lblReconocimiento.setFont(GestorFuentes.obtenerFuente(24f));
        lblReconocimiento.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(60, 0, 20, 0);
        pnlIntegrantes.add(lblReconocimiento, gbc);

        JLabel lblCristobal = new JLabel("Cristobal Huenteo");
        lblCristobal.setFont(GestorFuentes.obtenerFuente(20f));
        lblCristobal.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 10, 0);
        pnlIntegrantes.add(lblCristobal, gbc);

        // Sección de herramientas utilizadas como asistencia técnica.
        JLabel lblAsistencia = new JLabel("ASISTENCIA TÉCNICA");
        lblAsistencia.setFont(GestorFuentes.obtenerFuente(24f));
        lblAsistencia.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(60, 0, 20, 0);
        pnlIntegrantes.add(lblAsistencia, gbc);

        String[] asistentes = {"ChatGPT - OpenAI", "Gemini - Google", "Claude — Anthropic"};

        // Recorre las herramientas de asistencia y genera sus etiquetas.
        for (String asistente : asistentes) {

            JLabel lblAsistente = new JLabel(asistente);
            lblAsistente.setFont(GestorFuentes.obtenerFuente(20f));
            lblAsistente.setForeground(Color.WHITE);

            gbc.gridy++;
            gbc.insets = new Insets(10, 0, 10, 0);
            pnlIntegrantes.add(lblAsistente, gbc);
        }

        JLabel lblApoyo = new JLabel("Apoyo en programación, diseño y resolución de errores.");
        lblApoyo.setFont(GestorFuentes.obtenerFuente(14f));
        lblApoyo.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(15, 0, 10, 0);
        pnlIntegrantes.add(lblApoyo, gbc);

        // Sección de créditos musicales del videojuego.
        JLabel lblMusica = new JLabel("MÚSICA UTILIZADA");
        lblMusica.setFont(GestorFuentes.obtenerFuente(28f));
        lblMusica.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(80, 0, 30, 0);
        pnlIntegrantes.add(lblMusica, gbc);

        // Arreglo bidimensional que almacena la información de cada canción.
        // Cada fila contiene la pantalla o nivel, el nombre de la canción
        // y los datos disponibles sobre su autor y procedencia.
        String[][] canciones = {
            {
                "MENÚ PRINCIPAL",
                "Battlerock Galaxy",
                "Compositor: Mahito Yokota",
                "Super Mario Galaxy - Nintendo (2007)"
            },
            {
                "NIVEL 1",
                "Fox",
                "Artista: Shirobon"
            },
            {
                "NIVEL 2",
                "On the Run",
                "Artista: Shirobon"
            },
            {
                "PAUSA",
                "Adventure",
                "Artista: Disasterpeace"
            },
            {
                "JEFE FINAL",
                "It Go",
                "Artista: answearingmachine",
                "A Dance of Fire and Ice - 7th Beat Games"
            },
            {
                "VICTORIA DE NIVEL",
                "To the Next Zone!",
                "Super R-Type"
            },
            {
                "VICTORIA FINAL",
                "Regain Control",
                "Artista: Shirobon"
            },
            {
                "MODO PESADILLA",
                "Every End...",
                "Artista: Dimrain47"
            },
            {
                "DERROTA Y DERROTA EN PESADILLA",
                "Interstellar Pathways",
                "Artista: OUT RUNNER"
            },
            {
                "CRÉDITOS",
                "Space Junk Road",
                "Compositor: Mahito Yokota",
                "Super Mario Galaxy - Nintendo (2007)"
            }
        };

        // El ciclo externo recorre las canciones y el interno
        // recorre los datos correspondientes a cada una.
        for (String[] cancion : canciones) {

            for (int i = 0; i < cancion.length; i++) {

                // continue permite omitir los datos vacíos
                // y continuar con la siguiente iteración.
                if (cancion[i].isEmpty()) {
                    continue;
                }

                JLabel lblCancion = new JLabel(cancion[i]);

                // La posición cero corresponde al nombre de la pantalla
                // o nivel, por lo que recibe un diseño diferente.
                if (i == 0) {
                    lblCancion.setFont(GestorFuentes.obtenerFuente(20f));
                    lblCancion.setForeground(Color.GREEN);
                    gbc.insets = new Insets(40, 0, 10, 0);
                } else {
                    lblCancion.setFont(GestorFuentes.obtenerFuente(16f));
                    lblCancion.setForeground(Color.WHITE);
                    gbc.insets = new Insets(5, 0, 5, 0);
                }

                gbc.gridy++;
                pnlIntegrantes.add(lblCancion, gbc);
            }
        }

        // Reconocimiento de la tipografía utilizada en las interfaces.
        JLabel lblTipografia = new JLabel("TIPOGRAFÍA");
        lblTipografia.setFont(GestorFuentes.obtenerFuente(24f));
        lblTipografia.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(80, 0, 20, 0);
        pnlIntegrantes.add(lblTipografia, gbc);

        JLabel lblFuente = new JLabel("Pixelify Sans");
        lblFuente.setFont(GestorFuentes.obtenerFuente(20f));
        lblFuente.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 10, 0);
        pnlIntegrantes.add(lblFuente, gbc);

        JLabel lblAutorFuente = new JLabel("Autor: Stefie Justprince");
        lblAutorFuente.setFont(GestorFuentes.obtenerFuente(16f));
        lblAutorFuente.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(5, 0, 5, 0);
        pnlIntegrantes.add(lblAutorFuente, gbc);

        // Información académica del proyecto integrativo.
        JLabel lblProyecto = new JLabel("PROYECTO INTEGRATIVO");
        lblProyecto.setFont(GestorFuentes.obtenerFuente(24f));
        lblProyecto.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(80, 0, 20, 0);
        pnlIntegrantes.add(lblProyecto, gbc);

        JLabel lblCarrera = new JLabel("Ingeniería Informática");
        lblCarrera.setFont(GestorFuentes.obtenerFuente(18f));
        lblCarrera.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 10, 0);
        pnlIntegrantes.add(lblCarrera, gbc);

        JLabel lblUniversidad = new JLabel("Universidad Católica Silva Henríquez");
        lblUniversidad.setFont(GestorFuentes.obtenerFuente(16f));
        lblUniversidad.setForeground(Color.WHITE);

        gbc.gridy++;
        pnlIntegrantes.add(lblUniversidad, gbc);

        JLabel lblAnio = new JLabel("2026");
        lblAnio.setFont(GestorFuentes.obtenerFuente(18f));
        lblAnio.setForeground(Color.WHITE);

        gbc.gridy++;
        pnlIntegrantes.add(lblAnio, gbc);

        // Mensaje de agradecimiento al finalizar los créditos.
        JLabel lblGracias = new JLabel("GRACIAS POR JUGAR");
        lblGracias.setFont(GestorFuentes.obtenerFuente(32f));
        lblGracias.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(100, 0, 30, 0);
        pnlIntegrantes.add(lblGracias, gbc);

        JLabel lblMensaje = new JLabel("La galaxia está a salvo...");
        lblMensaje.setFont(GestorFuentes.obtenerFuente(18f));
        lblMensaje.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 20, 0);
        pnlIntegrantes.add(lblMensaje, gbc);

        // JScrollPane permite visualizar contenido que supera
        // las dimensiones disponibles de la pantalla.
        scrollCreditos = new JScrollPane(pnlIntegrantes);

        // Mantiene transparente el área visible de los créditos
        // para permitir la visualización del fondo de estrellas.
        scrollCreditos.setOpaque(false);
        scrollCreditos.getViewport().setOpaque(false);
        scrollCreditos.setBorder(BorderFactory.createEmptyBorder());

        // Oculta las barras de desplazamiento sin eliminar
        // la posibilidad de desplazar el contenido.
        scrollCreditos.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollCreditos.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);

        // Define el incremento utilizado para el desplazamiento manual.
        scrollCreditos.getVerticalScrollBar().setUnitIncrement(20);

        fondoCreditos.add(scrollCreditos, BorderLayout.CENTER);

        // Temporizador que aumenta la posición vertical en un píxel
        // cada 25 milisegundos, generando un desplazamiento automático
        // de aproximadamente 40 píxeles por segundo.
        timerCreditos = new Timer(25, e -> {

            JScrollBar barra = scrollCreditos.getVerticalScrollBar();
            barra.setValue(barra.getValue() + 1);
        });

        // Al utilizar la rueda del ratón, se reinicia el temporizador
        // con una espera inicial de 2000 milisegundos (2 segundos).
        // Esto permite consultar los créditos manualmente antes de
        // recuperar el desplazamiento automático.
        scrollCreditos.addMouseWheelListener(e -> {
            timerCreditos.setInitialDelay(2000);
            timerCreditos.restart();
        });
    }

    /**
     * Activa el fondo animado y reinicia el desplazamiento de los créditos
     * desde su posición inicial cada vez que se ingresa a la pantalla.
     */
    public void iniciarAnimacion() {

        fondoCreditos.iniciarAnimacion();

        // Regresa al inicio del contenido.
        scrollCreditos.getVerticalScrollBar().setValue(0);

        // Recupera la espera inicial de 25 milisegundos
        // en caso de que se haya utilizado anteriormente la rueda del ratón.
        timerCreditos.setInitialDelay(25);
        timerCreditos.start();
    }

    /**
     * Detiene el fondo animado y el desplazamiento automático
     * al abandonar la pantalla de créditos.
     */
    public void detenerAnimacion() {

        fondoCreditos.detenerAnimacion();
        timerCreditos.stop();
    }
}