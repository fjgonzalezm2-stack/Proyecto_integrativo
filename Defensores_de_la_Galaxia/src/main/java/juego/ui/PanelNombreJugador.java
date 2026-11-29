package juego.ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

public class PanelNombreJugador extends JuegoFondo {

    private JTextField txtNombre;
    private JButton btnComenzar;
    private JButton btnVolver;
    private JLabel titulo;

    private boolean modoPesadilla = false;

    public PanelNombreJugador(VentanaPrincipal ventana) {

        setLayout(new GridBagLayout());

        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new GridLayout(5, 1, 0, 20));

        // Titulo
        titulo = new JLabel("NUEVA PARTIDA");
        titulo.setFont(GestorFuentes.obtenerFuente(36f));
        titulo.setForeground(Color.WHITE);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        // Indicacion
        JLabel lblNombre = new JLabel("INGRESE SU NOMBRE");
        lblNombre.setFont(GestorFuentes.obtenerFuente(16f));
        lblNombre.setForeground(Color.WHITE);
        lblNombre.setHorizontalAlignment(SwingConstants.CENTER);

        // Campo de texto
        txtNombre = new JTextField(20);
        txtNombre.setFont(GestorFuentes.obtenerFuente(20f));
        txtNombre.setHorizontalAlignment(JTextField.CENTER);
        txtNombre.setBackground(new Color(0, 15, 5));
        txtNombre.setForeground(Color.GREEN);
        txtNombre.setCaretColor(Color.GREEN);
        txtNombre.setSelectionColor(new Color(0, 100, 30));
        txtNombre.setSelectedTextColor(Color.WHITE);
        txtNombre.setPreferredSize(new Dimension(400, 45));
        txtNombre.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));

        // Botones
        btnComenzar = crearBoton("COMENZAR PARTIDA");
        btnVolver = crearBoton("VOLVER AL MENÚ");

        panel.add(titulo);
        panel.add(lblNombre);
        panel.add(txtNombre);
        panel.add(btnComenzar);
        panel.add(btnVolver);

        add(panel);

        // Eventos
        btnComenzar.addActionListener(e -> validarNombre(ventana));

        txtNombre.addActionListener(e -> validarNombre(ventana));

        btnVolver.addActionListener(e -> {

            limpiarNombre();
            configurarModo(false);
            ventana.mostrarPantalla("Menu");
        });
    }

    // Configurar el modo de juego
    public void configurarModo(boolean modoPesadilla) {

        this.modoPesadilla = modoPesadilla;

        if (modoPesadilla) {

            titulo.setText("MODO PESADILLA");
            titulo.setForeground(new Color(255, 50, 50));
            btnComenzar.setText("COMENZAR PESADILLA");

        } else {

            titulo.setText("NUEVA PARTIDA");
            titulo.setForeground(Color.WHITE);
            btnComenzar.setText("COMENZAR PARTIDA");
        }
    }

    // Crear botones estilo arcade
    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);
        boton.setFont(GestorFuentes.obtenerFuente(17f));
        boton.setPreferredSize(new Dimension(400, 45));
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

    private void validarNombre(VentanaPrincipal ventana) {

        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {

            JOptionPane.showMessageDialog(this, "No se puede dejar el espacio en blanco. Ingrese un nombre válido.", "Advertencia", JOptionPane.WARNING_MESSAGE);

            txtNombre.requestFocusInWindow();
            return;
        }

        if (modoPesadilla) {
            ventana.iniciarPesadilla(nombre);
        } else {
            ventana.iniciarNuevaPartida(nombre);
        }
    }

    public void limpiarNombre() {
        txtNombre.setText("");
    }
}