/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import contratos.EfectoPowerUp;
import logica.Partida;

public class EfectoBarrera implements EfectoPowerUp {

    @Override
    public void aplicar(Jugador jugador, Partida partida) {
        double anchoEspacio = EntidadJuego.ANCHO_JUEGO / 5.0; 

        double centroEspacio2 = anchoEspacio * 1.5;
        double centroEspacio4 = anchoEspacio * 3.5;

        double posY = 395;

        Barrera barreraIzquierda = new Barrera(0, posY);
        barreraIzquierda.setX(centroEspacio2 - (barreraIzquierda.getAncho() / 2.0));

        Barrera barreraDerecha = new Barrera(0, posY);
        barreraDerecha.setX(centroEspacio4 - (barreraDerecha.getAncho() / 2.0));

        partida.agregarBarreras(barreraIzquierda, barreraDerecha);
    }
}