package juego.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import juego.fondo.JuegoFondo;

public class PanelCodigos extends JuegoFondo {

    private JTextField campoCodigo;
    private JLabel mensaje;

    public PanelCodigos(VentanaPrincipal ventana) {

        setLayout(new GridBagLayout());

        JPanel contenido = new JPanel(new GridLayout(6, 1, 0, 20));
        contenido.setOpaque(false);

        JLabel titulo = new JLabel(
            "INGRESAR CÓDIGO", SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setForeground(Color.WHITE);

        JLabel indicacion = new JLabel("Introduce el código de acceso",SwingConstants.CENTER);

        indicacion.setForeground(Color.WHITE);
        indicacion.setFont(new Font("Arial", Font.PLAIN, 16));

        campoCodigo = new JTextField(20);
        campoCodigo.setHorizontalAlignment(JTextField.CENTER);
        campoCodigo.setFont(new Font("Arial", Font.PLAIN, 18));

        mensaje = new JLabel(" ", SwingConstants.CENTER);
        mensaje.setForeground(Color.RED);

        JButton aceptar = new JButton("ACEPTAR");
        JButton volver = new JButton("VOLVER AL MENÚ");

        aceptar.addActionListener(e -> verificarCodigo(ventana));

        campoCodigo.addActionListener(e -> verificarCodigo(ventana));

        volver.addActionListener(e -> {
            limpiarCampos();
            ventana.mostrarPantalla("Menu");
        });

        contenido.add(titulo);
        contenido.add(indicacion);
        contenido.add(campoCodigo);
        contenido.add(mensaje);
        contenido.add(aceptar);
        contenido.add(volver);

        add(contenido);
    }

    private void verificarCodigo(VentanaPrincipal ventana) {

        String codigo = campoCodigo.getText().trim();

        switch (codigo) {

            case "Nivel1":
                limpiarCampos();
                ventana.iniciarPartidaConCodigo(1);
                break;

            case "Nivel2":
                limpiarCampos();
                ventana.iniciarPartidaConCodigo(2);
                break;

            case "Jefe":
                limpiarCampos();
                ventana.iniciarPartidaConCodigo(3);
                break;
            case "Pesadilla":
                limpiarCampos();
                ventana.iniciarPesadilla();
                break;
            default:
                mensaje.setText("Código incorrecto");
                break;
        }
    }

    public void limpiarCampos() {
        campoCodigo.setText("");
        mensaje.setText(" ");
    }
}