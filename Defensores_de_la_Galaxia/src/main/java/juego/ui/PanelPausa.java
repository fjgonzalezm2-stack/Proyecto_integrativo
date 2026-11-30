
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
import javax.swing.SwingConstants;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

/**
 * Representa la pantalla de pausa del videojuego.
 * Permite continuar o reiniciar la partida, acceder a las opciones,
 * consultar los controles y regresar al menú principal.
 */
public class PanelPausa extends JPanel {

    private JuegoFondo fondoPausa;

    /**
     * Construye la interfaz de pausa y configura los eventos de sus botones.
     *
     * @param ventana ventana principal encargada de administrar las pantallas.
     */
    public PanelPausa(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        // Incorpora el fondo animado de estrellas a la pantalla de pausa.
        fondoPausa = new JuegoFondo();
        fondoPausa.setLayout(new GridBagLayout());
        add(fondoPausa, BorderLayout.CENTER);

        // Contenedor transparente que permite visualizar el fondo animado.
        JPanel contenido = new JPanel(new GridBagLayout());
        contenido.setOpaque(false);

        // GridBagConstraints permite establecer la posición y separación
        // de los componentes dentro de GridBagLayout.
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 0, 30, 0);

        // Configuración del título de la pantalla.
        JLabel lblPausa = new JLabel("PAUSA");
        lblPausa.setFont(GestorFuentes.obtenerFuente(48f));
        lblPausa.setForeground(Color.WHITE);
        lblPausa.setHorizontalAlignment(SwingConstants.CENTER);

        contenido.add(lblPausa, gbc);

        // Creación de los botones utilizando un diseño visual común.
        JButton btnContinuar = crearBoton("CONTINUAR PARTIDA");
        JButton btnReiniciar = crearBoton("REINICIAR PARTIDA");
        JButton btnOpcion = crearBoton("OPCIONES");
        JButton btnControles = crearBoton("CONTROLES");
        JButton btnVolver = crearBoton("VOLVER AL MENÚ");

        JButton[] botones = {btnContinuar, btnReiniciar, btnOpcion, btnControles, btnVolver};

        // Recorre el arreglo de botones y aumenta la posición vertical
        // para distribuirlos en filas sin repetir instrucciones.
        for (JButton boton : botones) {
            gbc.gridy++;
            gbc.insets = new Insets(7, 0, 7, 0);
            contenido.add(boton, gbc);
        }

        // Indicación que informa al jugador cómo continuar mediante el teclado.
        JLabel lblIndicacion = new JLabel("PRESIONA P PARA CONTINUAR");
        lblIndicacion.setFont(GestorFuentes.obtenerFuente(12f));
        lblIndicacion.setForeground(new Color(160, 210, 170));
        lblIndicacion.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy++;
        gbc.insets = new Insets(25, 0, 10, 0);
        contenido.add(lblIndicacion, gbc);

        fondoPausa.add(contenido);

        // Expresiones lambda que definen las acciones de cada botón.
        // VentanaPrincipal se encarga de ejecutar la navegación
        // y administrar el estado de la partida.
        btnContinuar.addActionListener(e -> ventana.mostrarPantalla("Juego"));
        btnReiniciar.addActionListener(e -> ventana.reiniciarPartidaActual());
        btnOpcion.addActionListener(e -> ventana.mostrarPantalla("Opciones"));
        btnControles.addActionListener(e -> ventana.mostrarPantalla("Controles"));
        btnVolver.addActionListener(e -> ventana.mostrarPantalla("Confirmacion"));
    }

    /**
     * Crea un botón personalizado con estilo arcade y efectos visuales
     * al pasar el cursor sobre él.
     * Permite reutilizar el mismo diseño en todos los botones de la pantalla.
     *
     * @param texto texto que mostrará el botón.
     * @return botón con su diseño y eventos configurados.
     */
    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);
        boton.setFont(GestorFuentes.obtenerFuente(17f));
        boton.setPreferredSize(new Dimension(340, 45));
        boton.setBackground(new Color(0, 15, 5));
        boton.setForeground(new Color(70, 255, 110));

        // Personaliza la apariencia predeterminada de Swing
        // para mantener el estilo visual del videojuego.
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Clase anónima de MouseAdapter que permite implementar
        // únicamente los eventos del ratón que se necesitan.
        boton.addMouseListener(new MouseAdapter() {

            /**
             * Resalta el botón cuando el cursor se posiciona sobre él.
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(0, 65, 15));
                boton.setForeground(Color.WHITE);
                boton.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
            }

            /**
             * Recupera el diseño original cuando el cursor abandona el botón.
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
     * Activa la animación del fondo al ingresar a la pantalla de pausa.
     */
    public void iniciarAnimacion() {
        fondoPausa.iniciarAnimacion();
    }

    /**
     * Detiene la animación del fondo al abandonar la pantalla de pausa
     * para evitar actualizaciones gráficas innecesarias.
     */
    public void detenerAnimacion() {
        fondoPausa.detenerAnimacion();
    }
}