package juego.ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

/**
 * Representa la pantalla de registro del nombre del jugador.
 * Permite iniciar una partida en modo normal o Pesadilla,
 * validando previamente el nombre ingresado.
 * Hereda de JuegoFondo para reutilizar la animación de estrellas.
 */
public class PanelNombreJugador extends JuegoFondo {

    private JTextField txtNombre;
    private JButton btnComenzar;
    private JButton btnVolver;
    private JLabel titulo;

    // Determina el modo de juego que se iniciará al validar el nombre.
    private boolean modoPesadilla = false;

    /**
     * Construye la interfaz de registro del jugador y configura
     * los eventos asociados a sus componentes.
     *
     * @param ventana ventana principal encargada de administrar las partidas.
     */
    public PanelNombreJugador(VentanaPrincipal ventana) {

        setLayout(new GridBagLayout());

        // Organiza los cinco componentes en una columna
        // con una separación vertical de 20 píxeles.
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new GridLayout(5, 1, 0, 20));

        // Título que cambia dependiendo del modo de juego seleccionado.
        titulo = new JLabel("NUEVA PARTIDA");
        titulo.setFont(GestorFuentes.obtenerFuente(36f));
        titulo.setForeground(Color.WHITE);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        // Indicación que solicita al jugador ingresar su nombre.
        JLabel lblNombre = new JLabel("INGRESE SU NOMBRE");
        lblNombre.setFont(GestorFuentes.obtenerFuente(16f));
        lblNombre.setForeground(Color.WHITE);
        lblNombre.setHorizontalAlignment(SwingConstants.CENTER);

        // Configuración del campo de texto con el estilo arcade.
        txtNombre = new JTextField(20);
        txtNombre.setFont(GestorFuentes.obtenerFuente(20f));
        txtNombre.setHorizontalAlignment(JTextField.CENTER);
        txtNombre.setBackground(new Color(0, 15, 5));
        txtNombre.setForeground(Color.GREEN);

        // Personaliza el cursor de escritura y la selección del texto.
        txtNombre.setCaretColor(Color.GREEN);
        txtNombre.setSelectionColor(new Color(0, 100, 30));
        txtNombre.setSelectedTextColor(Color.WHITE);
        txtNombre.setPreferredSize(new Dimension(400, 45));
        txtNombre.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));

        // Creación de los botones mediante un método reutilizable.
        btnComenzar = crearBoton("COMENZAR PARTIDA");
        btnVolver = crearBoton("VOLVER AL MENÚ");

        // Incorpora los componentes siguiendo el orden de las filas.
        panel.add(titulo);
        panel.add(lblNombre);
        panel.add(txtNombre);
        panel.add(btnComenzar);
        panel.add(btnVolver);

        add(panel);

        // Expresión lambda que valida el nombre al presionar el botón.
        btnComenzar.addActionListener(e -> validarNombre(ventana));

        // Permite validar el nombre mediante la tecla Enter
        // mientras el campo de texto tiene el foco.
        txtNombre.addActionListener(e -> validarNombre(ventana));

        // Limpia el nombre y restablece el modo normal
        // antes de regresar al menú principal.
        btnVolver.addActionListener(e -> {

            limpiarNombre();
            configurarModo(false);
            ventana.mostrarPantalla("Menu");
        });
    }

    /**
     * Configura la interfaz según el modo de juego seleccionado.
     * Permite reutilizar la misma pantalla para el modo normal
     * y el modo Pesadilla sin crear una clase adicional.
     *
     * @param modoPesadilla true para el modo Pesadilla
     *                      o false para el modo normal.
     */
    public void configurarModo(boolean modoPesadilla) {

        // Utiliza this para diferenciar el atributo de la clase
        // del parámetro recibido por el método.
        this.modoPesadilla = modoPesadilla;

        // Modifica el título, su color y el texto del botón
        // dependiendo del modo de juego seleccionado.
        if (modoPesadilla) {

            titulo.setText("MODO PESADILLA");
            titulo.setForeground(new Color(255, 50, 50));
            btnComenzar.setText("COMENZAR PESADILLA");

        } else {

            titulo.setText("NUEVA PARTIDA");
            titulo.setForeground(Color.WHITE);
            btnComenzar.setText("COMENZAR PARTIDA");
        }
    }

    /**
     * Crea un botón personalizado con el estilo arcade del videojuego
     * y configura sus efectos visuales al pasar el cursor.
     *
     * @param texto texto que mostrará el botón.
     * @return botón con su diseño y eventos configurados.
     */
    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);
        boton.setFont(GestorFuentes.obtenerFuente(17f));
        boton.setPreferredSize(new Dimension(400, 45));
        boton.setBackground(new Color(0, 15, 5));
        boton.setForeground(new Color(70, 255, 110));
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Clase anónima de MouseAdapter que permite modificar
        // la apariencia del botón mediante eventos del ratón.
        boton.addMouseListener(new MouseAdapter() {

            /**
             * Resalta el botón cuando el cursor se posiciona sobre él.
             *
             * @param e evento del ratón.
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(0, 65, 15));
                boton.setForeground(Color.WHITE);
                boton.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
            }

            /**
             * Recupera el diseño original cuando el cursor sale del botón.
             *
             * @param e evento del ratón.
             */
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(new Color(0, 15, 5));
                boton.setForeground(new Color(70, 255, 110));
                boton.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
            }
        });

        return boton;
    }

    /**
     * Valida que el nombre ingresado no se encuentre vacío
     * e inicia la partida según el modo de juego seleccionado.
     *
     * @param ventana ventana principal encargada de iniciar la partida.
     */
    private void validarNombre(VentanaPrincipal ventana) {

        // Obtiene el nombre ingresado y elimina los espacios
        // innecesarios al principio y al final del texto.
        String nombre = txtNombre.getText().trim();

        // Impide iniciar una partida con un nombre vacío
        // o compuesto únicamente por espacios comunes.
        if (nombre.isEmpty()) {

            // Muestra una ventana de advertencia mediante JOptionPane.
            JOptionPane.showMessageDialog(this, "No se puede dejar el espacio en blanco. Ingrese un nombre válido.", "Advertencia", JOptionPane.WARNING_MESSAGE);

            // Solicita devolver el foco al campo de texto.
            txtNombre.requestFocusInWindow();

            // Finaliza el método para impedir que se inicie la partida.
            return;
        }

        // Envía el nombre validado a VentanaPrincipal
        // e inicia el modo de juego correspondiente.
        if (modoPesadilla) {
            ventana.iniciarPesadilla(nombre);
        } else {
            ventana.iniciarNuevaPartida(nombre);
        }
    }

    /**
     * Limpia el campo de texto para evitar conservar
     * el nombre ingresado en una partida anterior.
     */
    public void limpiarNombre() {
        txtNombre.setText("");
    }
}