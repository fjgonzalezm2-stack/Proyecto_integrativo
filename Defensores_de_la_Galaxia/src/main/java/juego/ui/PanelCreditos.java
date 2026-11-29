package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.Timer;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;

public class PanelCreditos extends JPanel {

    private JuegoFondo fondoCreditos;
    private JScrollPane scrollCreditos;
    private Timer timerCreditos;

    public PanelCreditos(VentanaPrincipal ventana) {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        fondoCreditos = new JuegoFondo();
        fondoCreditos.setLayout(new BorderLayout());
        add(fondoCreditos, BorderLayout.CENTER);

        JPanel pnlVolver = new JPanel(new FlowLayout());
        pnlVolver.setOpaque(false);
        pnlVolver.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // Boton volver al menu
        JButton btnVolver = new JButton("VOLVER AL MENÚ");
        btnVolver.setFont(GestorFuentes.obtenerFuente(17f));
        btnVolver.setPreferredSize(new Dimension(340, 45));
        btnVolver.setBackground(new Color(0, 15, 5));
        btnVolver.setForeground(new Color(70, 255, 110));
        btnVolver.setFocusPainted(false);
        btnVolver.setContentAreaFilled(false);
        btnVolver.setOpaque(true);
        btnVolver.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnVolver.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                btnVolver.setBackground(new Color(0, 65, 15));
                btnVolver.setForeground(Color.WHITE);
                btnVolver.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnVolver.setBackground(new Color(0, 15, 5));
                btnVolver.setForeground(new Color(70, 255, 110));
                btnVolver.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 55)));
            }
        });

        pnlVolver.add(btnVolver);
        fondoCreditos.add(pnlVolver, BorderLayout.SOUTH);

        btnVolver.addActionListener(e -> ventana.mostrarPantalla("Menu"));

        // Panel de integrantes
        JPanel pnlIntegrantes = new JPanel(new GridBagLayout());
        pnlIntegrantes.setOpaque(false);
        pnlIntegrantes.setBorder(BorderFactory.createEmptyBorder(400, 0, 400, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 0, 10, 0);

        // Titulo del juego
        JLabel lblTitulo1 = new JLabel("DEFENSORES");
        lblTitulo1.setFont(GestorFuentes.obtenerFuente(40f));
        lblTitulo1.setForeground(Color.WHITE);
        pnlIntegrantes.add(lblTitulo1, gbc);

        JLabel lblTitulo2 = new JLabel("DE LA GALAXIA");
        lblTitulo2.setFont(GestorFuentes.obtenerFuente(40f));
        lblTitulo2.setForeground(Color.WHITE);

        gbc.gridy++;
        pnlIntegrantes.add(lblTitulo2, gbc);

        // Desarrolladores
        JLabel lblDesarrolladores = new JLabel("DESARROLLADO POR");
        lblDesarrolladores.setFont(GestorFuentes.obtenerFuente(24f));
        lblDesarrolladores.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(70, 0, 25, 0);
        pnlIntegrantes.add(lblDesarrolladores, gbc);

        String[] integrantes = {
            "Isaac Millalén",
            "Francisco Gonzalez",
            "Javiera Pareja",
            "Joaquin León",
            "Nicolas Reyes"
        };

        for (String nombre : integrantes) {

            JLabel lblNombre = new JLabel(nombre);
            lblNombre.setFont(GestorFuentes.obtenerFuente(20f));
            lblNombre.setForeground(Color.WHITE);

            gbc.gridy++;
            gbc.insets = new Insets(10, 0, 10, 0);
            pnlIntegrantes.add(lblNombre, gbc);
        }

        // Reconocimiento
        JLabel lblReconocimiento = new JLabel("RECONOCIMIENTO");
        lblReconocimiento.setFont(GestorFuentes.obtenerFuente(24f));
        lblReconocimiento.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(60, 0, 20, 0);
        pnlIntegrantes.add(lblReconocimiento, gbc);

        JLabel lblCristobal = new JLabel("Cristobal Huenteo");
        lblCristobal.setFont(GestorFuentes.obtenerFuente(20f));
        lblCristobal.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 10, 0);
        pnlIntegrantes.add(lblCristobal, gbc);
        // Asistencia tecnica
        JLabel lblAsistencia = new JLabel("ASISTENCIA TÉCNICA");
        lblAsistencia.setFont(GestorFuentes.obtenerFuente(24f));
        lblAsistencia.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(60, 0, 20, 0);
        pnlIntegrantes.add(lblAsistencia, gbc);

        String[] asistentes = {"ChatGPT - OpenAI", "Gemini - Google","Claude — Anthropic"};

        for (String asistente : asistentes) {
            JLabel lblAsistente = new JLabel(asistente);
            lblAsistente.setFont(GestorFuentes.obtenerFuente(20f));
            lblAsistente.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 10, 0);
        pnlIntegrantes.add(lblAsistente, gbc);
        }

        JLabel lblApoyo = new JLabel("Apoyo en programación, diseño y resolución de errores.");
        lblApoyo.setFont(GestorFuentes.obtenerFuente(14f));
        lblApoyo.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(15, 0, 10, 0);
        pnlIntegrantes.add(lblApoyo, gbc);

        // Creditos musicales
        JLabel lblMusica = new JLabel("MÚSICA UTILIZADA");
        lblMusica.setFont(GestorFuentes.obtenerFuente(28f));
        lblMusica.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(80, 0, 30, 0);
        pnlIntegrantes.add(lblMusica, gbc);

        String[][] canciones = {
            {
                "MENÚ PRINCIPAL",
                "Battlerock Galaxy",
                "Compositor: Mahito Yokota",
                "Super Mario Galaxy - Nintendo (2007)"
            },
            {
                "NIVEL 1",
                "Fox",
                "Artista: Shirobon"
            },
            {
                "NIVEL 2",
                "On the Run",
                "Artista: Shirobon"
            },
            {
                "PAUSA",
                "Adventure",
                "Artista: Disasterpeace"
            },
            {
                "JEFE FINAL",
                "It Go",
                "Artista: answearingmachine",
                "A Dance of Fire and Ice - 7th Beat Games"
            },
            {
                "VICTORIA DE NIVEL",
                "To the Next Zone!",
                "Super R-Type"
            },
            {
                "VICTORIA FINAL",
                "Regain Control",
                "Artista: Shirobon"
            },
            {
                "MODO PESADILLA",
                "Every End...",
                "Artista: Dimrain47"
            },
            {
                "DERROTA Y DERROTA EN PESADILLA",
                "Interstellar Pathways",
                "Artista: OUT RUNNER"
            },
            {
                "CRÉDITOS",
                "Space Junk Road",
                "Compositor: Mahito Yokota",
                "Super Mario Galaxy - Nintendo (2007)"
            }
        };

        for (String[] cancion : canciones) {

            for (int i = 0; i < cancion.length; i++) {

                if (cancion[i].isEmpty()) {
                    continue;
                }

                JLabel lblCancion = new JLabel(cancion[i]);

                if (i == 0) {
                    lblCancion.setFont(GestorFuentes.obtenerFuente(20f));
                    lblCancion.setForeground(Color.GREEN);
                    gbc.insets = new Insets(40, 0, 10, 0);
                } else {
                    lblCancion.setFont(GestorFuentes.obtenerFuente(16f));
                    lblCancion.setForeground(Color.WHITE);
                    gbc.insets = new Insets(5, 0, 5, 0);
                }

                gbc.gridy++;
                pnlIntegrantes.add(lblCancion, gbc);
            }
        }

        // Creditos de la tipografia
        JLabel lblTipografia = new JLabel("TIPOGRAFÍA");
        lblTipografia.setFont(GestorFuentes.obtenerFuente(24f));
        lblTipografia.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(80, 0, 20, 0);
        pnlIntegrantes.add(lblTipografia, gbc);

        JLabel lblFuente = new JLabel("Retro Gaming");
        lblFuente.setFont(GestorFuentes.obtenerFuente(20f));
        lblFuente.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 10, 0);
        pnlIntegrantes.add(lblFuente, gbc);
        JLabel lblAutorFuente = new JLabel("Autor: Daymarius");
        lblAutorFuente.setFont(GestorFuentes.obtenerFuente(16f));
        lblAutorFuente.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(5, 0, 5, 0);
        pnlIntegrantes.add(lblAutorFuente, gbc);

        // Proyecto universitario
        JLabel lblProyecto = new JLabel("PROYECTO INTEGRATIVO");
        lblProyecto.setFont(GestorFuentes.obtenerFuente(24f));
        lblProyecto.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(80, 0, 20, 0);
        pnlIntegrantes.add(lblProyecto, gbc);

        JLabel lblCarrera = new JLabel("Ingeniería Informática");
        lblCarrera.setFont(GestorFuentes.obtenerFuente(18f));
        lblCarrera.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 10, 0);
        pnlIntegrantes.add(lblCarrera, gbc);

        JLabel lblUniversidad = new JLabel("Universidad Católica Silva Henríquez");
        lblUniversidad.setFont(GestorFuentes.obtenerFuente(16f));
        lblUniversidad.setForeground(Color.WHITE);

        gbc.gridy++;
        pnlIntegrantes.add(lblUniversidad, gbc);

        JLabel lblAnio = new JLabel("2026");
        lblAnio.setFont(GestorFuentes.obtenerFuente(18f));
        lblAnio.setForeground(Color.WHITE);

        gbc.gridy++;
        pnlIntegrantes.add(lblAnio, gbc);

        // Mensaje final
        JLabel lblGracias = new JLabel("GRACIAS POR JUGAR");
        lblGracias.setFont(GestorFuentes.obtenerFuente(32f));
        lblGracias.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(100, 0, 30, 0);
        pnlIntegrantes.add(lblGracias, gbc);

        JLabel lblMensaje = new JLabel("La galaxia está a salvo...");
        lblMensaje.setFont(GestorFuentes.obtenerFuente(18f));
        lblMensaje.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 20, 0);
        pnlIntegrantes.add(lblMensaje, gbc);

        // Desplazamiento de los creditos
        scrollCreditos = new JScrollPane(pnlIntegrantes);
        scrollCreditos.setOpaque(false);
        scrollCreditos.getViewport().setOpaque(false);
        scrollCreditos.setBorder(BorderFactory.createEmptyBorder());
        scrollCreditos.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollCreditos.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        scrollCreditos.getVerticalScrollBar().setUnitIncrement(20);

        fondoCreditos.add(scrollCreditos, BorderLayout.CENTER);

        timerCreditos = new Timer(25, e -> {
            JScrollBar barra = scrollCreditos.getVerticalScrollBar();
            barra.setValue(barra.getValue() + 1);
        });

        // Pausar desplazamiento automatico al usar la rueda
        scrollCreditos.addMouseWheelListener(e -> {
            timerCreditos.setInitialDelay(2000);
            timerCreditos.restart();
        });
    }

    public void iniciarAnimacion() {
        fondoCreditos.iniciarAnimacion();
        scrollCreditos.getVerticalScrollBar().setValue(0);
        timerCreditos.setInitialDelay(25);
        timerCreditos.start();
    }

    public void detenerAnimacion() {
        fondoCreditos.detenerAnimacion();
        timerCreditos.stop();
    }
}