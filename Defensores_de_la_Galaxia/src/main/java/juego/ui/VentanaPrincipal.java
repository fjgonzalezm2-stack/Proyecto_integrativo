/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.ui;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

import juego.audio.GestorAudios;
import juego.fondo.JuegoFondo;

public class VentanaPrincipal extends JFrame {
    private CardLayout card;
    private JPanel pnlPrincipal;
    private JuegoFondo fondo;
    private PanelMenu menu;
    private PanelOpciones opciones;
    private PanelPausa pausa;
    private PanelCreditos creditos;
    private PanelHud hud;
    private PanelControles controles;
    private String origenControles = "Menu";
    private String pantallaActual = "Menu";
    private String origenOpciones = "Menu";
    private GestorAudios gestorAudios = new GestorAudios();

    public VentanaPrincipal() {
        setTitle("Defensores de la Galaxia");
        setSize(800, 600);
        setLocationRelativeTo(null);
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
        PantallaDerrota derrota = new PantallaDerrota(this);
        PantallaVictoria victoria = new PantallaVictoria(this);
        PantallaVictoriaFinal victoriaFinal = new PantallaVictoriaFinal(this);
        // Pantalla del juego con fondo animado
        JPanel pnlJuego = new JPanel(new BorderLayout());

        fondo = new JuegoFondo();
        pnlJuego.add(fondo, BorderLayout.CENTER);
        hud = new PanelHud();
        pnlJuego.add(hud, BorderLayout.NORTH);
        
        // Registramos las pantallas
        pnlPrincipal.add(menu, "Menu");
        pnlPrincipal.add(opciones, "Opciones");
        pnlPrincipal.add(pausa, "Pausa");
        pnlPrincipal.add(creditos,"Creditos");
        pnlPrincipal.add(controles,"Controles");
        pnlPrincipal.add(pnlJuego, "Juego");
        pnlPrincipal.add(derrota, "Derrota");
        pnlPrincipal.add(victoria, "Victoria");
        pnlPrincipal.add(victoriaFinal, "VictoriaFinal");
        add(pnlPrincipal);
        configurarTeclas();
        mostrarPantalla("Menu");
        gestorAudios.reproducirMusica("menu.wav");
    }
    // Metodo para cambiar de pantalla
    public void mostrarPantalla(String nombre) {
    if ("Controles".equals(nombre)) {
        origenControles = pantallaActual;
    }    
    if ("Opciones".equals(nombre)) {
        origenOpciones = pantallaActual;
    }
    if (("Juego".equals(pantallaActual) || "Pausa".equals(pantallaActual))
        && !"Juego".equals(nombre) && !"Pausa".equals(nombre)) {
    gestorAudios.reproducirMusica("menu.wav");
    }
    pantallaActual = nombre;
    card.show(pnlPrincipal, nombre);

    if ("Juego".equals(nombre)) {
        fondo.iniciarAnimacion();
        gestorAudios.detenerMusica();
    } else {
        fondo.detenerAnimacion();
    }

    if ("Menu".equals(nombre)) {
        menu.iniciarAnimacion();
    } else {
        menu.detenerAnimacion();
    }

    if ("Opciones".equals(nombre)) {
        opciones.iniciarAnimacion();
    } else {
        opciones.detenerAnimacion();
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
    public void salirJuego() {
        gestorAudios.detenerMusica();

        fondo.detenerAnimacion();
        menu.detenerAnimacion();
        opciones.detenerAnimacion();
        pausa.detenerAnimacion();
        creditos.detenerAnimacion();
        controles.detenerAnimacion();

        dispose();
        System.exit(0);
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
    pnlPrincipal.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
            .put(KeyStroke.getKeyStroke("released ESCAPE"), "volverMenu");

    pnlPrincipal.getActionMap().put("volverMenu", new AbstractAction() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if ("Juego".equals(pantallaActual) ||
                "Pausa".equals(pantallaActual)) {
                mostrarPantalla("Menu");
            }
        }
    });
}
}