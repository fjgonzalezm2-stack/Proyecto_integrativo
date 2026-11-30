package juego.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import juego.fuentes.GestorFuentes;

/**
 * Representa el HUD (Heads-Up Display) del videojuego.
 * Muestra información sobre el jugador, las vidas restantes,
 * la puntuación acumulada, el nivel y la oleada actual.
 */
public class PanelHud extends JPanel {

    private JLabel lblJugador;
    private JLabel lblVidas;
    private JLabel lblPuntaje;
    private JLabel lblNivel;
    private JLabel lblOleada;

    /**
     * Construye el HUD y organiza sus indicadores
     * en cuatro secciones distribuidas horizontalmente.
     */
    public PanelHud() {

        // Distribuye los cuatro paneles en una fila de igual tamaño.
        setLayout(new GridLayout(1, 4));
        setBackground(Color.BLACK);

        // Agrega un borde inferior verde para separar
        // visualmente el HUD del área de juego.
        setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GREEN));

        // Inicializa los indicadores con los valores de una partida nueva.
        lblJugador = crearIndicador("");
        lblVidas = crearIndicador("♥ ♥ ♥");
        lblPuntaje = crearIndicador("0");
        lblNivel = crearTitulo("NIVEL 1/3");
        lblOleada = crearIndicador("OLEADA 1/2");

        // Panel que muestra el nombre del jugador.
        JPanel pnlJugador = crearPanel();
        pnlJugador.add(crearTitulo("JUGADOR"));
        pnlJugador.add(lblJugador);

        // Panel que representa las vidas restantes mediante corazones.
        JPanel pnlVidas = crearPanel();

        // Utiliza una fuente compatible con el símbolo del corazón
        // para asegurar su correcta representación gráfica.
        lblVidas.setFont(new Font("Dialog", Font.BOLD, 24));
        lblVidas.setForeground(Color.RED);
        pnlVidas.add(crearTitulo("VIDAS"));
        pnlVidas.add(lblVidas);

        // Panel que muestra la puntuación acumulada.
        JPanel pnlPuntaje = crearPanel();
        pnlPuntaje.add(crearTitulo("PUNTOS"));
        pnlPuntaje.add(lblPuntaje);

        // Panel que muestra el nivel y la oleada actual.
        JPanel pnlNivel = crearPanel();
        pnlNivel.add(lblNivel);
        pnlNivel.add(lblOleada);

        // Incorpora las cuatro secciones al HUD.
        add(pnlJugador);
        add(pnlVidas);
        add(pnlPuntaje);
        add(pnlNivel);

        // Establece las dimensiones preferidas del HUD.
        setPreferredSize(new Dimension(800, 60));
    }

    /**
     * Crea un panel reutilizable para organizar los indicadores.
     * Distribuye sus componentes en dos filas y una columna.
     *
     * @return panel transparente con su distribución y márgenes configurados.
     */
    private JPanel crearPanel() {

        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(4, 5, 4, 5));

        return panel;
    }

    /**
     * Crea una etiqueta destinada a identificar una sección del HUD.
     *
     * @param texto contenido que mostrará el título.
     * @return etiqueta centrada con el estilo correspondiente.
     */
    private JLabel crearTitulo(String texto) {

        JLabel titulo = new JLabel(texto, SwingConstants.CENTER);
        titulo.setFont(GestorFuentes.obtenerFuente(14f));
        titulo.setForeground(Color.GREEN);

        return titulo;
    }

    /**
     * Crea una etiqueta destinada a mostrar información
     * que puede actualizarse durante la partida.
     *
     * @param texto valor inicial del indicador.
     * @return etiqueta personalizada para mostrar el indicador.
     */
    private JLabel crearIndicador(String texto) {

        JLabel indicador = new JLabel(texto, SwingConstants.CENTER);
        indicador.setFont(GestorFuentes.obtenerFuente(18f));
        indicador.setForeground(Color.WHITE);

        return indicador;
    }

    /**
     * Actualiza el nombre del jugador mostrado en el HUD.
     *
     * @param nombre nombre ingresado por el jugador.
     */
    public void actualizarJugador(String nombre) {
        lblJugador.setText(nombre);
    }

    /**
     * Actualiza la representación gráfica de las vidas restantes.
     * Cambia el color de los corazones cuando el jugador
     * se encuentra en un estado crítico de salud.
     *
     * @param vidas cantidad de vidas restantes del jugador.
     */
    public void actualizarVidas(int vidas) {

        // Math.max garantiza que la cantidad de repeticiones no sea negativa.
        // repeat genera un corazón por cada vida restante.
        // trim elimina el espacio sobrante al final de la cadena.
        String corazones = "♥ ".repeat(Math.max(0, vidas)).trim();

        lblVidas.setText(corazones);

        // Utiliza el color naranja como advertencia visual
        // cuando al jugador solamente le queda una vida.
        if (vidas == 1) {
            lblVidas.setForeground(Color.ORANGE);
        } else {
            lblVidas.setForeground(Color.RED);
        }
    }

    /**
     * Actualiza la puntuación acumulada durante la partida.
     *
     * @param puntaje cantidad de puntos obtenidos por el jugador.
     */
    public void actualizarPuntaje(int puntaje) {

        // Convierte el valor entero en una cadena de texto
        // para poder mostrarlo mediante JLabel.
        lblPuntaje.setText(String.valueOf(puntaje));
    }

    /**
     * Actualiza el indicador del nivel según el modo de juego.
     * El nivel cuatro representa internamente el modo Pesadilla.
     *
     * @param nivel número del nivel actual.
     */
    public void actualizarNivel(int nivel) {

        // El modo Pesadilla utiliza un título rojo
        // para diferenciarse visualmente del modo normal.
        if (nivel == 4) {
            lblNivel.setText("PESADILLA");
            lblNivel.setForeground(Color.RED);
        } else {
            lblNivel.setText("NIVEL " + nivel + "/3");
            lblNivel.setForeground(Color.GREEN);
        }
    }

    /**
     * Actualiza el nivel y la oleada actual del videojuego.
     * En el modo normal muestra la cantidad total de oleadas,
     * mientras que en el modo Pesadilla solo muestra la oleada actual
     * debido a que este modo no posee un límite establecido.
     *
     * @param nivel número del nivel actual.
     * @param oleada número de la oleada actual.
     */
    public void actualizarOleada(int nivel, int oleada) {

        // Sincroniza el indicador del nivel antes de actualizar la oleada.
        actualizarNivel(nivel);

        // El modo Pesadilla posee oleadas continuas,
        // por lo que no necesita mostrar una cantidad máxima.
        if (nivel == 4) {
            lblOleada.setText("OLEADA " + oleada);
            return;
        }

        // Los dos primeros niveles poseen dos oleadas cada uno.
        int totalOleadas = 2;

        // El tercer nivel posee tres etapas correspondientes
        // al combate contra el jefe final y sus fases de refuerzos.
        if (nivel == 3) {
            totalOleadas = 3;
        }

        // Muestra la oleada actual junto con el total correspondiente.
        lblOleada.setText("OLEADA " + oleada + "/" + totalOleadas);
    }
}