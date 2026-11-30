/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import contratos.EfectoPowerUp;
import logica.Partida;

/**
 * Implementa el efecto PowerUp que genera dos barreras defensivas.
 */
public class EfectoBarrera implements EfectoPowerUp {

    /**
     * Crea y posiciona dos barreras dentro de la partida.
     *
     * @param jugador jugador asociado al efecto.
     * @param partida partida actual.
     */
    @Override
    public void aplicar(Jugador jugador, Partida partida) {
        // Divide el ancho del juego en cinco espacios iguales.
        double anchoEspacio = EntidadJuego.getAnchoJuegoActual() / 5.0;
        // Calcula los centros del segundo y cuarto espacio.
        double centroEspacio2 = anchoEspacio * 1.5;
        double centroEspacio4 = anchoEspacio * 3.5;
        double posY = 395;
        // Centra cada barrera restando la mitad de su ancho.
        Barrera barreraIzquierda = new Barrera(0, posY);
        barreraIzquierda.setX(centroEspacio2 - (barreraIzquierda.getAncho() / 2.0));
        Barrera barreraDerecha = new Barrera(0, posY);
        barreraDerecha.setX(centroEspacio4 - (barreraDerecha.getAncho() / 2.0));
        partida.agregarBarreras(barreraIzquierda, barreraDerecha);
    }
}