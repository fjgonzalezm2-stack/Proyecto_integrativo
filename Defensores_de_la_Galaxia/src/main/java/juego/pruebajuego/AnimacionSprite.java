/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.pruebajuego;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

/**
 * Gestiona la carga, transparencia y animación de los sprites del videojuego.
 */
public class AnimacionSprite {

    public static final int FRAME_SIZE = 32;
    private final BufferedImage[] frames = new BufferedImage[4];
    private int currentFrame = 0;

    /**
     * Carga una animación según el tipo de sprite.
     *
     * @param tipo tipo de sprite.
     * @param clearWhiteBg indica si se elimina el fondo blanco.
     * @throws IOException si ocurre un error de carga.
     */
    public AnimacionSprite(TipoSprite tipo, boolean clearWhiteBg) throws IOException {
        this(tipo.getResourcePath(), clearWhiteBg);
    }

    /**
     * Carga la imagen y la divide en cuatro fotogramas.
     *
     * @param resourcePath ruta del recurso.
     * @param clearWhiteBg indica si se elimina el fondo blanco.
     * @throws IOException si ocurre un error de carga.
     */
    public AnimacionSprite(String resourcePath, boolean clearWhiteBg) throws IOException {
        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new IOException("No se encontró el recurso: " + resourcePath);
            }

            // Convierte la imagen a un formato compatible con transparencia.
            BufferedImage raw = ImageIO.read(is);
            BufferedImage sheet = new BufferedImage(raw.getWidth(), raw.getHeight(), BufferedImage.TYPE_INT_ARGB);

            Graphics2D g2d = sheet.createGraphics();
            g2d.drawImage(raw, 0, 0, null);
            g2d.dispose();

            if (clearWhiteBg) {
                Transparencia(sheet);
            }

            // Extrae cuatro fotogramas de 32x32 desde una cuadrícula de 2x2.
            for (int i = 0; i < 4; i++) {
                int x = (i % 2) * FRAME_SIZE;
                int y = (i / 2) * FRAME_SIZE;

                frames[i] = new BufferedImage(FRAME_SIZE, FRAME_SIZE, BufferedImage.TYPE_INT_ARGB);

                Graphics2D fg = frames[i].createGraphics();
                fg.drawImage(sheet, 0, 0, FRAME_SIZE, FRAME_SIZE, x, y, x + FRAME_SIZE, y + FRAME_SIZE, null);
                fg.dispose();
            }
        }
    }

    /**
     * Convierte los píxeles blancos en transparentes.
     *
     * @param img imagen que se modificará.
     */
    private void Transparencia(BufferedImage img) {
        for (int y = 0; y < img.getHeight(); y++) {
            for (int x = 0; x < img.getWidth(); x++) {

                int argb = img.getRGB(x, y);

                // Extrae los componentes rojo, verde y azul mediante operaciones de bits.
                int r = (argb >> 16) & 0xFF;
                int g = (argb >> 8) & 0xFF;
                int b = argb & 0xFF;

                if (r == 255 && g == 255 && b == 255) {
                    img.setRGB(x, y, 0x00000000);
                }
            }
        }
    }

    /**
     * Avanza al siguiente fotograma de forma cíclica.
     */
    public void nextFrame() {
        currentFrame = (currentFrame + 1) % frames.length;
    }

    /**
     * Establece un fotograma específico si su índice es válido.
     *
     * @param index índice del fotograma.
     */
    public void setFrame(int index) {
        if (index >= 0 && index < frames.length) {
            currentFrame = index;
        }
    }

    /**
     * Obtiene el índice del fotograma actual.
     *
     * @return índice actual.
     */
    public int getCurrentFrame() {
        return currentFrame;
    }

    /**
     * Dibuja el fotograma actual en la posición y escala indicadas.
     *
     * @param g contexto gráfico.
     * @param x posición horizontal.
     * @param y posición vertical.
     * @param scale factor de escala.
     */
    public void draw(Graphics g, int x, int y, int scale) {
        Graphics2D g2d = (Graphics2D) g;

        // Conserva la apariencia pixelada al ampliar el sprite.
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);

        int size = FRAME_SIZE * Math.max(1, scale);
        g2d.drawImage(frames[currentFrame], x, y, size, size, null);
    }
}