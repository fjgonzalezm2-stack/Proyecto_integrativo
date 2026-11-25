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
            if (e.getX() < j.getX()) {
                e.setX(e.getX() + 2);
            } else if (e.getX() > j.getX()) {
                e.setX(e.getX() - 2);
            }
            e.setY(e.getY() + 3);
        };
    }
}