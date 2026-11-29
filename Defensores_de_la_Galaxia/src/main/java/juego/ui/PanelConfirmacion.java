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

public class PanelConfirmacion extends JPanel {

    private JuegoFondo fondoConfirmacion;

    public PanelConfirmacion(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        fondoConfirmacion = new JuegoFondo();
        fondoConfirmacion.setLayout(new BorderLayout());
        add(fondoConfirmacion, BorderLayout.CENTER);

        // Panel central
        JPanel pnlConfirmacion = new JPanel(new GridBagLayout());
        pnlConfirmacion.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 0, 25, 0);

        // Pregunta
        JLabel lblPregunta = new JLabel("¿VOLVER AL MENÚ?");
        lblPregunta.setFont(GestorFuentes.obtenerFuente(36f));
        lblPregunta.setForeground(Color.WHITE);

        pnlConfirmacion.add(lblPregunta, gbc);

        // Advertencia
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

        // Boton confirmar
        JButton btnConfirmar = crearBoton("SÍ, VOLVER AL MENÚ", Color.RED);

        gbc.gridy++;
        gbc.insets = new Insets(35, 0, 10, 0);
        pnlConfirmacion.add(btnConfirmar, gbc);

        // Boton cancelar
        JButton btnCancelar = crearBoton("CANCELAR", Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 10, 0);
        pnlConfirmacion.add(btnCancelar, gbc);

        // Eventos
        btnConfirmar.addActionListener(e -> ventana.mostrarPantalla("Menu"));

        btnCancelar.addActionListener(e -> ventana.cancelarConfirmacion());

        fondoConfirmacion.add(pnlConfirmacion, BorderLayout.CENTER);
    }

    // Diseño de los botones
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

        if (color.equals(Color.RED)) {
            boton.setBackground(new Color(30, 0, 0));
        } else {
            boton.setBackground(new Color(0, 15, 5));
        }

        boton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                if (color.equals(Color.RED)) {
                    boton.setBackground(new Color(90, 0, 0));
                } else {
                    boton.setBackground(new Color(0, 65, 15));
                }

                boton.setForeground(Color.WHITE);
                boton.setBorder(BorderFactory.createLineBorder(color, 2));
            }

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

    public void iniciarAnimacion() {
        fondoConfirmacion.iniciarAnimacion();
    }

    public void detenerAnimacion() {
        fondoConfirmacion.detenerAnimacion();
    }
}