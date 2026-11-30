/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.ui;

import java.awt.CardLayout;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

import juego.audio.GestorAudios;
import logica.GestorPuntuaciones;

/**
 * Ventana principal del videojuego.
 * Administra las pantallas, la navegación, la música,
 * las puntuaciones y el inicio de las partidas.
 */
public class VentanaPrincipal extends JFrame {

    private CardLayout card;
    private JPanel pnlPrincipal;

    // Paneles que conforman las diferentes pantallas del videojuego.
    private PanelMenu menu;
    private PanelOpciones opciones;
    private PanelPausa pausa;
    private PanelCreditos creditos;
    private PanelControles controles;
    private PanelJuego juego;
    private PanelConfirmacion confirmacion;
    private PanelNombreJugador panelNombre;
    private PanelPuntuaciones panelPuntuaciones;
    private PanelCodigos codigos;
    private PantallaPesadilla pantallaPesadilla;

    // Administración de las puntuaciones y del estado de la partida.
    private GestorPuntuaciones gestorPuntuaciones = new GestorPuntuaciones();
    private boolean partidaActiva = false;
    private String nombreJugador = "";

    // Almacenan la pantalla actual y las pantallas de origen
    // para permitir que el usuario regrese correctamente.
    private String origenConfirmacion = "Juego";
    private String origenControles = "Menu";
    private String pantallaActual = "Menu";
    private String origenOpciones = "Menu";

    private GestorAudios gestorAudios = new GestorAudios();

    /**
     * Construye la ventana principal, inicializa las pantallas
     * y configura los controles generales del videojuego.
     */
    public VentanaPrincipal() {

        setTitle("Defensores de la Galaxia");

        // Maximiza la ventana y elimina los bordes del sistema operativo.
        setUndecorated(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // CardLayout permite mostrar diferentes paneles
        // dentro de una misma ventana.
        card = new CardLayout();
        pnlPrincipal = new JPanel(card);

        // Creación de las pantallas del videojuego.
        menu = new PanelMenu(this);
        opciones = new PanelOpciones(this);
        pausa = new PanelPausa(this);
        creditos = new PanelCreditos(this);
        controles = new PanelControles(this);
        codigos = new PanelCodigos(this);
        confirmacion = new PanelConfirmacion(this);
        panelNombre = new PanelNombreJugador(this);
        panelPuntuaciones = new PanelPuntuaciones(this);

        PantallaDerrota derrota = new PantallaDerrota(this);
        PantallaVictoria victoria = new PantallaVictoria(this);
        PantallaVictoriaFinal victoriaFinal = new PantallaVictoriaFinal(this);

        pantallaPesadilla = new PantallaPesadilla(this);
        juego = new PanelJuego(this);

        // Cada pantalla se registra con un identificador
        // que permite acceder a ella mediante CardLayout.
        pnlPrincipal.add(menu, "Menu");
        pnlPrincipal.add(opciones, "Opciones");
        pnlPrincipal.add(panelNombre, "NombreJugador");
        pnlPrincipal.add(pausa, "Pausa");
        pnlPrincipal.add(panelPuntuaciones, "Puntuaciones");
        pnlPrincipal.add(creditos, "Creditos");
        pnlPrincipal.add(controles, "Controles");
        pnlPrincipal.add(codigos, "Codigos");
        pnlPrincipal.add(confirmacion, "Confirmacion");
        pnlPrincipal.add(juego, "Juego");
        pnlPrincipal.add(derrota, "Derrota");
        pnlPrincipal.add(victoria, "Victoria");
        pnlPrincipal.add(victoriaFinal, "VictoriaFinal");
        pnlPrincipal.add(pantallaPesadilla, "Pesadilla");

        add(pnlPrincipal);

        configurarTeclas();
        mostrarPantalla("Menu");
    }

    /**
     * Cambia la pantalla visible y administra las animaciones,
     * la música y el estado de la partida.
     *
     * @param nombre identificador de la pantalla que se desea mostrar.
     */
    public void mostrarPantalla(String nombre) {

        // Guarda la puntuación cuando termina una partida normal.
        if ("Derrota".equals(nombre) || "VictoriaFinal".equals(nombre)) {
            guardarPuntuacion();
        }

        // Al regresar al menú se guarda la partida y se limpia
        // la información del jugador anterior.
        if ("Menu".equals(nombre)) {
            guardarPuntuacion();
            nombreJugador = "";
            juego.actualizarNombreJugador("");
            panelNombre.limpiarNombre();
            panelNombre.configurarModo(false);
        }

        // Conserva el estado de la música del nivel al pausar.
        if ("Juego".equals(pantallaActual) && "Pausa".equals(nombre)) {
            gestorAudios.pausarMusicaJuego();
            gestorAudios.detenerEfectos();
        }

        // Registra la pantalla de origen para poder regresar a ella.
        if ("Confirmacion".equals(nombre)) {
            origenConfirmacion = pantallaActual;
        }

        if ("Controles".equals(nombre)) {
            origenControles = pantallaActual;
        }

        if ("Opciones".equals(nombre)) {
            origenOpciones = pantallaActual;
        }

        // Actualiza el identificador y muestra el panel correspondiente.
        pantallaActual = nombre;
        card.show(pnlPrincipal, nombre);

        // Solo se mantienen activas las animaciones de la pantalla
        // visible para evitar actualizaciones innecesarias.

        if ("Juego".equals(nombre)) {
            juego.iniciarAnimacion();
        } else {
            juego.detenerAnimacion();
        }

        if ("Menu".equals(nombre)) {
            menu.iniciarAnimacion();
        } else {
            menu.detenerAnimacion();
        }

        // Actualiza las clasificaciones de ambos modos de juego.
        if ("Puntuaciones".equals(nombre)) {
            panelPuntuaciones.actualizarPuntuaciones(gestorPuntuaciones.getPuntuaciones(), gestorPuntuaciones.getPuntuacionesPesadilla());
            panelPuntuaciones.iniciarAnimacion();
        } else {
            panelPuntuaciones.detenerAnimacion();
        }

        if ("Opciones".equals(nombre)) {
            opciones.iniciarAnimacion();
        } else {
            opciones.detenerAnimacion();
        }

        if ("NombreJugador".equals(nombre)) {
            panelNombre.limpiarNombre();
            panelNombre.iniciarAnimacion();
        } else {
            panelNombre.detenerAnimacion();
        }

        if ("Pausa".equals(nombre)) {
            pausa.iniciarAnimacion();
        } else {
            pausa.detenerAnimacion();
        }

        if ("Creditos".equals(nombre)) {
            creditos.iniciarAnimacion();
        } else {
            creditos.detenerAnimacion();
        }

        if ("Controles".equals(nombre)) {
            controles.iniciarAnimacion();
        } else {
            controles.detenerAnimacion();
        }

        if ("Confirmacion".equals(nombre)) {
            confirmacion.iniciarAnimacion();
        } else {
            confirmacion.detenerAnimacion();
        }

        if ("Codigos".equals(nombre)) {
            codigos.limpiarCampos();
            codigos.iniciarAnimacion();
        } else {
            codigos.detenerAnimacion();
        }

        actualizarMusica(nombre);
    }

    /**
     * Selecciona la música correspondiente a la pantalla visible.
     *
     * @param nombre identificador de la pantalla actual.
     */
    private void actualizarMusica(String nombre) {

        switch (nombre) {

            case "Menu":
                gestorAudios.reiniciarMusicaJuego();
                gestorAudios.reproducirMusica("menu.wav");
                break;

            case "Codigos":
                // Mantiene la música del menú.
                break;

            case "Creditos":
                gestorAudios.reproducirMusica("creditos.wav");
                break;

            case "Juego":
                gestorAudios.reanudarMusicaJuego();
                reproducirMusicaNivel();
                break;

            case "Pausa":
                gestorAudios.reproducirMusica("pausa.wav");
                break;

            case "Derrota":
                gestorAudios.reproducirMusica("gameOver.wav");
                break;

            case "Victoria":
                gestorAudios.reproducirMusica("victoria.wav");
                break;

            case "VictoriaFinal":
                gestorAudios.reproducirMusica("victoriaFinal.wav");
                break;

            case "Pesadilla":
                gestorAudios.reproducirMusica("gameOver.wav");
                break;
        }
    }

    /**
     * Reproduce la música correspondiente al nivel actual.
     * El nivel 4 representa el modo Pesadilla.
     */
    private void reproducirMusicaNivel() {

        switch (juego.getNivelActual()) {

            case 1:
                gestorAudios.reproducirMusica("nivel1.wav");
                break;

            case 2:
                gestorAudios.reproducirMusica("nivel2.wav");
                break;

            case 3:
                gestorAudios.reproducirMusica("jefe.wav");
                break;

            case 4:
                gestorAudios.reproducirMusica("pesadilla.wav");
                break;
        }
    }

    /**
     * Permite que otras clases accedan al gestor de audio.
     *
     * @return gestor de audio del videojuego.
     */
    public GestorAudios getGestorAudios() {
        return gestorAudios;
    }

    /**
     * Regresa a la pantalla desde la cual se ingresó a opciones.
     */
    public void volverDesdeOpciones() {
        mostrarPantalla(origenOpciones);
    }

    /**
     * Regresa a la pantalla desde la cual se ingresó a controles.
     */
    public void volverDesdeControles() {
        mostrarPantalla(origenControles);
    }

    /**
     * Cancela la salida de la partida y recupera la pantalla anterior.
     */
    public void cancelarConfirmacion() {
        mostrarPantalla(origenConfirmacion);
    }

    /**
     * Detiene el audio y las animaciones antes de cerrar el videojuego.
     */
    public void salirJuego() {

        gestorAudios.detenerTodo();

        juego.detenerAnimacion();
        menu.detenerAnimacion();
        opciones.detenerAnimacion();
        pausa.detenerAnimacion();
        creditos.detenerAnimacion();
        controles.detenerAnimacion();
        confirmacion.detenerAnimacion();
        codigos.detenerAnimacion();

        // Libera los recursos de la ventana y finaliza el programa.
        dispose();
        System.exit(0);
    }

    /**
     * Inicia una nueva partida normal utilizando el nombre
     * del jugador almacenado anteriormente.
     */
    public void iniciarNuevaPartida() {

        guardarPuntuacion();

        juego.reiniciarPartida();
        juego.actualizarNombreJugador(nombreJugador);

        partidaActiva = true;

        gestorAudios.reiniciarMusicaJuego();
        mostrarPantalla("Juego");
    }

    /**
     * Avanza al siguiente nivel de la partida actual.
     */
    public void iniciarSiguienteNivel() {

        juego.avanzarNivel();
        mostrarPantalla("Juego");
    }

    /**
     * Sobrecarga del método iniciarNuevaPartida que permite
     * recibir el nombre del jugador antes de comenzar.
     *
     * @param nombre nombre ingresado por el jugador.
     */
    public void iniciarNuevaPartida(String nombre) {

        guardarPuntuacion();
        nombreJugador = nombre;
        iniciarNuevaPartida();
    }

    /**
     * Inicia directamente un nivel mediante un código de desarrollador.
     * Las partidas iniciadas mediante códigos no se registran
     * en la clasificación del modo normal.
     *
     * @param nivel nivel que se desea iniciar.
     */
    public void iniciarPartidaConCodigo(int nivel) {

        guardarPuntuacion();

        nombreJugador = "Modo desarrollador";

        juego.reiniciarPartida(nivel);
        juego.actualizarNombreJugador(nombreJugador);

        partidaActiva = false;

        gestorAudios.reiniciarMusicaJuego();

        mostrarPantalla("Juego");
    }

    /**
     * Prepara la pantalla de ingreso del nombre para comenzar
     * una partida en el modo Pesadilla.
     */
    public void iniciarPesadilla() {

        guardarPuntuacion();

        panelNombre.configurarModo(true);

        mostrarPantalla("NombreJugador");
    }

    /**
     * Sobrecarga que inicia una partida en el modo Pesadilla
     * utilizando el nombre ingresado por el jugador.
     *
     * @param nombre nombre del jugador.
     */
    public void iniciarPesadilla(String nombre) {

        guardarPuntuacion();

        nombreJugador = nombre;

        juego.reiniciarPesadilla();
        juego.actualizarNombreJugador(nombreJugador);

        partidaActiva = true;

        gestorAudios.reiniciarMusicaJuego();

        mostrarPantalla("Juego");
    }

    /**
     * Reinicia la partida según el modo que se está jugando,
     * diferenciando Pesadilla, modo desarrollador y modo normal.
     */
    public void reiniciarPartidaActual() {

        if (juego.getNivelActual() == 4) {
            iniciarPesadilla(nombreJugador);
        } else if (!partidaActiva) {
            iniciarPartidaConCodigo(juego.getNivelActual());
        } else {
            iniciarNuevaPartida();
        }
    }

    /**
     * Guarda la puntuación del modo Pesadilla y muestra
     * la pantalla de derrota con los resultados obtenidos.
     */
    public void mostrarDerrotaPesadilla() {

        guardarPuntuacion();

        // Se resta uno porque la oleada actual todavía no se ha completado.
        pantallaPesadilla.actualizarResultados(juego.getPuntuacion(), juego.getOleadaActual() - 1);

        mostrarPantalla("Pesadilla");
    }

    /**
     * Registra la puntuación del jugador en la clasificación
     * correspondiente al modo de juego.
     */
    public void guardarPuntuacion() {

        // Solo registra partidas activas que tengan un nombre válido.
        if (partidaActiva && !nombreJugador.isEmpty()) {

            if (juego.getNivelActual() == 4) {

                // En Pesadilla se registran las oleadas completadas.
                gestorPuntuaciones.registrarPuntuacionPesadilla(nombreJugador, juego.getPuntuacion(), juego.getOleadaActual() - 1);

            } else {

                // En el modo normal se registra el nivel alcanzado.
                gestorPuntuaciones.registrarPuntuacion(nombreJugador, juego.getPuntuacion(), juego.getNivelActual());
            }

            // Evita que la misma partida se registre más de una vez.
            partidaActiva = false;
        }
    }

    /**
     * Configura las acciones generales del teclado para pausar,
     * continuar o solicitar la salida de una partida.
     */
    private void configurarTeclas() {

        // InputMap asocia una tecla con un identificador de acción.
        // WHEN_IN_FOCUSED_WINDOW permite detectar la tecla mientras
        // la ventana del videojuego tiene el foco.
        pnlPrincipal.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("released P"), "pausar");

        // ActionMap relaciona el identificador con la acción que se ejecutará.
        // Se utiliza una clase anónima de AbstractAction para definir el evento.
        pnlPrincipal.getActionMap().put("pausar", new AbstractAction() {

            @Override
            public void actionPerformed(ActionEvent e) {

                if ("Juego".equals(pantallaActual)) {
                    mostrarPantalla("Pausa");
                } else if ("Pausa".equals(pantallaActual)) {
                    mostrarPantalla("Juego");
                }
            }
        });

        // La tecla Escape permite solicitar la salida de la partida.
        pnlPrincipal.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("released ESCAPE"), "volverMenu");

        pnlPrincipal.getActionMap().put("volverMenu", new AbstractAction() {

            @Override
            public void actionPerformed(ActionEvent e) {

                if ("Juego".equals(pantallaActual) || "Pausa".equals(pantallaActual)) {
                    mostrarPantalla("Confirmacion");
                } else if ("Confirmacion".equals(pantallaActual)) {
                    cancelarConfirmacion();
                }
            }
        });
    }
}