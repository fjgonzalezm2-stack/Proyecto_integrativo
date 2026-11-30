package juego.ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.font.TextAttribute;
import java.util.Map;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import juego.fuentes.GestorFuentes;

/**
 * Representa la pantalla de resultados del modo Pesadilla.
 * Muestra la puntuación final y la cantidad de oleadas superadas
 * durante la partida, permitiendo reintentar o regresar al menú principal.
 */
public class PantallaPesadilla extends JPanel {

    // Indicadores que almacenan visualmente los resultados de la partida.
    private JLabel lblPuntuacion;
    private JLabel lblOleadas;

    /**
     * Construye la interfaz de resultados del modo Pesadilla
     * y configura las acciones asociadas a sus botones.
     *
     * @param ventana ventana principal encargada de administrar las pantallas.
     */
    public PantallaPesadilla(VentanaPrincipal ventana) {

        // Permite centrar el contenido dentro de la pantalla.
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        // Contenedor transparente que distribuye los componentes
        // verticalmente mediante BoxLayout.
        JPanel contenido = new JPanel();
        contenido.setOpaque(false);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));

        // Título principal de la pantalla de resultados.
        // TextAttribute.TRACKING aumenta la separación entre caracteres.
        JLabel lblTitulo = new JLabel("BUEN INTENTO");
        lblTitulo.setFont(GestorFuentes.obtenerFuente(48f).deriveFont(Map.of(TextAttribute.TRACKING, 0.25f)));
        lblTitulo.setForeground(Color.RED);
        lblTitulo.setAlignmentX(CENTER_ALIGNMENT);

        // Mensaje que representa el carácter continuo del modo Pesadilla.
        JLabel lblMensaje = new JLabel("La pesadilla nunca termina.");
        lblMensaje.setFont(GestorFuentes.obtenerFuente(18f));
        lblMensaje.setForeground(Color.WHITE);
        lblMensaje.setAlignmentX(CENTER_ALIGNMENT);

        // Indicador que muestra la puntuación obtenida durante la partida.
        lblPuntuacion = new JLabel("Puntuación final: 0");
        lblPuntuacion.setFont(GestorFuentes.obtenerFuente(20f));
        lblPuntuacion.setForeground(Color.WHITE);
        lblPuntuacion.setAlignmentX(CENTER_ALIGNMENT);

        // Indicador que muestra la cantidad de oleadas completadas.
        lblOleadas = new JLabel("Oleadas superadas: 0");
        lblOleadas.setFont(GestorFuentes.obtenerFuente(20f));
        lblOleadas.setForeground(Color.WHITE);
        lblOleadas.setAlignmentX(CENTER_ALIGNMENT);

        // Creación de los botones mediante un método reutilizable.
        JButton btnReintentar = crearBoton("REINTENTAR");
        JButton btnMenu = crearBoton("REGRESAR AL MENÚ");

        // Expresión lambda que solicita iniciar nuevamente el modo Pesadilla.
        btnReintentar.addActionListener(e -> {
            ventana.iniciarPesadilla();
        });

        // Expresión lambda que permite regresar al menú principal.
        btnMenu.addActionListener(e -> {
            ventana.mostrarPantalla("Menu");
        });

        // Distribuye los componentes verticalmente.
        // createVerticalStrut establece espacios de tamaño fijo
        // entre los mensajes, indicadores y botones.
        contenido.add(lblTitulo);
        contenido.add(Box.createVerticalStrut(25));
        contenido.add(lblMensaje);
        contenido.add(Box.createVerticalStrut(35));
        contenido.add(lblPuntuacion);
        contenido.add(Box.createVerticalStrut(10));
        contenido.add(lblOleadas);
        contenido.add(Box.createVerticalStrut(65));
        contenido.add(btnReintentar);
        contenido.add(Box.createVerticalStrut(10));
        contenido.add(btnMenu);

        add(contenido);
    }

    /**
     * Actualiza los indicadores con los resultados obtenidos
     * por el jugador al finalizar una partida del modo Pesadilla.
     * Permite reutilizar la misma pantalla para diferentes partidas.
     *
     * @param puntuacion cantidad total de puntos obtenidos.
     * @param oleadas cantidad de oleadas superadas por el jugador.
     */
    public void actualizarResultados(int puntuacion, int oleadas) {

        // Incorpora los valores recibidos a las etiquetas correspondientes.
        lblPuntuacion.setText("Puntuación final: " + puntuacion);
        lblOleadas.setText("Oleadas superadas: " + oleadas);
    }

    /**
     * Crea un botón personalizado con el estilo del modo Pesadilla.
     * Configura su apariencia y los efectos visuales del cursor.
     *
     * @param texto texto que mostrará el botón.
     * @return botón con su diseño y eventos configurados.
     */
    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);

        // Configura un diseño sin fondo ni borde visible.
        boton.setFont(GestorFuentes.obtenerFuente(16f));
        boton.setForeground(Color.WHITE);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);

        // Centra el botón y su texto dentro del contenedor.
        boton.setAlignmentX(CENTER_ALIGNMENT);
        boton.setHorizontalAlignment(SwingConstants.CENTER);
        boton.setMaximumSize(new Dimension(380, 35));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Clase anónima de MouseAdapter que permite modificar
        // la apariencia del botón mediante eventos del ratón.
        boton.addMouseListener(new MouseAdapter() {

            /**
             * Resalta el botón mediante el color rojo y agrega
             * elementos decorativos a ambos lados del texto.
             *
             * @param e evento del ratón.
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setForeground(Color.RED);
                boton.setText("────  " + texto + "  ────");
            }

            /**
             * Recupera el color y el texto originales
             * cuando el cursor abandona el botón.
             *
             * @param e evento del ratón.
             */
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setForeground(Color.WHITE);
                boton.setText(texto);
            }
        });

        return boton;
    }
}