/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import contratos.EfectoPowerUp;
import logica.Partida;

public class EfectoEmpuje implements EfectoPowerUp {

    @Override
    public void aplicar(Jugador jugador, Partida partida) {
        partida.empujarEnemigosInicio();
    }
}
