package logica;

import java.util.ArrayList;
import java.util.List;
import java.awt.Color;
import java.awt.Graphics2D;


import juego.pruebajuego.TipoSprite;
import modelo.Proyectil;
import modelo.ProyectilEnemigo;
import modelo.Jugador;
import modelo.enemigos.Enemigo;
import modelo.enemigos.EnemigoBasico;
import modelo.enemigos.EnemigoTirador;
import modelo.enemigos.EnemigoKamikaze;

public class GestorNiveles {

    private int nivelActual;

    public GestorNiveles() {
        nivelActual = 1;
    }

    public List<Enemigo> cargarNivel(Jugador jugador) {

        List<Enemigo> enemigos = new ArrayList<>();

        switch (nivelActual) {

            case 1:
                enemigos.add(new EnemigoBasico(150, 80));
                enemigos.add(new EnemigoBasico(350, 80));
                break;

            case 2:
                enemigos.add(new EnemigoBasico(150, 80));
                enemigos.add(new EnemigoBasico(350, 80));
                enemigos.add(new EnemigoTirador(250, 150));
                break;

            case 3:
                enemigos.add(new EnemigoBasico(150, 80));
                enemigos.add(new EnemigoBasico(350, 80));
                enemigos.add(new EnemigoTirador(250, 150));
                enemigos.add(new EnemigoKamikaze(450, 100, jugador));
                break;

            case 4:
                
    enemigos.add(new Enemigo(336, 60, 128, 500, 15, 2, TipoSprite.EN_JEFE) {

        private int contadorDisparo = 0;
        @Override
        public void actualizar() {

            if (tocaBorde()) {
                invertirDireccion();
            }

            moverYAnimar();

            if (contadorDisparo > 0) {
                contadorDisparo--;
            }
        }

        @Override
        public void dibujar(Graphics2D g) {
            dibujarSprite(g, Color.RED);
        }

        @Override
        public List<Proyectil> disparar() {

            List<Proyectil> disparos = new ArrayList<>();

            if (contadorDisparo == 0) {

                disparos.add(new ProyectilEnemigo(
                        getX() + getAncho() / 2 - 3,
                        getY() + getAlto(),
                        7
                ));

                contadorDisparo = 90;
            }

            return disparos;
        }
    });
                break;

            default:
                break;
        }

        return enemigos;
    }

    public int getNivelActual() {
        return nivelActual;
    }

    public boolean hayMasNiveles() {
        return nivelActual < 4;
    }

    public void siguienteNivel() {
        if (hayMasNiveles()) {
            nivelActual++;
        }
    }

    public void reiniciarNiveles() {
        nivelActual = 1;
    }
}
