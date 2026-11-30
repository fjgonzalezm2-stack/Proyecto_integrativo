package modelo;

import java.awt.Color;
import java.awt.Graphics2D;

import contratos.Colisionable;

/**
 * Representa una barrera defensiva que protege al jugador
 * y se deteriora al recibir impactos.
 */
public class Barrera extends EntidadJuego {

    public static final int RESISTENCIA_MAXIMA = 3;
    private static final int TAMANO_PIXEL = 4;
    private static final int COLUMNAS = 20;
    private static final int FILAS = 4;

    private int resistencia;

    /**
     * Crea una barrera con su resistencia máxima.
     *
     * @param x posición horizontal.
     * @param y posición vertical.
     */
    public Barrera(double x, double y) {
        super(x, y, COLUMNAS * TAMANO_PIXEL, FILAS * TAMANO_PIXEL);
        this.resistencia = RESISTENCIA_MAXIMA;
    }

    /**
     * La barrera permanece estática y no requiere actualización.
     */
    @Override
    public void actualizar() {
    }

    /**
     * Dibuja la barrera según su resistencia actual.
     *
     * @param g contexto gráfico.
     */
    @Override
    public void dibujar(Graphics2D g) {
        if (!isActiva()) return;

        Color colorPrincipal;
        Color colorBrillo;

        // Modifica los colores según el deterioro de la barrera.
        if (resistencia == 3) {
            colorPrincipal = new Color(0, 215, 255);
            colorBrillo = new Color(175, 245, 255);
        } else if (resistencia == 2) {
            colorPrincipal = new Color(0, 175, 225);
            colorBrillo = new Color(120, 220, 245);
        } else {
            colorPrincipal = new Color(0, 130, 185);
            colorBrillo = new Color(80, 180, 215);
        }

        int baseX = (int) getX();
        int baseY = (int) getY();

        for (int fila = 0; fila < FILAS; fila++) {
            for (int col = 0; col < COLUMNAS; col++) {

                // Utiliza el módulo para generar huecos que simulan el daño.
                if (resistencia <= 2 && (fila + col * 3) % 5 == 0) continue;
                if (resistencia == 1 && (fila * 2 + col) % 3 == 0) continue;

                int px = baseX + col * TAMANO_PIXEL;
                int py = baseY + fila * TAMANO_PIXEL;

                g.setColor(fila == 0 ? colorBrillo : colorPrincipal);
                g.fillRect(px, py, TAMANO_PIXEL, TAMANO_PIXEL);
            }
        }
    }

    /**
     * Reduce la resistencia y destruye la barrera al llegar a cero.
     */
    public void recibirImpacto() {
        resistencia--;
        if (resistencia <= 0) {
            destruir();
        }
    }

    /**
     * Gestiona las colisiones de la barrera con proyectiles.
     *
     * @param otro entidad con la que colisiona.
     */
    @Override
    public void alColisionar(Colisionable otro) {

        if (!isActiva()) return;

        if (otro instanceof Proyectil disparo) {

            if (disparo.isActiva()) {
                disparo.destruir();
                recibirImpacto();
            }
        }
    }
    /**
     * Obtiene la resistencia restante de la barrera.
     *
     * @return resistencia actual.
     */
    public int getResistencia() {
        return resistencia;
    }
}