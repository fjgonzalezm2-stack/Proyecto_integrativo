package juego.ui;

import java.awt.AlphaComposite;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

import juego.fondo.AnimacionMenu;
import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

/**
 * Representa el menú principal del videojuego.
 * Gestiona los botones de navegación, el fondo animado,
 * el resplandor del título y la aparición progresiva de las opciones.
 */
public class PanelMenu extends JPanel {

    private JuegoFondo fondoMenu;
    private JPanel pnlTitulo;
    private JButton[] botones;
    private Timer timerMenu;
    private final AnimacionMenu animacionMenu = new AnimacionMenu();

    // Variables que controlan el pulso del título y la entrada de los botones.
    private double fase = 0;
    private int tiempoEntrada = 0;

    /**
     * Construye la interfaz del menú principal y configura sus eventos.
     *
     * @param ventana ventana principal encargada de cambiar las pantallas.
     */
    public PanelMenu(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        // Clase anónima que extiende el fondo para incorporar las animaciones del menú.
        fondoMenu = new JuegoFondo() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // Se crea una copia del contexto gráfico para no alterar el original.
                Graphics2D g2d = (Graphics2D) g.create();

                animacionMenu.dibujar(g2d, getWidth(), getHeight());

                g2d.dispose();
            }
        };

        fondoMenu.setLayout(new GridBagLayout());
        add(fondoMenu, BorderLayout.CENTER);

        // Contenedor transparente que organiza los elementos verticalmente.
        JPanel contenido = new JPanel();

        contenido.setOpaque(false);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));

        // Creación del título animado.
        pnlTitulo = crearTitulo();
        pnlTitulo.setAlignmentX(CENTER_ALIGNMENT);

        contenido.add(pnlTitulo);
        contenido.add(Box.createVerticalStrut(25));

        // GridBagLayout permite distribuir los botones en filas.
        JPanel pnlBotones = new JPanel(new GridBagLayout());
        pnlBotones.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 0, 3, 0);

        JButton btnInicio = crearBoton("INICIAR PARTIDA", 0);
        JButton btnPuntuaciones = crearBoton("PUNTUACIONES", 1);
        JButton btnOpciones = crearBoton("OPCIONES", 2);
        JButton btnCreditos = crearBoton("CRÉDITOS", 3);
        JButton btnControles = crearBoton("CONTROLES", 4);
        JButton btnCodigos = crearBoton("CÓDIGOS", 5);
        JButton btnSalir = crearBoton("SALIR", 6);

        // Arreglo que permite administrar todos los botones mediante ciclos.
        botones = new JButton[] {
            btnInicio,
            btnPuntuaciones,
            btnOpciones,
            btnCreditos,
            btnControles,
            btnCodigos,
            btnSalir
        };

        for (int i = 0; i < botones.length; i++) {
            gbc.gridy = i;
            pnlBotones.add(botones[i], gbc);
        }

        contenido.add(pnlBotones);
        contenido.add(Box.createVerticalStrut(15));

        // Indicación ubicada debajo de las opciones del menú.
        JLabel indicacion = new JLabel("SELECCIONA UNA OPCIÓN");

        indicacion.setFont(GestorFuentes.obtenerFuente(12f));
        indicacion.setForeground(new Color(160, 210, 170));
        indicacion.setAlignmentX(CENTER_ALIGNMENT);

        contenido.add(indicacion);

        fondoMenu.add(contenido);

        // Temporizador de 16 milisegundos que permite actualizar las
        // animaciones aproximadamente 60 veces por segundo.
        timerMenu = new Timer(16, e -> {

            animacionMenu.actualizar(fondoMenu.getWidth(), fondoMenu.getHeight());
            fondoMenu.repaint();

            // Incrementa la fase utilizada para generar el pulso del título.
            fase += 0.035;

            if (tiempoEntrada < 100) {
                tiempoEntrada++;
            }

            pnlTitulo.repaint();

            // Habilita los botones progresivamente según su posición en el arreglo.
            for (int i = 0; i < botones.length; i++) {

                botones[i].setEnabled(tiempoEntrada >= i * 5 + 15);
                botones[i].repaint();
            }
        });

        // Expresiones lambda que gestionan los eventos de los botones
        // y permiten navegar entre las pantallas del videojuego.
        btnInicio.addActionListener(e -> {
            ventana.mostrarPantalla("NombreJugador");
        });

        btnPuntuaciones.addActionListener(e -> {
            ventana.mostrarPantalla("Puntuaciones");
        });

        btnOpciones.addActionListener(e -> {
            ventana.mostrarPantalla("Opciones");
        });

        btnCreditos.addActionListener(e -> {
            ventana.mostrarPantalla("Creditos");
        });

        btnControles.addActionListener(e -> {
            ventana.mostrarPantalla("Controles");
        });

        btnCodigos.addActionListener(e -> {
            ventana.mostrarPantalla("Codigos");
        });

        btnSalir.addActionListener(e -> {
            ventana.salirJuego();
        });
    }

    /**
     * Crea un panel personalizado que dibuja el título del videojuego
     * utilizando la fuente retro y un efecto de resplandor.
     *
     * @return panel que contiene el título animado.
     */
    private JPanel crearTitulo() {

        // Clase anónima que sobrescribe el método de dibujo de JPanel.
        JPanel titulo = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2d = (Graphics2D) g.create();

                g2d.setFont(GestorFuentes.obtenerFuente(48f));

                dibujarTextoBrillante(g2d, "DEFENSORES", getWidth(), 60);
                dibujarTextoBrillante(g2d, "DE LA GALAXIA", getWidth(), 115);

                g2d.dispose();
            }
        };

        titulo.setOpaque(false);
        titulo.setPreferredSize(new Dimension(650, 140));
        titulo.setMaximumSize(new Dimension(650, 140));

        return titulo;
    }

    /**
     * Dibuja un texto blanco rodeado por un resplandor verde animado.
     *
     * @param g2d contexto gráfico utilizado para dibujar.
     * @param texto texto que se desea mostrar.
     * @param ancho ancho disponible para centrar el texto.
     * @param y posición vertical de la línea base del texto.
     */
    private void dibujarTextoBrillante(Graphics2D g2d, String texto, int ancho, int y) {

        FontMetrics fm = g2d.getFontMetrics();

        // Calcula la posición horizontal para centrar el texto.
        int x = (ancho - fm.stringWidth(texto)) / 2;

        // Math.sin genera una oscilación continua.
        // El cálculo mantiene el pulso entre 0.5 y 1 para variar el brillo.
        double pulso = 0.75 + 0.25 * Math.sin(fase);

        // Genera varias capas de resplandor alrededor del texto.
        for (int radio = 5; radio >= 1; radio--) {

            // Las capas interiores tienen mayor opacidad.
            int transparencia = (int) ((6 - radio) * 2 * pulso);

            g2d.setColor(new Color(0, 255, 40, transparencia));

            for (int dx = -radio; dx <= radio; dx++) {

                for (int dy = -radio; dy <= radio; dy++) {

                    // Ecuación de una región circular que limita el resplandor
                    // a los desplazamientos ubicados dentro del radio.
                    if (dx * dx + dy * dy <= radio * radio) {

                        g2d.drawString(texto, x + dx, y + dy);
                    }
                }
            }
        }

        // Dibuja el texto principal sobre las capas de resplandor.
        g2d.setColor(Color.WHITE);
        g2d.drawString(texto, x, y);
    }

    /**
     * Crea un botón personalizado con estilo arcade, aparición progresiva
     * y efectos visuales al pasar el cursor o recibir el foco.
     *
     * @param texto texto que mostrará el botón.
     * @param indice posición que determina su tiempo de aparición.
     * @return botón personalizado.
     */
    private JButton crearBoton(String texto, int indice) {

        // Clase anónima que personaliza la representación gráfica de JButton.
        JButton boton = new JButton(texto) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2d = (Graphics2D) g.create();

                // Math.min y Math.max limitan la opacidad entre 0 y 1.
                // El índice retrasa la aparición de cada botón.
                float opacidad = Math.max(0f, Math.min(1f, (tiempoEntrada - indice * 5) / 15f));

                // AlphaComposite aplica la transparencia a los elementos dibujados.
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacidad));

                // Detecta si el cursor está sobre el botón o si posee el foco.
                boolean seleccionado = getModel().isRollover() || isFocusOwner();

                // El operador ternario reduce el margen al seleccionar el botón,
                // haciendo que visualmente aumente de tamaño.
                int margen = seleccionado ? 3 : 8;

                int ancho = getWidth() - margen * 2;
                int alto = getHeight() - margen * 2;

                // Cambia el color del fondo según el estado del botón.
                if (seleccionado) {

                    g2d.setColor(new Color(0, 65, 15));

                } else {

                    g2d.setColor(new Color(0, 15, 5));
                }

                g2d.fillRect(margen, margen, ancho, alto);

                // Dibuja bordes adicionales para generar un resplandor.
                if (seleccionado) {

                    for (int i = 3; i >= 1; i--) {

                        g2d.setColor(new Color(0, 255, 40, 30));

                        g2d.drawRect(margen - i, margen - i, ancho + i * 2, alto + i * 2);
                    }
                }

                // Configura el color del borde principal.
                g2d.setColor(seleccionado ? Color.GREEN : new Color(0, 150, 55));

                g2d.drawRect(margen, margen, ancho, alto);

                // Aumenta el tamaño de la fuente y cambia su color al seleccionar.
                g2d.setFont(GestorFuentes.obtenerFuente(seleccionado ? 19f : 17f));

                g2d.setColor(seleccionado ? Color.WHITE : new Color(70, 255, 110));

                // FontMetrics permite obtener las dimensiones del texto
                // para centrarlo horizontal y verticalmente.
                FontMetrics fm = g2d.getFontMetrics();

                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();

                g2d.drawString(getText(), x, y);

                g2d.dispose();
            }
        };

        boton.setPreferredSize(new Dimension(340, 54));

        // Desactiva la apariencia predeterminada de Swing
        // para utilizar exclusivamente el diseño personalizado.
        boton.setOpaque(false);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setRolloverEnabled(true);

        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return boton;
    }

    /**
     * Reinicia y activa las animaciones al ingresar al menú principal.
     * Los botones permanecen deshabilitados hasta completar su aparición.
     */
    public void iniciarAnimacion() {

        tiempoEntrada = 0;
        fase = 0;
        animacionMenu.reiniciar();

        for (JButton boton : botones) {
            boton.setEnabled(false);
        }

        fondoMenu.iniciarAnimacion();
        timerMenu.start();
    }

    /**
     * Detiene las animaciones al abandonar el menú principal
     * para evitar actualizaciones gráficas innecesarias.
     */
    public void detenerAnimacion() {

        fondoMenu.detenerAnimacion();
        timerMenu.stop();
    }
}