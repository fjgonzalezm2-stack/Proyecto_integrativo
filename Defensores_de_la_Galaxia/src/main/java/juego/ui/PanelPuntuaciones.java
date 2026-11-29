package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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

        panel.add(titulo, BorderLayout.NORTH);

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
        tabla.setBackground(new Color(0, 15, 5));
        tabla.setForeground(new Color(70, 255, 110));
        tabla.setGridColor(new Color(0, 80, 30));
        tabla.setSelectionBackground(new Color(0, 65, 15));
        tabla.setSelectionForeground(Color.WHITE);
        tabla.setFillsViewportHeight(true);
        tabla.setFocusable(false);

        // Centrar datos
        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }

        // Encabezados
        tabla.getTableHeader().setBackground(new Color(0, 45, 15));
        tabla.getTableHeader().setForeground(Color.GREEN);
        tabla.getTableHeader().setFont(GestorFuentes.obtenerFuente(16f));
        tabla.getTableHeader().setPreferredSize(new Dimension(750, 45));
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setResizingAllowed(false);

        tabla.getColumnModel().getColumn(0).setPreferredWidth(130);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(300);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(170);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(150);

        // Contenedor de la tabla
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new Dimension(750, 400));
        scroll.getViewport().setBackground(new Color(0, 15, 5));
        scroll.setBorder(BorderFactory.createLineBorder(Color.GREEN));

        panel.add(scroll, BorderLayout.CENTER);

        // Boton para regresar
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

        JPanel panelBoton = new JPanel();
        panelBoton.setOpaque(false);
        panelBoton.add(btnVolver);

        panel.add(panelBoton, BorderLayout.SOUTH);

        add(panel);

        btnVolver.addActionListener(e -> ventana.mostrarPantalla("Menu"));
    }

    public void actualizarPuntuaciones(List<Puntuacion> puntuaciones) {

        modelo.setRowCount(0);

        int posicion = 1;

        for (Puntuacion puntuacion : puntuaciones) {

            modelo.addRow(new Object[]{
                posicion,
                puntuacion.getNombre(),
                puntuacion.getPuntos(),
                puntuacion.getNivel()
            });

            posicion++;
        }
    }
}