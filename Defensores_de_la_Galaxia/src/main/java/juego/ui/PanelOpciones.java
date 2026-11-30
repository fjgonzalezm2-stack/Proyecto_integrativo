/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.plaf.basic.BasicSliderUI;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

/**
 * Representa la pantalla de opciones del videojuego.
 * Permite controlar de manera independiente el volumen de la música
 * y los efectos de sonido, además de silenciar y recuperar ambos volúmenes.
 */
public class PanelOpciones extends JPanel {

    // Almacenan los valores anteriores para recuperarlos después de silenciar.
    private int volumenAnterior = 25;
    private int volumenEfectosAnterior = 50;

    private JuegoFondo fondoOpciones;

    /**
     * Construye la interfaz de opciones y configura los eventos
     * relacionados con el control del sonido.
     *
     * @param ventana ventana principal que permite acceder al gestor de audio.
     */
    public PanelOpciones(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        // Incorpora el fondo animado de estrellas.
        fondoOpciones = new JuegoFondo();
        fondoOpciones.setLayout(new GridBagLayout());
        add(fondoOpciones, BorderLayout.CENTER);

        // Configura la posición y separación de los componentes.
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);

        // Título de la pantalla de opciones.
        JLabel lblOpciones = new JLabel("OPCIONES");
        lblOpciones.setFont(GestorFuentes.obtenerFuente(40f));
        lblOpciones.setForeground(Color.WHITE);

        gbc.gridy = 0;
        fondoOpciones.add(lblOpciones, gbc);

        // Control del volumen de música con un valor inicial del 25%.
        JLabel lblVolumen = new JLabel("VOLUMEN DE MUSICA: 25%");
        lblVolumen.setFont(GestorFuentes.obtenerFuente(20f));
        lblVolumen.setForeground(Color.GREEN);

        gbc.gridy = 1;
        fondoOpciones.add(lblVolumen, gbc);

        JSlider sliderVolumen = crearSlider(25);

        gbc.gridy = 2;
        fondoOpciones.add(sliderVolumen, gbc);

        // Control independiente de los efectos con un valor inicial del 50%.
        JLabel lblEfectos = new JLabel("VOLUMEN DE EFECTOS: 50%");
        lblEfectos.setFont(GestorFuentes.obtenerFuente(20f));
        lblEfectos.setForeground(Color.GREEN);

        gbc.gridy = 3;
        fondoOpciones.add(lblEfectos, gbc);

        JSlider sliderEfectos = crearSlider(50);

        gbc.gridy = 4;
        fondoOpciones.add(sliderEfectos, gbc);

        // Botón que permite silenciar o recuperar ambos volúmenes.
        JButton btnSilenciar = crearBoton("SILENCIAR");

        gbc.gridy = 5;
        fondoOpciones.add(btnSilenciar, gbc);

        // Botón para regresar a la pantalla anterior.
        JButton btnVolver = crearBoton("VOLVER");

        gbc.gridy = 6;
        fondoOpciones.add(btnVolver, gbc);

        // Expresión lambda que detecta los cambios en el volumen de música.
        // Actualiza tanto el texto de la interfaz como el gestor de audio.
        sliderVolumen.addChangeListener(e -> {

            int valor = sliderVolumen.getValue();
            lblVolumen.setText("VOLUMEN DE MUSICA: " + valor + "%");

            ventana.getGestorAudios().setVolumen(valor);

            // Conserva el último valor positivo para recuperar el sonido.
            if (valor > 0) {
                volumenAnterior = valor;
            }

            actualizarBotonSilenciar(btnSilenciar, sliderVolumen, sliderEfectos);
        });

        // Gestiona los cambios del volumen de efectos sin modificar
        // el volumen de la música.
        sliderEfectos.addChangeListener(e -> {

            int valor = sliderEfectos.getValue();
            lblEfectos.setText("VOLUMEN DE EFECTOS: " + valor + "%");

            ventana.getGestorAudios().setVolumenEfectos(valor);

            if (valor > 0) {
                volumenEfectosAnterior = valor;
            }

            actualizarBotonSilenciar(btnSilenciar, sliderVolumen, sliderEfectos);
        });

        // Permite alternar entre silenciar y recuperar el sonido.
        btnSilenciar.addActionListener(e -> {

            // Si al menos uno de los volúmenes está activo,
            // almacena ambos valores antes de establecerlos en cero.
            if (sliderVolumen.getValue() > 0 || sliderEfectos.getValue() > 0) {

                volumenAnterior = sliderVolumen.getValue();
                volumenEfectosAnterior = sliderEfectos.getValue();

                sliderVolumen.setValue(0);
                sliderEfectos.setValue(0);

            } else {

                // Recupera los valores almacenados antes de silenciar.
                // setValue también activa los eventos ChangeListener
                // cuando cambia el valor de cada barra.
                sliderVolumen.setValue(volumenAnterior);
                sliderEfectos.setValue(volumenEfectosAnterior);
            }
        });

        // Regresa al menú principal o a la pausa según la pantalla de origen.
        btnVolver.addActionListener(e -> ventana.volverDesdeOpciones());
    }

    /**
     * Actualiza el texto del botón de sonido según el estado
     * de los controles de música y efectos.
     *
     * @param boton botón encargado de silenciar o activar el sonido.
     * @param musica control del volumen de música.
     * @param efectos control del volumen de efectos.
     */
    private void actualizarBotonSilenciar(JButton boton, JSlider musica, JSlider efectos) {

        // El sonido se considera silenciado cuando ambos valores son cero.
        if (musica.getValue() == 0 && efectos.getValue() == 0) {
            boton.setText("ACTIVAR SONIDO");
        } else {
            boton.setText("SILENCIAR");
        }
    }

    /**
     * Crea una barra deslizante personalizada con estilo arcade.
     * Permite seleccionar un volumen entre 0 y 100.
     *
     * @param valorInicial porcentaje de volumen inicial.
     * @return barra deslizante con su diseño personalizado.
     */
    private JSlider crearSlider(int valorInicial) {

        JSlider slider = new JSlider(0, 100, valorInicial);
        slider.setOpaque(false);
        slider.setForeground(Color.GREEN);
        slider.setFont(GestorFuentes.obtenerFuente(12f));
        slider.setPreferredSize(new Dimension(400, 70));

        // Establece marcas y etiquetas cada 25 unidades de volumen.
        slider.setMajorTickSpacing(25);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Clase anónima de BasicSliderUI que permite modificar
        // la apariencia gráfica predeterminada del JSlider.
        slider.setUI(new BasicSliderUI(slider) {

            /**
             * Dibuja la barra de volumen y su progreso actual.
             */
            @Override
            public void paintTrack(Graphics g) {

                // trackRect contiene la posición y dimensiones de la barra.
                int x = trackRect.x;

                // Centra verticalmente una barra de 8 píxeles de altura.
                // Se resta 4 porque corresponde a la mitad de su altura.
                int y = trackRect.y + trackRect.height / 2 - 4;

                int ancho = trackRect.width;

                // thumbRect representa el selector que mueve el usuario.
                // Calcula la distancia desde el inicio de la barra
                // hasta el centro del selector para representar el progreso.
                int progreso = thumbRect.x + thumbRect.width / 2 - x;

                // Dibuja el fondo completo de la barra.
                g.setColor(new Color(0, 45, 15));
                g.fillRect(x, y, ancho, 8);

                // Dibuja en verde la parte correspondiente al volumen actual.
                g.setColor(Color.GREEN);
                g.fillRect(x, y, progreso, 8);
                g.drawRect(x, y, ancho - 1, 8);
            }

            /**
             * Dibuja el selector que permite modificar el volumen.
             */
            @Override
            public void paintThumb(Graphics g) {

                g.setColor(Color.GREEN);
                g.fillRect(thumbRect.x, thumbRect.y, thumbRect.width, thumbRect.height);

                // Dibuja un borde blanco dentro de las dimensiones del selector.
                g.setColor(Color.WHITE);
                g.drawRect(thumbRect.x, thumbRect.y, thumbRect.width - 1, thumbRect.height - 1);
            }

            /**
             * Define las dimensiones del selector de volumen.
             *
             * @return tamaño de 14 píxeles de ancho y 25 de alto.
             */
            @Override
            protected Dimension getThumbSize() {
                return new Dimension(14, 25);
            }

            /**
             * Evita que Swing dibuje el indicador visual de foco
             * para conservar el diseño personalizado.
             */
            @Override
            public void paintFocus(Graphics g) {
            }
        });

        return slider;
    }

    /**
     * Crea un botón con el diseño arcade utilizado en las interfaces
     * y configura sus efectos visuales al pasar el cursor.
     *
     * @param texto texto que mostrará el botón.
     * @return botón personalizado.
     */
    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);
        boton.setFont(GestorFuentes.obtenerFuente(17f));
        boton.setPreferredSize(new Dimension(340, 45));
        boton.setBackground(new Color(0, 15, 5));
        boton.setForeground(new Color(70, 255, 110));

        // Configura la apariencia del botón para mantener el estilo arcade.
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Clase anónima que gestiona los eventos del ratón
        // para resaltar el botón cuando el usuario lo selecciona con el cursor.
        boton.addMouseListener(new MouseAdapter() {

            /**
             * Modifica los colores y el borde cuando el cursor entra al botón.
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(0, 65, 15));
                boton.setForeground(Color.WHITE);
                boton.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
            }

            /**
             * Recupera el diseño original cuando el cursor sale del botón.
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
     * Activa la animación del fondo al ingresar a las opciones.
     */
    public void iniciarAnimacion() {
        fondoOpciones.iniciarAnimacion();
    }

    /**
     * Detiene la animación del fondo al abandonar las opciones
     * para evitar actualizaciones gráficas innecesarias.
     */
    public void detenerAnimacion() {
        fondoOpciones.detenerAnimacion();
    }
}