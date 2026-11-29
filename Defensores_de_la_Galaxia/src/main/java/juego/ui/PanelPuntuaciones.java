package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import juego.fondo.JuegoFondo;
import juego.fuentes.GestorFuentes;
import logica.Puntuacion;

public class PanelPuntuaciones extends JuegoFondo {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JScrollPane scroll;

    private JButton btnNormal;
    private JButton btnPesadilla;

    private List<Puntuacion> puntuacionesNormales = new ArrayList<>();
    private List<Puntuacion> puntuacionesPesadilla = new ArrayList<>();

    private boolean modoPesadilla = false;

    public PanelPuntuaciones(VentanaPrincipal ventana) {

        setLayout(new GridBagLayout());

        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BorderLayout(20, 30));

        // Titulo
        JLabel titulo = new JLabel("PUNTUACIONES");
        titulo.setFont(GestorFuentes.obtenerFuente(40f));
        titulo.setForeground(Color.WHITE);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        // Panel superior
        JPanel panelSuperior = new JPanel(new BorderLayout(0, 25));
        panelSuperior.setOpaque(false);
        panelSuperior.add(titulo, BorderLayout.NORTH);

        // Botones de seleccion
        btnNormal = crearBoton("MODO NORMAL", false);
        btnPesadilla = crearBoton("MODO PESADILLA", true);

        JPanel panelModos = new JPanel(new GridLayout(1, 2, 20, 0));
        panelModos.setOpaque(false);

        panelModos.add(btnNormal);
        panelModos.add(btnPesadilla);

        panelSuperior.add(panelModos, BorderLayout.CENTER);

        panel.add(panelSuperior, BorderLayout.NORTH);

        // Columnas
        String[] columnas = {"POSICIÓN", "JUGADOR", "PUNTOS", "NIVEL"};

        modelo = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        // Diseño de la tabla
        tabla = new JTable(modelo);
        tabla.setFont(GestorFuentes.obtenerFuente(16f));
        tabla.setRowHeight(40);
        tabla.setSelectionForeground(Color.WHITE);
        tabla.setFillsViewportHeight(true);
        tabla.setFocusable(false);

        // Encabezados
        tabla.getTableHeader().setFont(GestorFuentes.obtenerFuente(16f));
        tabla.getTableHeader().setPreferredSize(new Dimension(750, 45));
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setResizingAllowed(false);

        // Contenedor de la tabla
        scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new Dimension(750, 400));

        panel.add(scroll, BorderLayout.CENTER);

        // Boton para regresar
        JButton btnVolver = crearBoton("VOLVER AL MENÚ", false);

        JPanel panelBoton = new JPanel();
        panelBoton.setOpaque(false);
        panelBoton.add(btnVolver);

        panel.add(panelBoton, BorderLayout.SOUTH);

        add(panel);

        // Eventos
        btnNormal.addActionListener(e -> mostrarRanking(false));

        btnPesadilla.addActionListener(e -> mostrarRanking(true));

        btnVolver.addActionListener(e -> ventana.mostrarPantalla("Menu"));

        mostrarRanking(false);
    }

    private JButton crearBoton(String texto, boolean rojo) {

        Color fondo = rojo ? new Color(20, 5, 5) : new Color(0, 15, 5);
        Color textoColor = rojo ? new Color(255, 80, 80) : new Color(70, 255, 110);
        Color borde = rojo ? new Color(150, 30, 30) : new Color(0, 150, 55);
        Color hover = rojo ? new Color(65, 10, 10) : new Color(0, 65, 15);

        JButton boton = new JButton(texto);
        boton.setFont(GestorFuentes.obtenerFuente(17f));
        boton.setPreferredSize(new Dimension(340, 45));
        boton.setBackground(fondo);
        boton.setForeground(textoColor);
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setBorder(BorderFactory.createLineBorder(borde));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(hover);
                boton.setForeground(Color.WHITE);
                boton.setBorder(BorderFactory.createLineBorder(textoColor, 2));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(fondo);
                boton.setForeground(textoColor);
                boton.setBorder(BorderFactory.createLineBorder(borde));
            }
        });

        return boton;
    }

    private void configurarTabla() {

        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }

        tabla.getColumnModel().getColumn(0).setPreferredWidth(130);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(280);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(170);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(170);

        if (modoPesadilla) {

            tabla.setBackground(new Color(20, 5, 5));
            tabla.setForeground(new Color(255, 80, 80));
            tabla.setGridColor(new Color(80, 20, 20));
            tabla.setSelectionBackground(new Color(65, 10, 10));

            tabla.getTableHeader().setBackground(new Color(45, 10, 10));
            tabla.getTableHeader().setForeground(new Color(255, 80, 80));

            scroll.getViewport().setBackground(new Color(20, 5, 5));
            scroll.setBorder(BorderFactory.createLineBorder(Color.RED));

        } else {

            tabla.setBackground(new Color(0, 15, 5));
            tabla.setForeground(new Color(70, 255, 110));
            tabla.setGridColor(new Color(0, 80, 30));
            tabla.setSelectionBackground(new Color(0, 65, 15));

            tabla.getTableHeader().setBackground(new Color(0, 45, 15));
            tabla.getTableHeader().setForeground(Color.GREEN);

            scroll.getViewport().setBackground(new Color(0, 15, 5));
            scroll.setBorder(BorderFactory.createLineBorder(Color.GREEN));
        }
    }

    private void mostrarRanking(boolean pesadilla) {

        modoPesadilla = pesadilla;

        modelo.setRowCount(0);

        List<Puntuacion> lista;

        if (modoPesadilla) {

            modelo.setColumnIdentifiers(new String[]{"POSICIÓN", "JUGADOR", "PUNTOS", "OLEADAS"});

            lista = puntuacionesPesadilla;

        } else {

            modelo.setColumnIdentifiers(new String[]{"POSICIÓN", "JUGADOR", "PUNTOS", "NIVEL"});

            lista = puntuacionesNormales;
        }

        configurarTabla();

        int posicion = 1;

        for (Puntuacion puntuacion : lista) {

            modelo.addRow(new Object[]{posicion, puntuacion.getNombre(), puntuacion.getPuntos(), puntuacion.getNivel()});

            posicion++;
        }

        repaint();
    }

    public void actualizarPuntuaciones(List<Puntuacion> puntuaciones) {

        puntuacionesNormales = new ArrayList<>(puntuaciones);

        mostrarRanking(false);
    }

    public void actualizarPuntuaciones(List<Puntuacion> normales, List<Puntuacion> pesadilla) {

        puntuacionesNormales = new ArrayList<>(normales);
        puntuacionesPesadilla = new ArrayList<>(pesadilla);

        mostrarRanking(false);
    }
}