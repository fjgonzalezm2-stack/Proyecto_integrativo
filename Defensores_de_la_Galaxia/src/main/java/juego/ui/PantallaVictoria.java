/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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

public class PantallaVictoria extends JPanel {

    public PantallaVictoria(VentanaPrincipal ventana) {

        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        JPanel contenido = new JPanel();
        contenido.setOpaque(false);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));

        // Titulo de victoria
        JLabel lblTitulo = new JLabel("NIVEL COMPLETADO");

        lblTitulo.setFont(new Font("Arial", Font.PLAIN, 36)
            .deriveFont(Map.of(TextAttribute.TRACKING, 0.15f)));

        lblTitulo.setForeground(Color.YELLOW);
        lblTitulo.setAlignmentX(CENTER_ALIGNMENT);

        // Mensaje de victoria
        JLabel lblMensaje = new JLabel("La misión aún no ha terminado.");

        lblMensaje.setFont(new Font("Arial", Font.PLAIN, 18));
        lblMensaje.setForeground(Color.GRAY);
        lblMensaje.setAlignmentX(CENTER_ALIGNMENT);

        // Botones
        JButton btnSiguienteNivel = crearBoton("SIGUIENTE NIVEL");
        JButton btnJugarDeNuevo = crearBoton("JUGAR DE NUEVO");
        JButton btnMenu = crearBoton("REGRESAR AL MENÚ");

        // Eventos de los botones
        btnSiguienteNivel.addActionListener(e -> {
            ventana.iniciarSiguienteNivel();
        });

        btnJugarDeNuevo.addActionListener(e -> {
            ventana.iniciarNuevaPartida();
        });

        btnMenu.addActionListener(e -> {
            ventana.mostrarPantalla("Menu");
        });

        // Distribucion de los componentes
        contenido.add(lblTitulo);
        contenido.add(Box.createVerticalStrut(25));
        contenido.add(lblMensaje);
        contenido.add(Box.createVerticalStrut(65));
        contenido.add(btnSiguienteNivel);
        contenido.add(Box.createVerticalStrut(10));
        contenido.add(btnJugarDeNuevo);
        contenido.add(Box.createVerticalStrut(10));
        contenido.add(btnMenu);

        add(contenido);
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
                boton.setForeground(Color.YELLOW);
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