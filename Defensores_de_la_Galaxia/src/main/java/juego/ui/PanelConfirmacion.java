package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

/**
 * Representa la pantalla de confirmación del videojuego.
 * Advierte al jugador sobre la pérdida del progreso de la partida
 * y permite confirmar o cancelar el regreso al menú principal.
 */
public class PanelConfirmacion extends JPanel {

    private JuegoFondo fondoConfirmacion;

    /**
     * Construye la interfaz de confirmación y configura
     * las acciones de sus botones.
     *
     * @param ventana ventana principal encargada de administrar las pantallas.
     */
    public PanelConfirmacion(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        // Incorpora el fondo animado de estrellas.
        fondoConfirmacion = new JuegoFondo();
        fondoConfirmacion.setLayout(new BorderLayout());
        add(fondoConfirmacion, BorderLayout.CENTER);

        // Contenedor transparente que organiza los componentes
        // de la pantalla de confirmación.
        JPanel pnlConfirmacion = new JPanel(new GridBagLayout());
        pnlConfirmacion.setOpaque(false);

        // Configura la posición inicial y separación de los componentes.
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 0, 25, 0);

        // Pregunta principal de confirmación.
        JLabel lblPregunta = new JLabel("¿VOLVER AL MENÚ?");
        lblPregunta.setFont(GestorFuentes.obtenerFuente(36f));
        lblPregunta.setForeground(Color.WHITE);

        pnlConfirmacion.add(lblPregunta, gbc);

        // Advertencia dividida en dos líneas de color rojo
        // para destacar las consecuencias de abandonar la partida.
        JLabel lblAdvertencia = new JLabel("PERDERÁS EL PROGRESO");
        lblAdvertencia.setFont(GestorFuentes.obtenerFuente(17f));
        lblAdvertencia.setForeground(Color.RED);

        gbc.gridy++;
        gbc.insets = new Insets(5, 0, 5, 0);
        pnlConfirmacion.add(lblAdvertencia, gbc);

        JLabel lblAdvertencia2 = new JLabel("DE LA PARTIDA ACTUAL");
        lblAdvertencia2.setFont(GestorFuentes.obtenerFuente(17f));
        lblAdvertencia2.setForeground(Color.RED);

        gbc.gridy++;
        pnlConfirmacion.add(lblAdvertencia2, gbc);

        // Botón rojo que representa la acción de abandonar la partida.
        JButton btnConfirmar = crearBoton("SÍ, VOLVER AL MENÚ", Color.RED);

        gbc.gridy++;
        gbc.insets = new Insets(35, 0, 10, 0);
        pnlConfirmacion.add(btnConfirmar, gbc);

        // Botón verde que permite cancelar la acción
        // y conservar el progreso de la partida.
        JButton btnCancelar = crearBoton("CANCELAR", Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 10, 0);
        pnlConfirmacion.add(btnCancelar, gbc);

        // Expresiones lambda que definen las acciones de confirmación
        // y cancelación mediante los métodos de VentanaPrincipal.
        btnConfirmar.addActionListener(e -> ventana.mostrarPantalla("Menu"));

        btnCancelar.addActionListener(e -> ventana.cancelarConfirmacion());

        fondoConfirmacion.add(pnlConfirmacion, BorderLayout.CENTER);
    }

    /**
     * Crea un botón personalizado cuyo diseño depende del color recibido.
     * Permite reutilizar las instrucciones de configuración y diferenciar
     * visualmente las acciones de confirmación y cancelación.
     *
     * @param texto texto que mostrará el botón.
     * @param color color principal del botón y su borde.
     * @return botón con su diseño y eventos configurados.
     */
    private JButton crearBoton(String texto, Color color) {

        JButton boton = new JButton(texto);
        boton.setFont(GestorFuentes.obtenerFuente(17f));
        boton.setPreferredSize(new Dimension(340, 45));
        boton.setForeground(color);
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setBorder(BorderFactory.createLineBorder(color));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Establece un fondo oscuro de acuerdo con el color recibido.
        // El rojo representa la confirmación y el verde la cancelación.
        if (color.equals(Color.RED)) {
            boton.setBackground(new Color(30, 0, 0));
        } else {
            boton.setBackground(new Color(0, 15, 5));
        }

        // Clase anónima de MouseAdapter que permite modificar
        // la apariencia del botón mediante los eventos del ratón.
        boton.addMouseListener(new MouseAdapter() {

            /**
             * Resalta el botón cuando el cursor se posiciona sobre él,
             * utilizando un fondo más intenso según su color original.
             *
             * @param e evento del ratón.
             */
            @Override
            public void mouseEntered(MouseEvent e) {

                // Selecciona el color de resaltado según el tipo de botón.
                if (color.equals(Color.RED)) {
                    boton.setBackground(new Color(90, 0, 0));
                } else {
                    boton.setBackground(new Color(0, 65, 15));
                }

                // Aumenta el contraste del texto y el grosor del borde.
                boton.setForeground(Color.WHITE);
                boton.setBorder(BorderFactory.createLineBorder(color, 2));
            }

            /**
             * Recupera los colores y el borde originales
             * cuando el cursor abandona el botón.
             *
             * @param e evento del ratón.
             */
            @Override
            public void mouseExited(MouseEvent e) {

                if (color.equals(Color.RED)) {
                    boton.setBackground(new Color(30, 0, 0));
                } else {
                    boton.setBackground(new Color(0, 15, 5));
                }

                boton.setForeground(color);
                boton.setBorder(BorderFactory.createLineBorder(color));
            }
        });

        return boton;
    }

    /**
     * Activa la animación del fondo al ingresar
     * a la pantalla de confirmación.
     */
    public void iniciarAnimacion() {
        fondoConfirmacion.iniciarAnimacion();
    }

    /**
     * Detiene la animación del fondo al abandonar la pantalla
     * para evitar actualizaciones gráficas innecesarias.
     */
    public void detenerAnimacion() {
        fondoConfirmacion.detenerAnimacion();
    }
}