/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import contratos.EfectoPowerUp;
import logica.Partida;
/**
 * Implementa el PowerUp que desplaza a los enemigos hacia su posición inicial.
 */
public class EfectoEmpuje implements EfectoPowerUp {
    /**
     * Aplica el efecto de empuje sobre los enemigos de la partida.
     *
     * @param jugador jugador que recibe el PowerUp.
     * @param partida partida actual.
     */
    @Override
    public void aplicar(Jugador jugador, Partida partida) {
        partida.empujarEnemigosInicio();
    }
}