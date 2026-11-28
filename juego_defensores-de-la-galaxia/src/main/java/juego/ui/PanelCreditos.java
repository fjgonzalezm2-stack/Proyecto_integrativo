package juego.ui;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.Timer;

import juego.fondo.JuegoFondo;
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

        // Boton volver al menu
        JButton btnVolver = new JButton("Volver al menu");
        btnVolver.setPreferredSize(new Dimension(180, 35));
        btnVolver.setBackground(Color.BLACK);
        btnVolver.setForeground(Color.GREEN);
        btnVolver.setFocusPainted(false);

        pnlVolver.add(btnVolver);
        fondoCreditos.add(pnlVolver, BorderLayout.SOUTH);

        // Evento del boton
        btnVolver.addActionListener(e -> {
            ventana.mostrarPantalla("Menu");
        });
        // Panel de integrantes
        JPanel pnlIntegrantes = new JPanel(new GridBagLayout());
        pnlIntegrantes.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);

        JLabel lblDesarrolladores = new JLabel("Desarrollado por");
        lblDesarrolladores.setFont(new Font("Arial", Font.BOLD, 22));
        lblDesarrolladores.setForeground(Color.GREEN);

        gbc.gridy = 0;
        pnlIntegrantes.add(lblDesarrolladores, gbc);

        String[] integrantes = {
            "Isaac Millalén",
            "Francisco Gonzalez",
            "Javiera Pareja",
            "Joaquin León",
            "Nicolas Reyes",
        };
        for (String nombre : integrantes) {
            JLabel lblNombre = new JLabel(nombre);
            lblNombre.setFont(new Font("Arial", Font.PLAIN, 18));
            lblNombre.setForeground(Color.WHITE);

            gbc.gridy++;
            pnlIntegrantes.add(lblNombre, gbc);
        }
        pnlIntegrantes.setBorder(
         BorderFactory.createEmptyBorder(400, 0, 400, 0)
        );
        // Reconocimiento 
        JLabel lblReconocimiento = new JLabel("Reconocimiento a ");
        lblReconocimiento.setFont(new Font("Arial", Font.BOLD, 22));
        lblReconocimiento.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(40, 0, 15, 0);
        pnlIntegrantes.add(lblReconocimiento, gbc);

        JLabel lblCristobal = new JLabel("Cristobal Huenteo");
        lblCristobal.setFont(new Font("Arial", Font.PLAIN, 18));
        lblCristobal.setForeground(Color.WHITE);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 10, 0);
        pnlIntegrantes.add(lblCristobal, gbc);
        JLabel lblMusica = new JLabel("Musica utilizada");
        lblMusica.setFont(new Font("Arial", Font.BOLD, 22));
        lblMusica.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(50, 0, 20, 0);
        pnlIntegrantes.add(lblMusica, gbc);
        // Creditos de la musica
        String[][] canciones = {
    {
        "Menu principal",
        "Battlerock Galaxy",
        "Compositor: Mahito Yokota",
        "Super Mario Galaxy - Nintendo (2007)"
    },
        {
        "Nivel 1",
        "Fox",
        "Artista: Shirobon"
    },
        {
        "Nivel 2",
        "On the Run",
        "Artista: Shirobon"
    },
        {
        "Pausa",
        "Adventure",
        "Artista: Disasterpeace"
    },
        {
        "Jefe final",
        "It Go",
        "Artista: answearingmachine",
        "A Dance of Fire and Ice - 7th Beat Games"
    },
        {
        "Derrota",
        "Interstellar Pathways",
        "Artista: OUT RUNNER"
    },
        {
        "Creditos",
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
            lblCancion.setFont(new Font("Arial", Font.BOLD, 20));
            lblCancion.setForeground(Color.GREEN);
            gbc.insets = new Insets(30, 0, 5, 0);
        } else {
            lblCancion.setFont(new Font("Arial", Font.PLAIN, 18));
            lblCancion.setForeground(Color.WHITE);
            gbc.insets = new Insets(5, 0, 5, 0);
        }

        gbc.gridy++;
        pnlIntegrantes.add(lblCancion, gbc);
        }
    }
        // Mensaje final
        JLabel lblGracias = new JLabel("Gracias por jugar");
        lblGracias.setFont(new Font("Arial", Font.BOLD, 25));
        lblGracias.setForeground(Color.GREEN);

        gbc.gridy++;
        gbc.insets = new Insets(60, 0, 20, 0);
        pnlIntegrantes.add(lblGracias, gbc);

        scrollCreditos = new JScrollPane(pnlIntegrantes);

        scrollCreditos.setOpaque(false);
        scrollCreditos.getViewport().setOpaque(false);
        scrollCreditos.setBorder(BorderFactory.createEmptyBorder());

        scrollCreditos.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollCreditos.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_NEVER
        );

        scrollCreditos.getVerticalScrollBar().setUnitIncrement(20);

        fondoCreditos.add(scrollCreditos, BorderLayout.CENTER);
        timerCreditos = new Timer(40, e -> {
        JScrollBar barra = scrollCreditos.getVerticalScrollBar();
        barra.setValue(barra.getValue() + 1);
        });
        // Pausar el desplazamiento automatico al usar la rueda
        scrollCreditos.addMouseWheelListener(e -> {
        timerCreditos.setInitialDelay(2000);
        timerCreditos.restart();
        });

    }

    public void iniciarAnimacion() {
        fondoCreditos.iniciarAnimacion();
        scrollCreditos.getVerticalScrollBar().setValue(0);
        timerCreditos.setInitialDelay(40);
        timerCreditos.start();
    }

    public void detenerAnimacion() {
        fondoCreditos.detenerAnimacion();
        timerCreditos.stop();
    }
}
