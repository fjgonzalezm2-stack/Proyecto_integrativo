package contratos;

import modelo.Jugador;
import modelo.enemigos.Enemigo;

/** Forma en que se mueve un enemigo. */
@FunctionalInterface
public interface EstrategiaMovimiento {

    void mover(Enemigo e);

    static EstrategiaMovimiento horizontal() {
        return e -> e.setX(e.getX() + e.getDireccion() * e.getVelocidad());
    }

    static EstrategiaMovimiento zigzag() {
        return e -> {
            e.setX(e.getX() + e.getDireccion() * e.getVelocidad());
            e.setY(e.getY() + (e.getCiclos() % 40 < 20 ? 0.5 : -0.5));
        };
    }

    static EstrategiaMovimiento descenso() {
        return e -> e.setY(e.getY() + e.getVelocidad() * 2);
    }

    static EstrategiaMovimiento persecucion(Jugador j) {
        return e -> {

            // Centrar el kamikaze respecto al jugador.
            double objetivoX = j.getX() + (j.getAncho() - e.getAncho()) / 2.0;

            if (e.getX() < objetivoX) {
                e.setX(Math.min(e.getX() + 2, objetivoX));
            } else if (e.getX() > objetivoX) {
                e.setX(Math.max(e.getX() - 2, objetivoX));
            }

            // Acercarse hasta entrar ligeramente en el área del jugador.
            double limiteY = j.getY() - e.getAlto() + 5;

            if (e.getY() < limiteY) {
                e.setY(Math.min(e.getY() + 3, limiteY));
            }
        };
    }
}