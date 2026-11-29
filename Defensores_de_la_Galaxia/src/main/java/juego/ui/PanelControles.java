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

public class PanelControles extends JPanel {

    private JuegoFondo fondoControles;

    public PanelControles(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        fondoControles = new JuegoFondo();
        fondoControles.setLayout(new GridBagLayout());
        add(fondoControles, BorderLayout.CENTER);

        JPanel contenido = new JPanel(new BorderLayout(0, 35));
        contenido.setOpaque(false);

        // Titulo
        JLabel lblControles = new JLabel("CONTROLES");
        lblControles.setFont(GestorFuentes.obtenerFuente(40f));
        lblControles.setForeground(Color.WHITE);
        lblControles.setHorizontalAlignment(SwingConstants.CENTER);

        contenido.add(lblControles, BorderLayout.NORTH);

        // Panel de controles
        JPanel pnlTeclas = new JPanel(new GridBagLayout());
        pnlTeclas.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 25, 15, 25);

        // Teclas
        String[][] teclas = {
            {"←", "→"},
            {"A", "D"},
            {"ESPACIO"},
            {"P"},
            {"ESC"}
        };

        // Acciones
        String[] acciones = {
            "MOVER LA NAVE",
            "MOVIMIENTO ALTERNATIVO",
            "DISPARAR",
            "PAUSAR / CONTINUAR",
            "VOLVER AL MENÚ"
        };

        for (int i = 0; i < teclas.length; i++) {

            JPanel grupoTeclas = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
            grupoTeclas.setOpaque(false);

            for (String tecla : teclas[i]) {
                grupoTeclas.add(crearTecla(tecla));
            }

            JLabel lblAccion = new JLabel(acciones[i]);
            lblAccion.setFont(GestorFuentes.obtenerFuente(17f));
            lblAccion.setForeground(Color.WHITE);

            gbc.gridy = i;

            gbc.gridx = 0;
            gbc.anchor = GridBagConstraints.CENTER;
            pnlTeclas.add(grupoTeclas, gbc);

            gbc.gridx = 1;
            gbc.anchor = GridBagConstraints.WEST;
            pnlTeclas.add(lblAccion, gbc);
        }

        contenido.add(pnlTeclas, BorderLayout.CENTER);

        // Panel del boton volver
        JPanel pnlVolver = new JPanel(new FlowLayout());
        pnlVolver.setOpaque(false);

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

        btnVolver.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                btnVolver.setBackground(new Color(0, 65, 15));
                btnVolver.setForeground(Color.WHITE);
                btnVolver.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnVolver.setBackground(new Color(0, 15, 5));
                btnVolver.setForeground(new Color(70, 255, 110));
                btnVolver.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
            }
        });

        btnVolver.addActionListener(e -> ventana.volverDesdeControles());

        pnlVolver.add(btnVolver);
        contenido.add(pnlVolver, BorderLayout.SOUTH);

        fondoControles.add(contenido);
    }

    // Diseño de las teclas
    private JLabel crearTecla(String texto) {

        JLabel tecla = new JLabel(texto, SwingConstants.CENTER);
        tecla.setFont(GestorFuentes.obtenerFuente(18f));
        tecla.setForeground(Color.GREEN);
        tecla.setBackground(new Color(0, 30, 10));
        tecla.setOpaque(true);
        tecla.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));

        if (texto.equals("ESPACIO")) {
            tecla.setPreferredSize(new Dimension(160, 45));
        } else if (texto.equals("ESC")) {
            tecla.setPreferredSize(new Dimension(80, 45));
        } else {
            tecla.setPreferredSize(new Dimension(50, 45));
        }

        if (texto.equals("←") || texto.equals("→")) {
            tecla.setFont(new Font("Dialog", Font.BOLD, 25));
        }

        return tecla;
    }

    public void iniciarAnimacion() {
        fondoControles.iniciarAnimacion();
    }

    public void detenerAnimacion() {
        fondoControles.detenerAnimacion();
    }
}
