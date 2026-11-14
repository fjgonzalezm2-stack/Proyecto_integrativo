package contratos;

import java.awt.Rectangle;

/**
 * Contrato para todo objeto del juego que puede chocar con otro.
 * Lo implementa EntidadJuego y, por herencia, todas sus subclases.
 */
public interface Colisionable {

    /**
     * Entrega el rectángulo que ocupa el objeto en pantalla.
     *
     * @return límites del objeto, usados para detectar colisiones
     */
    Rectangle getLimites();

    /**
     * Define cómo reacciona el objeto cuando choca con otro.
     *
     * @param otro objeto con el que se produjo la colisión
     */
    void alColisionar(Colisionable otro);
}