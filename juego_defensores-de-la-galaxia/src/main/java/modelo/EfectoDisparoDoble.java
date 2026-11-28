/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import contratos.EfectoPowerUp;
import logica.Partida;

public class EfectoDisparoDoble implements EfectoPowerUp {

    public static final int DURACION_DISPARO_DOBLE_TICKS = 180;

    @Override
    public void aplicar(Jugador jugador, Partida partida) {
        jugador.activarDisparoDoble(DURACION_DISPARO_DOBLE_TICKS);
    }
}