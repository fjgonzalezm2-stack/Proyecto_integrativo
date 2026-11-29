package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import juego.fondo.JuegoFondo;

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
        gbc.insets = new Insets(10, 0, 10, 0);

        // Pregunta
        JLabel lblPregunta = new JLabel("¿Deseas volver al menu principal?");
        lblPregunta.setFont(new Font("Arial", Font.BOLD, 22));
        lblPregunta.setForeground(Color.WHITE);

        gbc.gridy = 0;
        pnlConfirmacion.add(lblPregunta, gbc);

        // Advertencia
        JLabel lblAdvertencia = new JLabel("Perderas el progreso de la partida actual.");
        lblAdvertencia.setFont(new Font("Arial", Font.PLAIN, 16));
        lblAdvertencia.setForeground(Color.LIGHT_GRAY);

        gbc.gridy = 1;
        pnlConfirmacion.add(lblAdvertencia, gbc);

        // Botones
        JButton btnConfirmar = new JButton("Si, volver al menu");
        JButton btnCancelar = new JButton("Cancelar");

        gbc.gridy = 2;
        pnlConfirmacion.add(btnConfirmar, gbc);

        gbc.gridy = 3;
        pnlConfirmacion.add(btnCancelar, gbc);

        // Estilo de los botones
        JButton[] botones = {btnConfirmar, btnCancelar};

        for (JButton boton : botones) {
            boton.setPreferredSize(new Dimension(200, 35));
            boton.setBackground(Color.BLACK);
            boton.setForeground(Color.GREEN);
            boton.setFocusPainted(false);
        }
        btnConfirmar.addActionListener(e -> {
        ventana.mostrarPantalla("Menu");
        });

        btnCancelar.addActionListener(e -> {
        ventana.cancelarConfirmacion();
        });

        fondoConfirmacion.add(pnlConfirmacion, BorderLayout.CENTER);
    }

    public void iniciarAnimacion() {
        fondoConfirmacion.iniciarAnimacion();
    }

    public void detenerAnimacion() {
        fondoConfirmacion.detenerAnimacion();
    }
}