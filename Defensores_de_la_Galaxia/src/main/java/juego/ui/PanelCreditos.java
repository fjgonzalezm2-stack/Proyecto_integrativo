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
public class PanelCreditos extends JPanel {
    private JuegoFondo fondoCreditos;
    public PanelCreditos(VentanaPrincipal ventana) {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        fondoCreditos = new JuegoFondo();
        fondoCreditos.setLayout(new BorderLayout());
        add(fondoCreditos, BorderLayout.CENTER);

        // Titulo
        JLabel lblCreditos = new JLabel("CREDITOS");
        lblCreditos.setFont(new Font("Arial", Font.BOLD, 30));
        lblCreditos.setForeground(Color.GREEN);
        lblCreditos.setHorizontalAlignment(SwingConstants.CENTER);

        fondoCreditos.add(lblCreditos, BorderLayout.NORTH);
        JPanel pnlVolver = new JPanel(new FlowLayout());
        pnlVolver.setOpaque(false);

        // Boton volver al menu
        JButton btnVolver = new JButton("Volver al menu");
        btnVolver.setPreferredSize(new Dimension(180, 35));
        btnVolver.setBackground(Color.BLACK);
        btnVolver.setForeground(Color.GREEN);
        btnVolver.setFocusPainted(false);

        pnlVolver.add(btnVolver);
        fondoCreditos.add(pnlVolver, BorderLayout.SOUTH);

        // Evento del boton
        btnVolver.addActionListener(e -> {
            ventana.mostrarPantalla("Menu");
        });
        // Panel de integrantes
        JPanel pnlIntegrantes = new JPanel(new GridBagLayout());
        pnlIntegrantes.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);

        JLabel lblDesarrolladores = new JLabel("Desarrollado por:");
        lblDesarrolladores.setFont(new Font("Arial", Font.BOLD, 22));
        lblDesarrolladores.setForeground(Color.GREEN);

        gbc.gridy = 0;
        pnlIntegrantes.add(lblDesarrolladores, gbc);

        String[] integrantes = {
            "Isaac Millalén",
            "Francisco Gonzalez",
            "Javiera Pareja",
            "Joaquin León",
            "Nicolas Reyes",
            "Reconocimiento a Cristobal Huenteo"
        };

        for (String nombre : integrantes) {
            JLabel lblNombre = new JLabel(nombre);
            lblNombre.setFont(new Font("Arial", Font.PLAIN, 18));
            lblNombre.setForeground(Color.WHITE);

            gbc.gridy++;
            pnlIntegrantes.add(lblNombre, gbc);
            fondoCreditos.add(pnlIntegrantes,BorderLayout.CENTER);
        }

    }

    public void iniciarAnimacion() {
        fondoCreditos.iniciarAnimacion();
    }

    public void detenerAnimacion() {
        fondoCreditos.detenerAnimacion();
    }
}
