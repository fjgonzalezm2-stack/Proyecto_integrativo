package juego.fuentes;

import java.awt.Font;
import java.io.InputStream;

public class GestorFuentes {

    private static Font fuenteRetro = cargarFuente();

    private static Font cargarFuente() {
        try (InputStream archivo = GestorFuentes.class
                .getResourceAsStream("/fuentes/Retro Gaming.ttf")) {

            return Font.createFont(Font.TRUETYPE_FONT, archivo);

        } catch (Exception e) {
            System.out.println("No se pudo cargar la fuente Retro Gaming");
            return new Font("Arial", Font.PLAIN, 16);
        }
    }

    public static Font obtenerFuente(float tamanio) {
        return fuenteRetro.deriveFont(tamanio);
    }
}