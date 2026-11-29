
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

public class PanelPausa extends JPanel {

    private JuegoFondo fondoPausa;

    public PanelPausa(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        fondoPausa = new JuegoFondo();
        fondoPausa.setLayout(new GridBagLayout());
        add(fondoPausa, BorderLayout.CENTER);

        JPanel contenido = new JPanel(new GridBagLayout());
        contenido.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 0, 30, 0);

        // Titulo
        JLabel lblPausa = new JLabel("PAUSA");
        lblPausa.setFont(GestorFuentes.obtenerFuente(48f));
        lblPausa.setForeground(Color.WHITE);
        lblPausa.setHorizontalAlignment(SwingConstants.CENTER);

        contenido.add(lblPausa, gbc);

        // Botones
        JButton btnContinuar = crearBoton("CONTINUAR PARTIDA");
        JButton btnReiniciar = crearBoton("REINICIAR PARTIDA");
        JButton btnOpcion = crearBoton("OPCIONES");
        JButton btnControles = crearBoton("CONTROLES");
        JButton btnVolver = crearBoton("VOLVER AL MENÚ");

        JButton[] botones = {btnContinuar, btnReiniciar, btnOpcion, btnControles, btnVolver};

        for (JButton boton : botones) {
            gbc.gridy++;
            gbc.insets = new Insets(7, 0, 7, 0);
            contenido.add(boton, gbc);
        }

        // Indicacion
        JLabel lblIndicacion = new JLabel("PRESIONA P PARA CONTINUAR");
        lblIndicacion.setFont(GestorFuentes.obtenerFuente(12f));
        lblIndicacion.setForeground(new Color(160, 210, 170));
        lblIndicacion.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy++;
        gbc.insets = new Insets(25, 0, 10, 0);
        contenido.add(lblIndicacion, gbc);

        fondoPausa.add(contenido);

        // Eventos
        btnContinuar.addActionListener(e -> ventana.mostrarPantalla("Juego"));

        btnReiniciar.addActionListener(e -> ventana.iniciarNuevaPartida());

        btnOpcion.addActionListener(e -> ventana.mostrarPantalla("Opciones"));

        btnControles.addActionListener(e -> ventana.mostrarPantalla("Controles"));

        btnVolver.addActionListener(e -> ventana.mostrarPantalla("Confirmacion"));
    }

    // Diseño de los botones
    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);
        boton.setFont(GestorFuentes.obtenerFuente(17f));
        boton.setPreferredSize(new Dimension(340, 45));
        boton.setBackground(new Color(0, 15, 5));
        boton.setForeground(new Color(70, 255, 110));
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(0, 65, 15));
                boton.setForeground(Color.WHITE);
                boton.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(new Color(0, 15, 5));
                boton.setForeground(new Color(70, 255, 110));
                boton.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
            }
        });

        return boton;
    }

    public void iniciarAnimacion() {
        fondoPausa.iniciarAnimacion();
    }

    public void detenerAnimacion() {
        fondoPausa.detenerAnimacion();
    }
}