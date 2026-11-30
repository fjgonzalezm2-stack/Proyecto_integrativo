package juego.fuentes;

import java.awt.Font;
import java.io.InputStream;

/**
 * Administra la fuente tipográfica utilizada en las interfaces del videojuego.
 * Permite reutilizar la fuente Retro Gaming en diferentes tamaños
 * y proporciona una fuente alternativa en caso de errores de carga.
 */
public class GestorFuentes {

    // Carga la fuente una sola vez al inicializar la clase.
    private static Font fuenteRetro = cargarFuente();

    /**
     * Carga la fuente personalizada desde los recursos del proyecto.
     * En caso de no encontrar el archivo o producirse un error,
     * utiliza Arial como fuente alternativa.
     *
     * @return fuente tipográfica utilizada por el videojuego.
     */
    private static Font cargarFuente() {

        // Utiliza try-with-resources para cerrar automáticamente
        // el flujo de entrada después de cargar la fuente.
        try (InputStream archivo = GestorFuentes.class.getResourceAsStream("/fuentes/Retro Gaming.ttf")) {

            // Crea un objeto Font a partir de un archivo TrueType.
            return Font.createFont(Font.TRUETYPE_FONT, archivo);

        } catch (Exception e) {

            // Permite mantener el funcionamiento de las interfaces
            // aunque la fuente personalizada no esté disponible.
            System.out.println("No se pudo cargar la fuente Retro Gaming");
            return new Font("Arial", Font.PLAIN, 16);
        }
    }

    /**
     * Obtiene una variante de la fuente con el tamaño solicitado,
     * sin necesidad de cargar nuevamente el archivo original.
     *
     * @param tamanio tamaño de la fuente en puntos.
     * @return fuente con el tamaño especificado.
     */
    public static Font obtenerFuente(float tamanio) {
        return fuenteRetro.deriveFont(tamanio);
    }
}