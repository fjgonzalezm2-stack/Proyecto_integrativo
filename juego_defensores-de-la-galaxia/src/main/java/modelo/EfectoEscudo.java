/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import contratos.EfectoPowerUp;
import logica.Partida;

public class EfectoEscudo implements EfectoPowerUp {

    
    public static final int DURACION_ESCUDO_TICKS = 300;

    @Override
    public void aplicar(Jugador jugador, Partida partida) {
        jugador.activarEscudo(DURACION_ESCUDO_TICKS);
    }
}