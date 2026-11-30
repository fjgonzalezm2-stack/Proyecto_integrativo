package contratos;

import java.util.List;

import modelo.Proyectil;
/**
 * Define el comportamiento de las entidades capaces de disparar.
 */
public interface Disparador {
    /** Genera y devuelve una lista de proyectiles. */
    List<Proyectil> disparar();
}