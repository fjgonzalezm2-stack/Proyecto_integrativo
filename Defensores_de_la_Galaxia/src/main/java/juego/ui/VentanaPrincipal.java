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

public class VentanaPrincipal extends JFrame {
    private CardLayout card;
    private JPanel pnlPrincipal;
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
    private GestorPuntuaciones gestorPuntuaciones = new GestorPuntuaciones();
    private boolean partidaActiva = false;
    private String nombreJugador = "";
    private String origenConfirmacion = "Juego";
    private String origenControles = "Menu";
    private String pantallaActual = "Menu";
    private String origenOpciones = "Menu";
    private GestorAudios gestorAudios = new GestorAudios();

    public VentanaPrincipal() {
        setTitle("Defensores de la Galaxia");
        setUndecorated(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH); //Pantalla completa
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Creamos el CardLayout
        card = new CardLayout();
        pnlPrincipal = new JPanel(card);
        // Creamos las pantallas
        menu = new PanelMenu(this);
        opciones = new PanelOpciones(this);
        pausa = new PanelPausa(this);
        creditos= new PanelCreditos(this);
        controles= new PanelControles(this);
        codigos = new PanelCodigos(this);
        confirmacion = new PanelConfirmacion(this);
        panelNombre = new PanelNombreJugador(this);
        panelPuntuaciones = new PanelPuntuaciones(this);
        PantallaDerrota derrota = new PantallaDerrota(this);
        PantallaVictoria victoria = new PantallaVictoria(this);
        PantallaVictoriaFinal victoriaFinal = new PantallaVictoriaFinal(this);
        pantallaPesadilla = new PantallaPesadilla(this);
        // Pantalla del juego con fondo animado
        juego = new PanelJuego(this);
        
        // Registramos las pantallas
        pnlPrincipal.add(menu, "Menu");
        pnlPrincipal.add(opciones, "Opciones");
        pnlPrincipal.add(panelNombre, "NombreJugador");
        pnlPrincipal.add(pausa, "Pausa");
        pnlPrincipal.add(panelPuntuaciones, "Puntuaciones");
        pnlPrincipal.add(creditos,"Creditos");
        pnlPrincipal.add(controles,"Controles");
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
    // Metodo para cambiar de pantalla
    public void mostrarPantalla(String nombre) {
    if ("Derrota".equals(nombre) || "VictoriaFinal".equals(nombre)) {
        guardarPuntuacion();
    }

    if ("Menu".equals(nombre)) {
        guardarPuntuacion();
        nombreJugador = "";
        juego.actualizarNombreJugador("");
        panelNombre.limpiarNombre();
        panelNombre.configurarModo(false);
    }    
    if ("Juego".equals(pantallaActual) && "Pausa".equals(nombre)) {
        gestorAudios.pausarMusicaJuego();
        gestorAudios.detenerEfectos();
    }
    if ("Confirmacion".equals(nombre)) {
        origenConfirmacion = pantallaActual;
    }
    if ("Controles".equals(nombre)) {
        origenControles = pantallaActual;
    }    
    if ("Opciones".equals(nombre)) {
        origenOpciones = pantallaActual;
    }
    
    pantallaActual = nombre;
    card.show(pnlPrincipal, nombre);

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
    if ("Controles".equals(nombre)){
        controles.iniciarAnimacion();
    }else{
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
    private void actualizarMusica(String nombre) {

    switch (nombre) {

        case "Menu":
            gestorAudios.reiniciarMusicaJuego();
            gestorAudios.reproducirMusica("menu.wav");
            break;

        case "Codigos":
            // Mantener la musica del menu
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
    public GestorAudios getGestorAudios() {
        return gestorAudios;
    }
    public void volverDesdeOpciones() {
        mostrarPantalla(origenOpciones);
    } 
    public void volverDesdeControles() {
        mostrarPantalla(origenControles);
    }
    public void cancelarConfirmacion() {
        mostrarPantalla(origenConfirmacion);
    }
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
        dispose();
        System.exit(0);
    }
    public void iniciarNuevaPartida() {
        guardarPuntuacion();

        juego.reiniciarPartida();
        juego.actualizarNombreJugador(nombreJugador);

        partidaActiva = true;

        gestorAudios.reiniciarMusicaJuego();
        mostrarPantalla("Juego");
    }
    public void iniciarSiguienteNivel() {
        juego.avanzarNivel();
        mostrarPantalla("Juego");
    }
    public void iniciarNuevaPartida(String nombre) {
        guardarPuntuacion();
        nombreJugador = nombre;
        iniciarNuevaPartida();
    }
    public void iniciarPartidaConCodigo(int nivel) {

        guardarPuntuacion();

        nombreJugador = "Modo desarrollador";

        juego.reiniciarPartida(nivel);
        juego.actualizarNombreJugador(nombreJugador);

        partidaActiva = false;

        gestorAudios.reiniciarMusicaJuego();

        mostrarPantalla("Juego");
    }
    public void iniciarPesadilla() {

        guardarPuntuacion();

        panelNombre.configurarModo(true);

        mostrarPantalla("NombreJugador");
    }
    public void iniciarPesadilla(String nombre) {

        guardarPuntuacion();

        nombreJugador = nombre;

        juego.reiniciarPesadilla();
        juego.actualizarNombreJugador(nombreJugador);

        partidaActiva = true;

        gestorAudios.reiniciarMusicaJuego();

        mostrarPantalla("Juego");
    }
    public void reiniciarPartidaActual() {

        if (juego.getNivelActual() == 4) {
        iniciarPesadilla(nombreJugador);
        } else if (!partidaActiva) {
            iniciarPartidaConCodigo(juego.getNivelActual());
        } else {
            iniciarNuevaPartida();
        }
    }
    public void mostrarDerrotaPesadilla() {
        guardarPuntuacion();
        pantallaPesadilla.actualizarResultados(juego.getPuntuacion(), juego.getOleadaActual() - 1);
        mostrarPantalla("Pesadilla");
    }
    public void guardarPuntuacion() {

        if (partidaActiva && !nombreJugador.isEmpty()) {
            if (juego.getNivelActual() == 4) {
                gestorPuntuaciones.registrarPuntuacionPesadilla(nombreJugador, juego.getPuntuacion(), juego.getOleadaActual() - 1);

            } else {

                gestorPuntuaciones.registrarPuntuacion(nombreJugador, juego.getPuntuacion(), juego.getNivelActual());
            }
            partidaActiva = false;
        }
    }
    private void configurarTeclas() {
    // Tecla P: pausar y continuar
    pnlPrincipal.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
            .put(KeyStroke.getKeyStroke("released P"), "pausar");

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

    // Tecla ESC: volver al menu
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