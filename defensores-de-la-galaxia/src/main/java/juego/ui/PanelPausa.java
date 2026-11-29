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
import javax.swing.SwingConstants;

import juego.fondo.JuegoFondo;
public class PanelPausa extends JPanel {
    private JuegoFondo fondoPausa;

    public PanelPausa(VentanaPrincipal ventana) {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);
        fondoPausa = new JuegoFondo();
        fondoPausa.setLayout(new BorderLayout());
        add(fondoPausa, BorderLayout.CENTER);
        // Titulo
        JLabel lblPausa = new JLabel("PAUSA");
        lblPausa.setFont(new Font("Arial", Font.BOLD, 30));
        lblPausa.setForeground(Color.GREEN);
        lblPausa.setHorizontalAlignment(SwingConstants.CENTER);

        fondoPausa.add(lblPausa, BorderLayout.NORTH);     
        // Panel de botones
        JPanel pnlBotones = new JPanel(new GridBagLayout());
        pnlBotones.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);
        // Boton continuar
        JButton btnContinuar = new JButton("Continuar partida");
        gbc.gridy = 0;
        pnlBotones.add(btnContinuar, gbc);
        // Boton reiniciar
        JButton btnReiniciar = new JButton("Reiniciar partida");
        gbc.gridy = 1;
        pnlBotones.add(btnReiniciar, gbc);
        //Boton opciones
        JButton btnOpcion= new JButton("Opciones");
        gbc.gridy=2;
        pnlBotones.add(btnOpcion,gbc);
        // Boton controles
        JButton btnControles= new JButton("Controles");
        gbc.gridy=3;
        pnlBotones.add(btnControles,gbc);
        // Boton volver
        JButton btnVolver = new JButton("Volver al menu");
        gbc.gridy = 4;
        pnlBotones.add(btnVolver, gbc);
        fondoPausa.add(pnlBotones, BorderLayout.CENTER);
        btnContinuar.addActionListener(e -> {
            ventana.mostrarPantalla("Juego"); 
        });
        //Accion de boton opciones
        btnOpcion.addActionListener(e -> {
            ventana.mostrarPantalla("Opciones");
        });
        btnControles.addActionListener(e->{
            ventana.mostrarPantalla("Controles");
        });
        // boton reiniciar
        btnReiniciar.addActionListener(e->{
            ventana.iniciarNuevaPartida();
        });
        // Boton volver al menu
        btnVolver.addActionListener(e -> {
            ventana.mostrarPantalla("Confirmacion");
        });
        JButton[] botones = {btnContinuar, btnReiniciar, btnVolver,btnOpcion,btnControles};
        for (JButton boton : botones) {
            boton.setPreferredSize(new Dimension(180, 35));
            boton.setBackground(Color.BLACK);
            boton.setForeground(Color.GREEN);
            boton.setFocusPainted(false);
        }
    }
    public void iniciarAnimacion() {
    fondoPausa.iniciarAnimacion();
    }

    public void detenerAnimacion() {
        fondoPausa.detenerAnimacion();
    }
}