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

/**
 * Representa la pantalla de puntuaciones del videojuego.
 * Permite consultar las clasificaciones del modo normal y del modo Pesadilla
 * mediante una tabla que adapta su contenido y apariencia al modo seleccionado.
 * Hereda de JuegoFondo para reutilizar la animación de estrellas.
 */
public class PanelPuntuaciones extends JuegoFondo {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JScrollPane scroll;

    private JButton btnNormal;
    private JButton btnPesadilla;

    // Colecciones independientes para almacenar las puntuaciones de cada modo.
    private List<Puntuacion> puntuacionesNormales = new ArrayList<>();
    private List<Puntuacion> puntuacionesPesadilla = new ArrayList<>();

    // Determina qué clasificación se encuentra visible actualmente.
    private boolean modoPesadilla = false;

    /**
     * Construye la interfaz de puntuaciones, configura la tabla
     * y establece los eventos para seleccionar el modo de juego.
     *
     * @param ventana ventana principal encargada de administrar las pantallas.
     */
    public PanelPuntuaciones(VentanaPrincipal ventana) {

        setLayout(new GridBagLayout());

        // Contenedor principal que distribuye los componentes
        // en las regiones superior, central e inferior.
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BorderLayout(20, 30));

        // Configuración del título de la pantalla.
        JLabel titulo = new JLabel("PUNTUACIONES");
        titulo.setFont(GestorFuentes.obtenerFuente(40f));
        titulo.setForeground(Color.WHITE);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        // Contenedor superior para el título y los botones de selección.
        JPanel panelSuperior = new JPanel(new BorderLayout(0, 25));
        panelSuperior.setOpaque(false);
        panelSuperior.add(titulo, BorderLayout.NORTH);

        // Creación de botones con colores diferentes según el modo de juego.
        btnNormal = crearBoton("MODO NORMAL", false);
        btnPesadilla = crearBoton("MODO PESADILLA", true);

        // Distribuye ambos botones horizontalmente con una separación de 20 píxeles.
        JPanel panelModos = new JPanel(new GridLayout(1, 2, 20, 0));
        panelModos.setOpaque(false);

        panelModos.add(btnNormal);
        panelModos.add(btnPesadilla);

        panelSuperior.add(panelModos, BorderLayout.CENTER);

        panel.add(panelSuperior, BorderLayout.NORTH);

        // Define los encabezados iniciales correspondientes al modo normal.
        String[] columnas = {"POSICIÓN", "JUGADOR", "PUNTOS", "NIVEL"};

        // DefaultTableModel administra los datos y la estructura de la tabla.
        // Se utiliza una clase anónima para impedir la edición de las celdas.
        modelo = new DefaultTableModel(columnas, 0) {

            /**
             * Impide que el usuario modifique las puntuaciones
             * directamente desde la interfaz gráfica.
             *
             * @param fila índice de la fila seleccionada.
             * @param columna índice de la columna seleccionada.
             * @return false para impedir la edición de cualquier celda.
             */
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        // JTable representa gráficamente los datos almacenados en el modelo.
        tabla = new JTable(modelo);
        tabla.setFont(GestorFuentes.obtenerFuente(16f));
        tabla.setRowHeight(40);
        tabla.setSelectionForeground(Color.WHITE);
        tabla.setFillsViewportHeight(true);
        tabla.setFocusable(false);

        // Configura los encabezados e impide que el usuario
        // reorganice o cambie manualmente el ancho de las columnas.
        tabla.getTableHeader().setFont(GestorFuentes.obtenerFuente(16f));
        tabla.getTableHeader().setPreferredSize(new Dimension(750, 45));
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setResizingAllowed(false);

        // JScrollPane permite consultar las puntuaciones cuando
        // la cantidad de filas supera el espacio disponible.
        scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new Dimension(750, 400));

        panel.add(scroll, BorderLayout.CENTER);

        // Botón encargado de regresar al menú principal.
        JButton btnVolver = crearBoton("VOLVER AL MENÚ", false);

        JPanel panelBoton = new JPanel();
        panelBoton.setOpaque(false);
        panelBoton.add(btnVolver);

        panel.add(panelBoton, BorderLayout.SOUTH);

        add(panel);

        // Expresiones lambda que permiten cambiar entre las clasificaciones
        // sin necesidad de crear una pantalla diferente para cada modo.
        btnNormal.addActionListener(e -> mostrarRanking(false));

        btnPesadilla.addActionListener(e -> mostrarRanking(true));

        btnVolver.addActionListener(e -> ventana.mostrarPantalla("Menu"));

        // Muestra inicialmente la clasificación del modo normal.
        mostrarRanking(false);
    }

    /**
     * Crea un botón personalizado cuyo diseño depende del modo de juego.
     * Utiliza colores verdes para el modo normal y rojos para el modo Pesadilla.
     *
     * @param texto texto que mostrará el botón.
     * @param rojo true para utilizar el diseño rojo o false para el verde.
     * @return botón con su diseño y eventos configurados.
     */
    private JButton crearBoton(String texto, boolean rojo) {

        // Operadores ternarios que seleccionan los colores según
        // el valor booleano recibido, evitando múltiples estructuras if/else.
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

        // Clase anónima de MouseAdapter que permite aplicar efectos visuales
        // utilizando los colores definidos anteriormente.
        boton.addMouseListener(new MouseAdapter() {

            /**
             * Resalta el botón cuando el cursor se posiciona sobre él.
             *
             * @param e evento del ratón.
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(hover);
                boton.setForeground(Color.WHITE);
                boton.setBorder(BorderFactory.createLineBorder(textoColor, 2));
            }

            /**
             * Recupera los colores originales cuando el cursor sale del botón.
             *
             * @param e evento del ratón.
             */
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(fondo);
                boton.setForeground(textoColor);
                boton.setBorder(BorderFactory.createLineBorder(borde));
            }
        });

        return boton;
    }

    /**
     * Configura la alineación, dimensiones y apariencia gráfica de la tabla.
     * Adapta los colores al modo de juego seleccionado.
     */
    private void configurarTabla() {

        // DefaultTableCellRenderer permite personalizar la representación
        // gráfica de las celdas sin modificar los datos del modelo.
        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);

        // Aplica la alineación centrada a todas las columnas de la tabla.
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }

        // Define los anchos preferidos de las columnas.
        // La columna del jugador dispone de mayor espacio para los nombres.
        tabla.getColumnModel().getColumn(0).setPreferredWidth(130);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(280);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(170);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(170);

        // Aplica una apariencia roja cuando se consulta el modo Pesadilla.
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

            // Aplica la apariencia verde correspondiente al modo normal.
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

    /**
     * Actualiza el contenido de la tabla según el modo seleccionado.
     * Utiliza la colección de puntuaciones correspondiente y modifica
     * los encabezados para representar niveles u oleadas completadas.
     *
     * @param pesadilla true para mostrar el modo Pesadilla
     *                  o false para mostrar el modo normal.
     */
    private void mostrarRanking(boolean pesadilla) {

        modoPesadilla = pesadilla;

        // Elimina las filas anteriores para evitar duplicar
        // las puntuaciones al cambiar entre los modos de juego.
        modelo.setRowCount(0);

        // Referencia a la colección que se mostrará en la tabla.
        List<Puntuacion> lista;

        if (modoPesadilla) {

            // En el modo Pesadilla se muestran las oleadas completadas.
            modelo.setColumnIdentifiers(new String[]{"POSICIÓN", "JUGADOR", "PUNTOS", "OLEADAS"});

            lista = puntuacionesPesadilla;

        } else {

            // En el modo normal se muestra el nivel alcanzado.
            modelo.setColumnIdentifiers(new String[]{"POSICIÓN", "JUGADOR", "PUNTOS", "NIVEL"});

            lista = puntuacionesNormales;
        }

        // Configura nuevamente las columnas y su apariencia
        // después de modificar la estructura del modelo.
        configurarTabla();

        // La posición comienza en uno para representar el lugar del jugador.
        int posicion = 1;

        // Recorre las puntuaciones en el orden recibido y agrega
        // una fila por cada jugador registrado.
        for (Puntuacion puntuacion : lista) {

            // Object[] permite almacenar valores de diferentes tipos,
            // como números enteros y cadenas de texto.
            // getNivel() representa el nivel alcanzado en modo normal
            // o las oleadas completadas en modo Pesadilla.
            modelo.addRow(new Object[]{posicion, puntuacion.getNombre(), puntuacion.getPuntos(), puntuacion.getNivel()});

            posicion++;
        }

        // Solicita actualizar la representación gráfica de la interfaz.
        repaint();
    }

    /**
     * Actualiza únicamente la colección de puntuaciones del modo normal.
     * Crea una copia de la lista recibida para evitar compartir
     * directamente la misma estructura de almacenamiento.
     *
     * @param puntuaciones lista de puntuaciones del modo normal.
     */
    public void actualizarPuntuaciones(List<Puntuacion> puntuaciones) {

        puntuacionesNormales = new ArrayList<>(puntuaciones);

        mostrarRanking(false);
    }

    /**
     * Sobrecarga del método actualizarPuntuaciones que permite
     * actualizar simultáneamente las clasificaciones de ambos modos.
     *
     * @param normales lista de puntuaciones del modo normal.
     * @param pesadilla lista de puntuaciones del modo Pesadilla.
     */
    public void actualizarPuntuaciones(List<Puntuacion> normales, List<Puntuacion> pesadilla) {

        // Crea copias independientes de las listas recibidas.
        puntuacionesNormales = new ArrayList<>(normales);
        puntuacionesPesadilla = new ArrayList<>(pesadilla);

        // Muestra inicialmente la clasificación del modo normal.
        mostrarRanking(false);
    }
}