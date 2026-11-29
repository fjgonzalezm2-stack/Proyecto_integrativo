/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.ui;

import java.awt.AlphaComposite;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

import juego.fondo.AnimacionMenu;
import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

public class PanelMenu extends JPanel {

    private JuegoFondo fondoMenu;
    private JPanel pnlTitulo;
    private JButton[] botones;
    private Timer timerMenu;
    private final AnimacionMenu animacionMenu = new AnimacionMenu();

    private double fase = 0;
    private int tiempoEntrada = 0;

    public PanelMenu(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        fondoMenu = new JuegoFondo() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2d = (Graphics2D) g.create();

                animacionMenu.dibujar(g2d, getWidth(), getHeight());

                g2d.dispose();
            }
        };
        fondoMenu.setLayout(new GridBagLayout());
        add(fondoMenu, BorderLayout.CENTER);

        // Contenedor principal
        JPanel contenido = new JPanel();

        contenido.setOpaque(false);
        contenido.setLayout(
            new BoxLayout(contenido, BoxLayout.Y_AXIS)
        );

        // Titulo con resplandor
        pnlTitulo = crearTitulo();
        pnlTitulo.setAlignmentX(CENTER_ALIGNMENT);

        contenido.add(pnlTitulo);
        contenido.add(Box.createVerticalStrut(25));

        // Panel de botones
        JPanel pnlBotones = new JPanel(new GridBagLayout());
        pnlBotones.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 0, 3, 0);

        JButton btnInicio = crearBoton("INICIAR PARTIDA", 0);
        JButton btnPuntuaciones = crearBoton("PUNTUACIONES", 1);
        JButton btnOpciones = crearBoton("OPCIONES", 2);
        JButton btnCreditos = crearBoton("CRÉDITOS", 3);
        JButton btnControles = crearBoton("CONTROLES", 4);
        JButton btnCodigos = crearBoton("CÓDIGOS", 5);
        JButton btnSalir = crearBoton("SALIR", 6);

        botones = new JButton[] {
            btnInicio,
            btnPuntuaciones,
            btnOpciones,
            btnCreditos,
            btnControles,
            btnCodigos,
            btnSalir
        };

        for (int i = 0; i < botones.length; i++) {

            gbc.gridy = i;

            pnlBotones.add(botones[i], gbc);
        }

        contenido.add(pnlBotones);
        contenido.add(Box.createVerticalStrut(15));

        // Indicacion inferior
        JLabel indicacion = new JLabel(
            "SELECCIONA UNA OPCIÓN"
        );

        indicacion.setFont(
            GestorFuentes.obtenerFuente(12f)
        );

        indicacion.setForeground(
            new Color(160, 210, 170)
        );

        indicacion.setAlignmentX(CENTER_ALIGNMENT);

        contenido.add(indicacion);

        fondoMenu.add(contenido);

        // Animaciones del menu
        timerMenu = new Timer(16, e -> {
            animacionMenu.actualizar(fondoMenu.getWidth(), fondoMenu.getHeight());
            fondoMenu.repaint();

            fase += 0.035;

            if (tiempoEntrada < 100) {
                tiempoEntrada++;
            }

            pnlTitulo.repaint();

            for (int i = 0; i < botones.length; i++) {

                botones[i].setEnabled(
                    tiempoEntrada >= i * 5 + 15
                );

                botones[i].repaint();
            }
        });

        // EVENTOS
        btnInicio.addActionListener(e -> {
            ventana.mostrarPantalla("NombreJugador");
        });

        btnPuntuaciones.addActionListener(e -> {
            ventana.mostrarPantalla("Puntuaciones");
        });

        btnOpciones.addActionListener(e -> {
            ventana.mostrarPantalla("Opciones");
        });

        btnCreditos.addActionListener(e -> {
            ventana.mostrarPantalla("Creditos");
        });

        btnControles.addActionListener(e -> {
            ventana.mostrarPantalla("Controles");
        });

        btnCodigos.addActionListener(e -> {
            ventana.mostrarPantalla("Codigos");
        });

        btnSalir.addActionListener(e -> {
            ventana.salirJuego();
        });
    }

    // Panel del titulo
    private JPanel crearTitulo() {

        JPanel titulo = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2d =
                    (Graphics2D) g.create();

                g2d.setFont(
                    GestorFuentes.obtenerFuente(48f)
                );

                dibujarTextoBrillante(
                    g2d, "DEFENSORES", getWidth(), 60
                );

                dibujarTextoBrillante(
                    g2d, "DE LA GALAXIA", getWidth(), 115
                );

                g2d.dispose();
            }
        };

        titulo.setOpaque(false);
        titulo.setPreferredSize(new Dimension(650, 140));
        titulo.setMaximumSize(new Dimension(650, 140));

        return titulo;
    }

    // Dibujar texto blanco con resplandor verde
    private void dibujarTextoBrillante(
        Graphics2D g2d,
        String texto,
        int ancho,
        int y
    ) {

        FontMetrics fm = g2d.getFontMetrics();

        int x = (ancho - fm.stringWidth(texto)) / 2;

        double pulso = 0.75 + 0.25 * Math.sin(fase);

        // Capas del resplandor
        for (int radio = 5; radio >= 1; radio--) {

            int transparencia =(int) ((6 - radio) * 2 * pulso);

            g2d.setColor(
                new Color(0, 255, 40, transparencia)
            );

            for (int dx = -radio; dx <= radio; dx++) {

                for (int dy = -radio; dy <= radio; dy++) {

                    if (dx * dx + dy * dy <= radio * radio) {

                        g2d.drawString(
                            texto, x + dx, y + dy
                        );
                    }
                }
            }
        }

        // Texto principal
        g2d.setColor(Color.WHITE);
        g2d.drawString(texto, x, y);
    }

    // Botones personalizados estilo arcade
    private JButton crearBoton(String texto, int indice) {

        JButton boton = new JButton(texto) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2d =
                    (Graphics2D) g.create();

                // Aparicion progresiva
                float opacidad = Math.max(
                    0f,
                    Math.min(
                        1f,
                        (tiempoEntrada - indice * 5) / 15f
                    )
                );

                g2d.setComposite(
                    AlphaComposite.getInstance(
                        AlphaComposite.SRC_OVER,
                        opacidad
                    )
                );

                boolean seleccionado =
                    getModel().isRollover() || isFocusOwner();

                int margen = seleccionado ? 3 : 8;

                int ancho = getWidth() - margen * 2;
                int alto = getHeight() - margen * 2;

                // Fondo del boton
                if (seleccionado) {

                    g2d.setColor(new Color(0, 65, 15));

                } else {

                    g2d.setColor(new Color(0, 15, 5));
                }

                g2d.fillRect(margen, margen, ancho, alto);

                // Resplandor al seleccionar
                if (seleccionado) {

                    for (int i = 3; i >= 1; i--) {

                        g2d.setColor(
                            new Color(0, 255, 40, 30)
                        );

                        g2d.drawRect(
                            margen - i,
                            margen - i,
                            ancho + i * 2,
                            alto + i * 2
                        );
                    }
                }

                // Borde
                g2d.setColor(
                    seleccionado
                        ? Color.GREEN
                        : new Color(0, 150, 55)
                );

                g2d.drawRect(margen, margen, ancho, alto);

                // Texto
                g2d.setFont(
                    GestorFuentes.obtenerFuente(
                        seleccionado ? 19f : 17f
                    )
                );

                g2d.setColor(
                    seleccionado
                        ? Color.WHITE
                        : new Color(70, 255, 110)
                );

                FontMetrics fm = g2d.getFontMetrics();

                int x = (
                    getWidth() - fm.stringWidth(getText())
                ) / 2;

                int y = (
                    getHeight() - fm.getHeight()
                ) / 2 + fm.getAscent();

                g2d.drawString(getText(), x, y);

                g2d.dispose();
            }
        };

        boton.setPreferredSize(new Dimension(340, 54));

        boton.setOpaque(false);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setRolloverEnabled(true);

        boton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return boton;
    }

    public void iniciarAnimacion() {

        tiempoEntrada = 0;
        fase = 0;
        animacionMenu.reiniciar();
        for (JButton boton : botones) {
            boton.setEnabled(false);
        }

        fondoMenu.iniciarAnimacion();
        timerMenu.start();
    }

    public void detenerAnimacion() {

        fondoMenu.detenerAnimacion();
        timerMenu.stop();
    }
}