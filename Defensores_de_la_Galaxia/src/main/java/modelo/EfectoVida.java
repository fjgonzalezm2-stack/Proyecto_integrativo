/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import contratos.EfectoPowerUp;
import logica.Partida;
/**
 * Implementa el PowerUp que otorga una vida adicional al jugador.
 */
public class EfectoVida implements EfectoPowerUp {
    /**
     * Incrementa las vidas del jugador.
     *
     * @param jugador jugador que recibe el efecto.
     * @param partida partida actual.
     */
    @Override
    public void aplicar(Jugador jugador, Partida partida) {
        jugador.ganarVida();
    }
}