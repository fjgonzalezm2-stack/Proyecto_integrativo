/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import contratos.EfectoPowerUp;
import logica.Partida;
/**
 * Implementa el PowerUp que duplica temporalmente la velocidad del jugador.
 */
public class EfectoVelocidad implements EfectoPowerUp {
    // Duración del efecto: 480 ticks (aproximadamente 8 segundos).
    public static final int DURACION_VELOCIDAD_TICKS = 480;
    /**
     * Activa la velocidad doble durante el tiempo establecido.
     *
     * @param jugador jugador que recibe el efecto.
     * @param partida partida actual.
     */
    @Override
    public void aplicar(Jugador jugador, Partida partida) {
        jugador.activarVelocidadDoble(DURACION_VELOCIDAD_TICKS);
    }
}
