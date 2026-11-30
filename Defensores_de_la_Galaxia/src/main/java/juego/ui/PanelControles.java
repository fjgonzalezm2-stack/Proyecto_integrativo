package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

/**
 * Representa la pantalla de controles del videojuego.
 * Muestra las teclas disponibles y las acciones que puede realizar
 * el jugador durante una partida.
 */
public class PanelControles extends JPanel {

    private JuegoFondo fondoControles;

    /**
     * Construye la interfaz de controles y organiza las teclas
     * junto con sus respectivas acciones.
     *
     * @param ventana ventana principal encargada de administrar las pantallas.
     */
    public PanelControles(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        // Incorpora el fondo animado de estrellas.
        fondoControles = new JuegoFondo();
        fondoControles.setLayout(new GridBagLayout());
        add(fondoControles, BorderLayout.CENTER);

        // BorderLayout permite separar el título, los controles
        // y el botón de regreso en diferentes regiones.
        JPanel contenido = new JPanel(new BorderLayout(0, 35));
        contenido.setOpaque(false);

        // Configuración del título de la pantalla.
        JLabel lblControles = new JLabel("CONTROLES");
        lblControles.setFont(GestorFuentes.obtenerFuente(40f));
        lblControles.setForeground(Color.WHITE);
        lblControles.setHorizontalAlignment(SwingConstants.CENTER);

        contenido.add(lblControles, BorderLayout.NORTH);

        // Panel que organiza las teclas y sus acciones mediante filas y columnas.
        JPanel pnlTeclas = new JPanel(new GridBagLayout());
        pnlTeclas.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 25, 15, 25);

        // Arreglo bidimensional que permite agrupar una o varias teclas
        // correspondientes a una misma acción del videojuego.
        String[][] teclas = {
            {"←", "→"},
            {"A", "D"},
            {"ESPACIO"},
            {"P"},
            {"ESC"}
        };

        // Arreglo unidimensional que almacena las acciones.
        // Cada posición corresponde al mismo índice del arreglo de teclas.
        String[] acciones = {
            "MOVER LA NAVE",
            "MOVIMIENTO ALTERNATIVO",
            "DISPARAR",
            "PAUSAR / CONTINUAR",
            "VOLVER AL MENÚ"
        };

        // Recorre los grupos de teclas y los relaciona con sus acciones.
        for (int i = 0; i < teclas.length; i++) {

            // FlowLayout distribuye horizontalmente las teclas de cada grupo
            // con una separación de 10 píxeles entre ellas.
            JPanel grupoTeclas = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
            grupoTeclas.setOpaque(false);

            // Recorre las teclas del grupo actual y genera su representación gráfica.
            for (String tecla : teclas[i]) {
                grupoTeclas.add(crearTecla(tecla));
            }

            JLabel lblAccion = new JLabel(acciones[i]);
            lblAccion.setFont(GestorFuentes.obtenerFuente(17f));
            lblAccion.setForeground(Color.WHITE);

            // El índice determina la fila donde se mostrarán los componentes.
            gbc.gridy = i;

            // Primera columna: representación gráfica de las teclas.
            gbc.gridx = 0;
            gbc.anchor = GridBagConstraints.CENTER;
            pnlTeclas.add(grupoTeclas, gbc);

            // Segunda columna: descripción de la acción alineada a la izquierda.
            gbc.gridx = 1;
            gbc.anchor = GridBagConstraints.WEST;
            pnlTeclas.add(lblAccion, gbc);
        }

        contenido.add(pnlTeclas, BorderLayout.CENTER);

        // Contenedor inferior para el botón de regreso.
        JPanel pnlVolver = new JPanel(new FlowLayout());
        pnlVolver.setOpaque(false);

        // Configuración del botón con el estilo arcade del videojuego.
        JButton btnVolver = new JButton("VOLVER");
        btnVolver.setFont(GestorFuentes.obtenerFuente(17f));
        btnVolver.setPreferredSize(new Dimension(340, 45));
        btnVolver.setBackground(new Color(0, 15, 5));
        btnVolver.setForeground(new Color(70, 255, 110));
        btnVolver.setFocusPainted(false);
        btnVolver.setContentAreaFilled(false);
        btnVolver.setOpaque(true);
        btnVolver.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Clase anónima de MouseAdapter que permite modificar
        // la apariencia del botón según la posición del cursor.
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
             * Recupera la apariencia original cuando el cursor sale del botón.
             */
            @Override
            public void mouseExited(MouseEvent e) {
                btnVolver.setBackground(new Color(0, 15, 5));
                btnVolver.setForeground(new Color(70, 255, 110));
                btnVolver.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
            }
        });

        // Expresión lambda que permite regresar a la pantalla de origen,
        // ya sea el menú principal o la pantalla de pausa.
        btnVolver.addActionListener(e -> ventana.volverDesdeControles());

        pnlVolver.add(btnVolver);
        contenido.add(pnlVolver, BorderLayout.SOUTH);

        fondoControles.add(contenido);
    }

    /**
     * Crea una representación gráfica de una tecla mediante JLabel.
     * Adapta sus dimensiones y fuente según el texto recibido.
     *
     * @param texto nombre o símbolo de la tecla.
     * @return etiqueta personalizada que representa la tecla.
     */
    private JLabel crearTecla(String texto) {

        JLabel tecla = new JLabel(texto, SwingConstants.CENTER);
        tecla.setFont(GestorFuentes.obtenerFuente(18f));
        tecla.setForeground(Color.GREEN);
        tecla.setBackground(new Color(0, 30, 10));
        tecla.setOpaque(true);
        tecla.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));

        // Ajusta el ancho de la representación según el tamaño
        // del texto de cada tecla.
        if (texto.equals("ESPACIO")) {
            tecla.setPreferredSize(new Dimension(160, 45));
        } else if (texto.equals("ESC")) {
            tecla.setPreferredSize(new Dimension(80, 45));
        } else {
            tecla.setPreferredSize(new Dimension(50, 45));
        }

        // Utiliza una fuente diferente para asegurar que los símbolos
        // de las flechas se representen correctamente.
        if (texto.equals("←") || texto.equals("→")) {
            tecla.setFont(new Font("Dialog", Font.BOLD, 25));
        }

        return tecla;
    }

    /**
     * Activa la animación del fondo al ingresar a la pantalla de controles.
     */
    public void iniciarAnimacion() {
        fondoControles.iniciarAnimacion();
    }

    /**
     * Detiene la animación del fondo al abandonar la pantalla de controles
     * para evitar actualizaciones gráficas innecesarias.
     */
    public void detenerAnimacion() {
        fondoControles.detenerAnimacion();
    }
}