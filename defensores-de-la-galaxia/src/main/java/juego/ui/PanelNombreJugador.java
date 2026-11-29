package juego.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import juego.fondo.JuegoFondo;

public class PanelNombreJugador extends JuegoFondo {

    private JTextField txtNombre;
    private JButton btnComenzar;
    private JButton btnVolver;

    public PanelNombreJugador(VentanaPrincipal ventana) {

        setLayout(new GridBagLayout());

        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new GridLayout(5, 1, 0, 20));

        JLabel titulo = new JLabel("NUEVA PARTIDA");
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setForeground(Color.GREEN);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblNombre = new JLabel("Ingrese su nombre");
        lblNombre.setFont(new Font("Arial", Font.PLAIN, 18));
        lblNombre.setForeground(Color.WHITE);
        lblNombre.setHorizontalAlignment(SwingConstants.CENTER);

        txtNombre = new JTextField(20);
        txtNombre.setFont(new Font("Arial", Font.PLAIN, 18));
        txtNombre.setHorizontalAlignment(JTextField.CENTER);

        btnComenzar = new JButton("Comenzar partida");
        btnVolver = new JButton("Volver al menú");

        panel.add(titulo);
        panel.add(lblNombre);
        panel.add(txtNombre);
        panel.add(btnComenzar);
        panel.add(btnVolver);

        add(panel);

        btnComenzar.addActionListener(e -> validarNombre(ventana));

        txtNombre.addActionListener(e -> validarNombre(ventana));

        btnVolver.addActionListener(e -> {
            limpiarNombre();
            ventana.mostrarPantalla("Menu");
        });
    }

    private void validarNombre(VentanaPrincipal ventana) {

        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No se puede dejar el espacio en blanco. Ingrese un nombre válido.",
                "Advertencia",
                JOptionPane.WARNING_MESSAGE
            );

            txtNombre.requestFocusInWindow();
            return;
        }

        ventana.iniciarNuevaPartida(nombre);
    }

    public void limpiarNombre() {
        txtNombre.setText("");
    }
}