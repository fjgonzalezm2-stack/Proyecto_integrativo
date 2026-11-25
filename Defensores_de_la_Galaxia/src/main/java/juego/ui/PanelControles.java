package juego.ui;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import juego.fondo.JuegoFondo;
public class PanelControles extends JPanel {
   private JuegoFondo fondoControles;

    public PanelControles(VentanaPrincipal ventana) {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        fondoControles = new JuegoFondo();
        fondoControles.setLayout(new BorderLayout());
        add(fondoControles, BorderLayout.CENTER);

        // Titulo
        JLabel lblControles = new JLabel("CONTROLES");
        lblControles.setFont(new Font("Arial", Font.BOLD, 30));
        lblControles.setForeground(Color.GREEN);
        lblControles.setHorizontalAlignment(SwingConstants.CENTER);

        fondoControles.add(lblControles, BorderLayout.NORTH);
        // Panel de controles
        JPanel pnlTeclas = new JPanel(new GridBagLayout());
        pnlTeclas.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 25, 15, 25);

        // Teclas y acciones
        String[][] controles = {
            {"← / → o A / D", "Mover la nave"},
            {"ESPACIO", "Disparar"},
            {"P", "Pausar / Continuar"},
            {"ESC", "Volver al menu"}
        };

        for (int i = 0; i < controles.length; i++) {
            JLabel lblTecla = new JLabel(controles[i][0]);
            lblTecla.setFont(new Font("Arial", Font.BOLD, 20));
            lblTecla.setForeground(Color.GREEN);

            JLabel lblAccion = new JLabel(controles[i][1]);
            lblAccion.setFont(new Font("Arial", Font.PLAIN, 18));
            lblAccion.setForeground(Color.WHITE);

            gbc.gridy = i;

            gbc.gridx = 0;
            pnlTeclas.add(lblTecla, gbc);

            gbc.gridx = 1;
            pnlTeclas.add(lblAccion, gbc);
        }
        fondoControles.add(pnlTeclas, BorderLayout.CENTER);
        // Panel del boton volver
        JPanel pnlVolver = new JPanel(new FlowLayout());
        pnlVolver.setOpaque(false);

        // Boton volver
        JButton btnVolver = new JButton("Volver");
        btnVolver.setPreferredSize(new Dimension(180, 35));
        btnVolver.setBackground(Color.BLACK);
        btnVolver.setForeground(Color.GREEN);
        btnVolver.setFocusPainted(false);
        btnVolver.addActionListener(e -> {
            ventana.volverDesdeControles();
        });

        pnlVolver.add(btnVolver);
        fondoControles.add(pnlVolver, BorderLayout.SOUTH);
    }

    public void iniciarAnimacion() {
        fondoControles.iniciarAnimacion();
    }

    public void detenerAnimacion() {
        fondoControles.detenerAnimacion();
    } 
}
