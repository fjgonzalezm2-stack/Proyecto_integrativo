/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
 * Representa la pantalla de victoria final del videojuego.
 * Informa al jugador que ha completado exitosamente la misión
 * y permite iniciar una nueva partida o regresar al menú principal.
 */
public class PantallaVictoriaFinal extends JPanel {

    /**
     * Construye la interfaz de victoria final y configura
     * las acciones asociadas a sus botones.
     *
     * @param ventana ventana principal encargada de administrar las pantallas.
     */
    public PantallaVictoriaFinal(VentanaPrincipal ventana) {

        // Permite centrar el contenido dentro de la pantalla.
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        // Contenedor transparente que distribuye los componentes
        // verticalmente mediante BoxLayout.
        JPanel contenido = new JPanel();
        contenido.setOpaque(false);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));

        // Título que informa al jugador que ha completado la misión.
        JLabel lblTitulo = new JLabel("MISIÓN COMPLETADA");

        // Utiliza deriveFont y TextAttribute.TRACKING para aumentar
        // la separación entre los caracteres del título.
        lblTitulo.setFont(GestorFuentes.obtenerFuente(36f).deriveFont(Map.of(TextAttribute.TRACKING, 0.15f)));
        lblTitulo.setForeground(Color.GREEN);
        lblTitulo.setAlignmentX(CENTER_ALIGNMENT);

        // Mensaje que felicita al jugador por completar el videojuego.
        JLabel lblMensaje = new JLabel("Has logrado defender la galaxia.");

        lblMensaje.setFont(GestorFuentes.obtenerFuente(18f));
        lblMensaje.setForeground(Color.GRAY);
        lblMensaje.setAlignmentX(CENTER_ALIGNMENT);

        // Creación de los botones mediante un método reutilizable.
        JButton btnJugarDeNuevo = crearBoton("JUGAR DE NUEVO");
        JButton btnMenu = crearBoton("REGRESAR AL MENÚ");

        // Expresión lambda que permite iniciar una nueva partida
        // después de completar la misión.
        btnJugarDeNuevo.addActionListener(e -> {
            ventana.iniciarNuevaPartida();
        });

        // Expresión lambda que permite regresar al menú principal.
        btnMenu.addActionListener(e -> {
            ventana.mostrarPantalla("Menu");
        });

        // Distribuye los componentes verticalmente.
        // createVerticalStrut establece espacios de tamaño fijo
        // para mantener una separación visual entre los elementos.
        contenido.add(lblTitulo);
        contenido.add(Box.createVerticalStrut(25));
        contenido.add(lblMensaje);
        contenido.add(Box.createVerticalStrut(65));
        contenido.add(btnJugarDeNuevo);
        contenido.add(Box.createVerticalStrut(10));
        contenido.add(btnMenu);

        add(contenido);
    }

    /**
     * Crea un botón personalizado con el estilo de la pantalla
     * de victoria final y configura sus efectos visuales.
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
             * Resalta el botón mediante el color verde y agrega
             * elementos decorativos a ambos lados del texto.
             *
             * @param e evento del ratón.
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setForeground(Color.GREEN);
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