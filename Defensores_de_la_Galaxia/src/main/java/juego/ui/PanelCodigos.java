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

/**
 * Representa la pantalla de códigos secretos del videojuego.
 * Permite acceder directamente a determinados niveles y al modo Pesadilla.
 * Hereda de JuegoFondo para reutilizar la animación de estrellas.
 */
public class PanelCodigos extends JuegoFondo {

    private JTextField campoCodigo;
    private JLabel mensaje;

    /**
     * Construye la interfaz de ingreso de códigos y configura
     * los eventos asociados a la validación y navegación.
     *
     * @param ventana ventana principal encargada de administrar las pantallas.
     */
    public PanelCodigos(VentanaPrincipal ventana) {

        setLayout(new GridBagLayout());

        // Organiza los seis componentes en una columna
        // con una separación vertical de 20 píxeles.
        JPanel contenido = new JPanel(new GridLayout(6, 1, 0, 20));
        contenido.setOpaque(false);

        // Configuración del título de la pantalla.
        JLabel titulo = new JLabel("INGRESAR CÓDIGO", SwingConstants.CENTER);
        titulo.setFont(GestorFuentes.obtenerFuente(36f));
        titulo.setForeground(Color.WHITE);

        // Indicación para orientar al jugador.
        JLabel indicacion = new JLabel("INTRODUCE UN CÓDIGO SECRETO", SwingConstants.CENTER);
        indicacion.setForeground(Color.GREEN);
        indicacion.setFont(GestorFuentes.obtenerFuente(16f));

        // Contenedor que simula una terminal informática
        // mediante colores oscuros y elementos de color verde.
        JPanel terminal = new JPanel(new BorderLayout(10, 0));
        terminal.setBackground(new Color(0, 15, 5));
        terminal.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
        terminal.setPreferredSize(new Dimension(450, 45));

        // Símbolo decorativo que representa la entrada de una terminal.
        JLabel simbolo = new JLabel(">");
        simbolo.setFont(GestorFuentes.obtenerFuente(22f));
        simbolo.setForeground(Color.GREEN);
        simbolo.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));

        // Campo de texto donde el jugador introduce el código secreto.
        campoCodigo = new JTextField(20);
        campoCodigo.setHorizontalAlignment(JTextField.LEFT);
        campoCodigo.setFont(GestorFuentes.obtenerFuente(20f));
        campoCodigo.setBackground(new Color(0, 15, 5));
        campoCodigo.setForeground(Color.GREEN);

        // Personaliza el cursor de escritura y la selección del texto.
        campoCodigo.setCaretColor(Color.GREEN);
        campoCodigo.setSelectionColor(new Color(0, 100, 30));
        campoCodigo.setSelectedTextColor(Color.WHITE);
        campoCodigo.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));

        // Distribuye el símbolo a la izquierda y el campo de texto al centro.
        terminal.add(simbolo, BorderLayout.WEST);
        terminal.add(campoCodigo, BorderLayout.CENTER);

        // Etiqueta destinada a informar cuando un código es incorrecto.
        mensaje = new JLabel(" ", SwingConstants.CENTER);
        mensaje.setFont(GestorFuentes.obtenerFuente(15f));
        mensaje.setForeground(Color.RED);

        // Creación de los botones mediante un diseño reutilizable.
        JButton aceptar = crearBoton("ACEPTAR");
        JButton volver = crearBoton("VOLVER AL MENÚ");

        // Expresión lambda que ejecuta la validación al presionar ACEPTAR.
        aceptar.addActionListener(e -> verificarCodigo(ventana));

        // Permite validar el código directamente con la tecla Enter
        // mientras el campo de texto tiene el foco.
        campoCodigo.addActionListener(e -> verificarCodigo(ventana));

        // Limpia los datos ingresados antes de regresar al menú principal.
        volver.addActionListener(e -> {
            limpiarCampos();
            ventana.mostrarPantalla("Menu");
        });

        // Incorpora los componentes siguiendo el orden de las filas.
        contenido.add(titulo);
        contenido.add(indicacion);
        contenido.add(terminal);
        contenido.add(mensaje);
        contenido.add(aceptar);
        contenido.add(volver);

        add(contenido);
    }

    /**
     * Crea un botón personalizado con el estilo arcade del videojuego
     * y configura sus efectos visuales al pasar el cursor.
     *
     * @param texto texto que mostrará el botón.
     * @return botón con su diseño y eventos configurados.
     */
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

        // Clase anónima de MouseAdapter que permite modificar
        // la apariencia del botón mediante eventos del ratón.
        boton.addMouseListener(new MouseAdapter() {

            /**
             * Resalta el botón cuando el cursor se posiciona sobre él.
             *
             * @param e evento del ratón.
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(0, 65, 15));
                boton.setForeground(Color.WHITE);
                boton.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
            }

            /**
             * Recupera el diseño original cuando el cursor sale del botón.
             *
             * @param e evento del ratón.
             */
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(new Color(0, 15, 5));
                boton.setForeground(new Color(70, 255, 110));
                boton.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
            }
        });

        return boton;
    }

    /**
     * Valida el código ingresado por el jugador y ejecuta
     * la acción correspondiente cuando este es reconocido.
     * Si el código es incorrecto, muestra un mensaje de error.
     *
     * @param ventana ventana principal encargada de iniciar las partidas.
     */
    private void verificarCodigo(VentanaPrincipal ventana) {

        // Obtiene el texto ingresado y elimina los espacios
        // innecesarios al principio y al final.
        String codigo = campoCodigo.getText().trim();

        // La estructura switch compara el código con las opciones disponibles.
        // La comparación distingue entre letras mayúsculas y minúsculas.
        switch (codigo) {

            // Acceso directo al primer nivel.
            case "Nivel1":
                limpiarCampos();
                ventana.iniciarPartidaConCodigo(1);
                break;

            // Acceso directo al segundo nivel.
            case "Nivel2":
                limpiarCampos();
                ventana.iniciarPartidaConCodigo(2);
                break;

            // Acceso directo al nivel del jefe final.
            case "Jefe":
                limpiarCampos();
                ventana.iniciarPartidaConCodigo(3);
                break;

            // Acceso al modo de supervivencia con oleadas continuas.
            case "Pesadilla":
                limpiarCampos();
                ventana.iniciarPesadilla();
                break;

            // Se ejecuta cuando el código no coincide con ninguna opción.
            // Devuelve el foco al campo para permitir un nuevo intento.
            default:
                mensaje.setText("ACCESO DENEGADO: CÓDIGO INCORRECTO");
                campoCodigo.requestFocusInWindow();
                break;
        }
    }

    /**
     * Restablece el campo de texto y elimina el mensaje de error
     * para evitar conservar información de intentos anteriores.
     */
    public void limpiarCampos() {
        campoCodigo.setText("");
        mensaje.setText(" ");
    }
}