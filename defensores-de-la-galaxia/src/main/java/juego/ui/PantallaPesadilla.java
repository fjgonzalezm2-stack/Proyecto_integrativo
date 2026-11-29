package juego.ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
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

public class PantallaPesadilla extends JPanel {

    private JLabel lblPuntuacion;
    private JLabel lblOleadas;

    public PantallaPesadilla(VentanaPrincipal ventana) {
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);
        JPanel contenido = new JPanel();
        contenido.setOpaque(false);
        contenido.setLayout(
            new BoxLayout(contenido, BoxLayout.Y_AXIS)
        );
        // Titulo principal
        JLabel lblTitulo = new JLabel("BUEN INTENTO");
        lblTitulo.setFont(new Font("Arial", Font.PLAIN, 48)
            .deriveFont(Map.of(TextAttribute.TRACKING, 0.25f)));
        lblTitulo.setForeground(Color.RED);
        lblTitulo.setAlignmentX(CENTER_ALIGNMENT);
        // Mensaje de derrota
        JLabel lblMensaje = new JLabel(
            "La pesadilla nunca termina."
        );
        lblMensaje.setFont(new Font("Arial", Font.PLAIN, 18));
        lblMensaje.setForeground(Color.WHITE);
        lblMensaje.setAlignmentX(CENTER_ALIGNMENT);
        // Puntuacion final
        lblPuntuacion = new JLabel("Puntuación final: 0");
        lblPuntuacion.setFont(new Font("Arial", Font.PLAIN, 20));
        lblPuntuacion.setForeground(Color.WHITE);
        lblPuntuacion.setAlignmentX(CENTER_ALIGNMENT);
        // Oleadas superadas
        lblOleadas = new JLabel("Oleadas superadas: 0");
        lblOleadas.setFont(new Font("Arial", Font.PLAIN, 20));
        lblOleadas.setForeground(Color.WHITE);
        lblOleadas.setAlignmentX(CENTER_ALIGNMENT);
        // Botones
        JButton btnReintentar = crearBoton("REINTENTAR");
        JButton btnMenu = crearBoton("REGRESAR AL MENÚ");
        btnReintentar.addActionListener(e -> {
            ventana.iniciarPesadilla();
        });
        btnMenu.addActionListener(e -> {
            ventana.mostrarPantalla("Menu");
        });
        // Distribucion de los componentes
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

    public void actualizarResultados(int puntuacion, int oleadas) {

        lblPuntuacion.setText(
            "Puntuación final: " + puntuacion
        );

        lblOleadas.setText(
            "Oleadas superadas: " + oleadas
        );
    }

    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);

        boton.setFont(new Font("Arial", Font.PLAIN, 16));
        boton.setForeground(Color.WHITE);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setAlignmentX(CENTER_ALIGNMENT);
        boton.setHorizontalAlignment(SwingConstants.CENTER);
        boton.setMaximumSize(new Dimension(380, 35));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Efecto al pasar el cursor
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setForeground(Color.RED);
                boton.setText("────  " + texto + "  ────");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setForeground(Color.WHITE);
                boton.setText(texto);
            }
        });

        return boton;
    }
}