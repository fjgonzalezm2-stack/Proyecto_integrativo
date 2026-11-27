package logica;

import java.util.ArrayList;
import java.util.List;

import modelo.Jugador;
import modelo.Proyectil;
import modelo.enemigos.Enemigo;

public class Partida {

    private Jugador jugador;
    private List<Enemigo> enemigos;
    private List<Proyectil> proyectiles;
    private GestorNiveles gestorNiveles;

    private int puntuacion;
    private boolean partidaTerminada;

    public Partida() {
        jugador = new Jugador(368, 440);
        enemigos = new ArrayList<>();
        proyectiles = new ArrayList<>();
        gestorNiveles = new GestorNiveles();

        puntuacion = 0;
        partidaTerminada = false;
    }

    public void iniciarPartida() {
        cargarNivel();
    }

    private void cargarNivel() {
        enemigos = gestorNiveles.cargarNivel(jugador);
        proyectiles.clear();
    }

    public void siguienteNivel() {
        if (gestorNiveles.hayMasNiveles()) {
            gestorNiveles.siguienteNivel();
            cargarNivel();
        } else {
            partidaTerminada = true;
        }
    }

    public void actualizar() {

        if (partidaTerminada) {
            return;
        }

        // Actualizar al jugador
        jugador.actualizar();

        // Actualizar enemigos
        for (Enemigo enemigo : enemigos) {
            enemigo.actualizar();
        }
        dispararEnemigos();

        // Actualizar proyectiles
        for (Proyectil proyectil : proyectiles) {
            proyectil.actualizar();
        }
        // Detectar colisiones
            detectarColisiones();
        // Detectar contacto entre jugador y enemigos
            detectarColisionJugadorEnemigos();
        // Eliminar enemigos destruidos
        enemigos.removeIf(enemigo -> !enemigo.isActiva());
        // Comprobar si todos los enemigos fueron eliminados
        if (enemigos.isEmpty() && gestorNiveles.getNivelActual() < 4) {
            siguienteNivel();
        }

        // Eliminar proyectiles inactivos
        proyectiles.removeIf(proyectil -> !proyectil.isActiva());

        // Comprobar si el jugador perdió todas sus vidas
        if (jugador.sinVidas()) {
            partidaTerminada = true;
        }
    }

    public void dispararJugador() {

        if (partidaTerminada) {
            return;
        }

        proyectiles.addAll(jugador.disparar());
    }

    private void dispararEnemigos() {

        for (Enemigo enemigo : enemigos) {
            if (enemigo.isActiva()) {
                proyectiles.addAll(enemigo.disparar());
            }
        }
    }

    private void detectarColisiones() {

        for (Proyectil proyectil : proyectiles) {

            if (!proyectil.isActiva()) {
                continue;
            }

            // Proyectil del jugador: busca enemigos
            if (proyectil.getDireccion() == Proyectil.ARRIBA) {

                for (Enemigo enemigo : enemigos) {

                    if (enemigo.isActiva()
                            && proyectil.getLimites().intersects(enemigo.getLimites())) {

                        enemigo.recibirDanio(proyectil.getDanio());
                        proyectil.destruir();

                        // Sumar puntos si el enemigo fue eliminado
                        if (!enemigo.isActiva()) {
                            puntuacion += enemigo.getPuntos();
                        }

                        break;
                    }
                }
            }

            // Proyectil enemigo: busca al jugador
            else if (proyectil.getDireccion() == Proyectil.ABAJO) {

                if (proyectil.getLimites().intersects(jugador.getLimites())) {

                    jugador.alColisionar(proyectil);
                    proyectil.destruir();
                }
            }
        }
    }

    private void detectarColisionJugadorEnemigos() {

        for (Enemigo enemigo : enemigos) {

            if (enemigo.isActiva()
                    && enemigo.getLimites().intersects(jugador.getLimites())) {

                jugador.alColisionar(enemigo);

                enemigo.destruir();
            }
        }
    }

    public Jugador getJugador() {
        return jugador;
    }

    public List<Enemigo> getEnemigos() {
        return enemigos;
    }

    public List<Proyectil> getProyectiles() {
        return proyectiles;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public boolean isPartidaTerminada() {
        return partidaTerminada;
    }
    public int getNivelActual() {
    return gestorNiveles.getNivelActual();
    }
}
