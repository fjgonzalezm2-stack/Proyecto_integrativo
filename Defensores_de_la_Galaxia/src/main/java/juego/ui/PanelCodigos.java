package juego.ui;

import java.awt.BorderLayout;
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
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

public class PanelCodigos extends JuegoFondo {

    private JTextField campoCodigo;
    private JLabel mensaje;

    public PanelCodigos(VentanaPrincipal ventana) {

        setLayout(new GridBagLayout());

        JPanel contenido = new JPanel(new GridLayout(6, 1, 0, 20));
        contenido.setOpaque(false);

        // Titulo
        JLabel titulo = new JLabel("INGRESAR CÓDIGO", SwingConstants.CENTER);
        titulo.setFont(GestorFuentes.obtenerFuente(36f));
        titulo.setForeground(Color.WHITE);

        // Indicacion
        JLabel indicacion = new JLabel("INTRODUCE UN CÓDIGO SECRETO", SwingConstants.CENTER);
        indicacion.setForeground(Color.GREEN);
        indicacion.setFont(GestorFuentes.obtenerFuente(16f));

        // Terminal de acceso
        JPanel terminal = new JPanel(new BorderLayout(10, 0));
        terminal.setBackground(new Color(0, 15, 5));
        terminal.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
        terminal.setPreferredSize(new Dimension(450, 45));

        JLabel simbolo = new JLabel(">");
        simbolo.setFont(GestorFuentes.obtenerFuente(22f));
        simbolo.setForeground(Color.GREEN);
        simbolo.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));

        campoCodigo = new JTextField(20);
        campoCodigo.setHorizontalAlignment(JTextField.LEFT);
        campoCodigo.setFont(GestorFuentes.obtenerFuente(20f));
        campoCodigo.setBackground(new Color(0, 15, 5));
        campoCodigo.setForeground(Color.GREEN);
        campoCodigo.setCaretColor(Color.GREEN);
        campoCodigo.setSelectionColor(new Color(0, 100, 30));
        campoCodigo.setSelectedTextColor(Color.WHITE);
        campoCodigo.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));

        terminal.add(simbolo, BorderLayout.WEST);
        terminal.add(campoCodigo, BorderLayout.CENTER);

        // Mensaje de error
        mensaje = new JLabel(" ", SwingConstants.CENTER);
        mensaje.setFont(GestorFuentes.obtenerFuente(15f));
        mensaje.setForeground(Color.RED);

        // Botones
        JButton aceptar = crearBoton("ACEPTAR");
        JButton volver = crearBoton("VOLVER AL MENÚ");

        aceptar.addActionListener(e -> verificarCodigo(ventana));

        campoCodigo.addActionListener(e -> verificarCodigo(ventana));

        volver.addActionListener(e -> {
            limpiarCampos();
            ventana.mostrarPantalla("Menu");
        });

        contenido.add(titulo);
        contenido.add(indicacion);
        contenido.add(terminal);
        contenido.add(mensaje);
        contenido.add(aceptar);
        contenido.add(volver);

        add(contenido);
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
                mensaje.setText("ACCESO DENEGADO: CÓDIGO INCORRECTO");
                campoCodigo.requestFocusInWindow();
                break;
        }
    }

    public void limpiarCampos() {
        campoCodigo.setText("");
        mensaje.setText(" ");
    }
}