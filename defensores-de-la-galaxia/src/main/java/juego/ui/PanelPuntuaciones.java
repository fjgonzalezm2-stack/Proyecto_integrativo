package juego.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import juego.fondo.JuegoFondo;
import logica.Puntuacion;

public class PanelPuntuaciones extends JuegoFondo {

    private JTable tabla;
    private DefaultTableModel modelo;

    public PanelPuntuaciones(VentanaPrincipal ventana) {

        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel titulo = new JLabel("PUNTUACIONES");
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setForeground(Color.GREEN);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        add(titulo, BorderLayout.NORTH);

        String[] columnas = {
            "Posición", "Jugador", "Puntos", "Nivel"
        };

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setFont(new Font("Arial", Font.PLAIN, 16));
        tabla.setRowHeight(30);
        tabla.setBackground(Color.BLACK);
        tabla.setForeground(Color.WHITE);
        tabla.setGridColor(Color.DARK_GRAY);
        tabla.setFillsViewportHeight(true);

        tabla.getTableHeader().setBackground(Color.BLACK);
        tabla.getTableHeader().setForeground(Color.GREEN);
        tabla.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(Color.BLACK);

        add(scroll, BorderLayout.CENTER);

        JButton btnVolver = new JButton("Volver al menú");

        JPanel panelBoton = new JPanel();
        panelBoton.setOpaque(false);
        panelBoton.add(btnVolver);

        add(panelBoton, BorderLayout.SOUTH);

        btnVolver.addActionListener(e ->
            ventana.mostrarPantalla("Menu")
        );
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