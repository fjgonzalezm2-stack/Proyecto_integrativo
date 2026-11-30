package juego.fuentes;

import java.awt.Font;
import java.io.InputStream;

/**
 * Administra la fuente Pixelify Sans utilizada en las interfaces
 * y proporciona una fuente alternativa en caso de errores de carga.
 */
public class GestorFuentes {

    // Carga la fuente una sola vez al inicializar la clase.
    private static Font fuenteRetro = cargarFuente();

    /**
     * Carga la fuente personalizada desde los recursos del proyecto.
     *
     * @return fuente personalizada o Arial en caso de error.
     */
    private static Font cargarFuente() {

        // Cierra automáticamente el flujo después de cargar la fuente.
        try (InputStream archivo = GestorFuentes.class.getResourceAsStream("/fuentes/PixelifySans-VariableFont_wght.ttf")){

            return Font.createFont(Font.TRUETYPE_FONT, archivo);

        } catch (Exception e) {

            System.out.println("No se pudo cargar la fuente Pixelify Sans");
            e.printStackTrace();
            return new Font("Arial", Font.PLAIN, 16);
        }
    }

    /**
     * Obtiene la fuente con el tamaño solicitado.
     *
     * @param tamanio tamaño de la fuente en puntos.
     * @return fuente con el tamaño especificado.
     */
    public static Font obtenerFuente(float tamanio) {
        return fuenteRetro.deriveFont(tamanio);
    }
}