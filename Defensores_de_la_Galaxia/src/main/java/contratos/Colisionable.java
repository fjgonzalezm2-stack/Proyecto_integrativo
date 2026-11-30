package contratos;

import java.awt.Rectangle;
/**
 * Define el comportamiento de las entidades que pueden colisionar.
 */
public interface Colisionable {
    /** Obtiene los límites de colisión. */
    Rectangle getLimites();
    /** Gestiona la colisión con otra entidad. */
    void alColisionar(Colisionable otro);
}