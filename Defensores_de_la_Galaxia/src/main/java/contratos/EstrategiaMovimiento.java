package contratos;

import modelo.Jugador;
import modelo.enemigos.Enemigo;
/**
 * Interfaz funcional que define estrategias de movimiento mediante expresiones lambda.
 */
@FunctionalInterface
public interface EstrategiaMovimiento {
    /** Ejecuta el movimiento del enemigo. */
    void mover(Enemigo e);
    /** Desplaza al enemigo horizontalmente según su dirección y velocidad. */
    static EstrategiaMovimiento horizontal() {
        return e -> e.setX(e.getX() + e.getDireccion() * e.getVelocidad());
    }
    /** Combina el movimiento horizontal con una oscilación vertical. */
    static EstrategiaMovimiento zigzag() {
        return e -> {
            e.setX(e.getX() + e.getDireccion() * e.getVelocidad());

            // Alterna el movimiento vertical cada 20 ciclos.
            e.setY(e.getY() + (e.getCiclos() % 40 < 20 ? 0.5 : -0.5));
        };
    }
    /** Desplaza al enemigo hacia abajo al doble de su velocidad. */
    static EstrategiaMovimiento descenso() {
        return e -> e.setY(e.getY() + e.getVelocidad() * 2);
    }
    /**
     * Genera una estrategia de persecución hacia el jugador.
     *
     * @param j jugador objetivo.
     * @return estrategia de persecución.
     */
    static EstrategiaMovimiento persecucion(Jugador j) {
        return e -> {
            // Centra el kamikaze respecto al jugador.
            double objetivoX = j.getX() + (j.getAncho() - e.getAncho()) / 2.0;
            if (e.getX() < objetivoX) {
                e.setX(Math.min(e.getX() + 2, objetivoX));
            } else if (e.getX() > objetivoX) {
                e.setX(Math.max(e.getX() - 2, objetivoX));
            }
            // Permite que el kamikaze entre ligeramente en el área del jugador.
            double limiteY = j.getY() - e.getAlto() + 5;
            if (e.getY() < limiteY) {
                e.setY(Math.min(e.getY() + 3, limiteY));
            }
        };
    }
}