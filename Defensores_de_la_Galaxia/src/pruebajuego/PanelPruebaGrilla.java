/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebajuego;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class PanelPruebaGrilla extends JPanel {
    private static final int WIDTH = 640;
    private static final int HEIGHT = 680;
    private static final int SCALE = 2; // 32 * 2 = 64x64 px en pantalla
    private static final int SPRITE_PX = AnimacionSprite.FRAME_SIZE * SCALE;

    private static final int ROWS = 3;
    private static final int COLS = 6;
    private static final int GAP_X = 18;
    private static final int GAP_Y = 16;

    private final Map<TipoSprite, AnimacionSprite> sprites = new EnumMap<>(TipoSprite.class);
    private final List<EnemigoGrilla> enemigos = new ArrayList<>();
    private final List<Bala> balasJugador = new ArrayList<>();
    private final List<Bala> balasEnemigas = new ArrayList<>();

    // Estado del jugador
    private int playerX = (WIDTH - SPRITE_PX) / 2;
    private final int playerY = HEIGHT - SPRITE_PX - 36;
    private final int playerSpeed = 5;
    private boolean leftPressed;
    private boolean rightPressed;
    private boolean shootPressed;
    private int playerFrame = 0;
    private long lastPlayerAnimTime = 0;
    private long lastPlayerShootTime = 0;
    private final int playerShootCooldownMs = 260;
    private final int playerBulletSpeed = 8;

    // Estado de la formación en zigzag
    private int gridDirection = 1; // 1 = derecha, -1 = izquierda
    private final int stepX = 10;
    private final int stepY = 24;
    private int gridFrame = 0;
    private long lastMoveTime = 0;
    private long lastGridAnimTime = 0;
    private final int moveIntervalMs = 260;
    private final int animIntervalMs = 220;

    // Disparo de tiradores
    private long lastEnemyShootTime = 0;
    private final int enemyShootIntervalMs = 1300;
    private final int enemyBulletSpeed = 5;

    private static class EnemigoGrilla {
        final TipoSprite tipo;
        int x;
        int y;

        EnemigoGrilla(TipoSprite tipo, int x, int y) {
            this.tipo = tipo;
            this.x = x;
            this.y = y;
        }

        Rectangle getBounds() {
            return new Rectangle(x + 6, y + 6, SPRITE_PX - 12, SPRITE_PX - 12);
        }
    }

    private static class Bala {
        int x;
        int y;
        final int width;
        final int height;
        final int dy;

        Bala(int x, int y, int width, int height, int dy) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.dy = dy;
        }

        Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }
    }

    public PanelPruebaGrilla() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(14, 16, 26));
        setFocusable(true);

        cargarSprites();
        crearGrillaEnemigos();
        configurarTeclado();

        long now = System.currentTimeMillis();
        lastMoveTime = now;
        lastGridAnimTime = now;
        lastPlayerAnimTime = now;
        lastPlayerShootTime = now;
        lastEnemyShootTime = now;

        // Bucle principal de ~60 FPS
        Timer gameLoop = new Timer(16, e -> actualizar());
        gameLoop.start();
    }

    private void cargarSprites() {
        try {
            sprites.put(TipoSprite.JUGADOR, new AnimacionSprite(TipoSprite.JUGADOR, true));
            sprites.put(TipoSprite.EN_KAMIKASE, new AnimacionSprite(TipoSprite.EN_KAMIKASE, true));
            sprites.put(TipoSprite.EN_TIRADOR, new AnimacionSprite(TipoSprite.EN_TIRADOR, true));
            sprites.put(TipoSprite.EN_COMUN, new AnimacionSprite(TipoSprite.EN_COMUN, true));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                this,
                "Error cargando sprites:\n" + e.getMessage(),
                "Error de recursos",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void crearGrillaEnemigos() {
        enemigos.clear();
        balasJugador.clear();
        balasEnemigas.clear();

        int totalGridWidth = COLS * SPRITE_PX + (COLS - 1) * GAP_X;
        int startX = (WIDTH - totalGridWidth) / 2;
        int startY = 60;

        for (int row = 0; row < ROWS; row++) {
            TipoSprite tipoFila;
            if (row == 0) {
                tipoFila = TipoSprite.EN_KAMIKASE;
            } else if (row == 1) {
                tipoFila = TipoSprite.EN_TIRADOR;
            } else {
                tipoFila = TipoSprite.EN_COMUN;
            }

            for (int col = 0; col < COLS; col++) {
                int x = startX + col * (SPRITE_PX + GAP_X);
                int y = startY + row * (SPRITE_PX + GAP_Y);
                enemigos.add(new EnemigoGrilla(tipoFila, x, y));
            }
        }
    }

    private void configurarTeclado() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int code = e.getKeyCode();
                if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_A) {
                    leftPressed = true;
                } else if (code == KeyEvent.VK_RIGHT || code == KeyEvent.VK_D) {
                    rightPressed = true;
                } else if (code == KeyEvent.VK_SPACE) {
                    shootPressed = true;
                } else if (code == KeyEvent.VK_R) {
                    crearGrillaEnemigos(); // Reinicia la prueba con R
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                int code = e.getKeyCode();
                if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_A) {
                    leftPressed = false;
                } else if (code == KeyEvent.VK_RIGHT || code == KeyEvent.VK_D) {
                    rightPressed = false;
                } else if (code == KeyEvent.VK_SPACE) {
                    shootPressed = false;
                }
            }
        });
    }

    private void actualizar() {
        long now = System.currentTimeMillis();

        // Movimiento suave del jugador
        if (leftPressed) {
            playerX -= playerSpeed;
        }
        if (rightPressed) {
            playerX += playerSpeed;
        }
        playerX = Math.max(12, Math.min(WIDTH - SPRITE_PX - 12, playerX));

        // Disparo del jugador con Espacio
        if (shootPressed && now - lastPlayerShootTime >= playerShootCooldownMs) {
            dispararJugador();
            lastPlayerShootTime = now;
        }

        // Animación continua del jugador (turbinas)
        if (now - lastPlayerAnimTime >= 140) {
            playerFrame = (playerFrame + 1) % 4;
            lastPlayerAnimTime = now;
        }

        // Animación de la grilla de enemigos
        if (now - lastGridAnimTime >= animIntervalMs) {
            gridFrame = (gridFrame + 1) % 4;
            lastGridAnimTime = now;
        }

        // Avance en zigzag de la formación
        if (now - lastMoveTime >= moveIntervalMs) {
            moverFormacionZigzag();
            lastMoveTime = now;
        }

        // Disparo de enemigos tiradores
        if (now - lastEnemyShootTime >= enemyShootIntervalMs) {
            dispararDesdeTirador();
            lastEnemyShootTime = now;
        }

        actualizarBalasJugador();
        actualizarBalasEnemigas();

        repaint();
    }

    private void dispararJugador() {
        int balaW = 5;
        int balaH = 14;
        int balaX = playerX + (SPRITE_PX / 2) - (balaW / 2);
        int balaY = playerY - balaH + 2;
        balasJugador.add(new Bala(balaX, balaY, balaW, balaH, -playerBulletSpeed));
    }

    private void dispararDesdeTirador() {
        List<EnemigoGrilla> tiradores = new ArrayList<>();
        for (EnemigoGrilla en : enemigos) {
            if (en.tipo == TipoSprite.EN_TIRADOR) {
                tiradores.add(en);
            }
        }

        if (tiradores.isEmpty()) {
            return;
        }

        int idx = (int) (Math.random() * tiradores.size());
        EnemigoGrilla tiradorElegido = tiradores.get(idx);

        int balaW = 6;
        int balaH = 14;
        int balaX = tiradorElegido.x + (SPRITE_PX / 2) - (balaW / 2);
        int balaY = tiradorElegido.y + SPRITE_PX - 4;
        balasEnemigas.add(new Bala(balaX, balaY, balaW, balaH, enemyBulletSpeed));
    }

    private void actualizarBalasJugador() {
        for (int i = balasJugador.size() - 1; i >= 0; i--) {
            Bala b = balasJugador.get(i);
            b.y += b.dy;

            if (b.y + b.height < 0) {
                balasJugador.remove(i);
                continue;
            }

            boolean impactó = false;
            Rectangle balaRect = b.getBounds();
            for (int j = enemigos.size() - 1; j >= 0; j--) {
                EnemigoGrilla en = enemigos.get(j);
                if (balaRect.intersects(en.getBounds())) {
                    enemigos.remove(j);
                    impactó = true;
                    break;
                }
            }

            if (impactó) {
                balasJugador.remove(i);
            }
        }
    }

    private void actualizarBalasEnemigas() {
        Rectangle playerRect = new Rectangle(playerX + 10, playerY + 8, SPRITE_PX - 20, SPRITE_PX - 14);

        for (int i = balasEnemigas.size() - 1; i >= 0; i--) {
            Bala b = balasEnemigas.get(i);
            b.y += b.dy;

            if (b.y > HEIGHT) {
                balasEnemigas.remove(i);
                continue;
            }

            if (b.getBounds().intersects(playerRect)) {
                balasEnemigas.remove(i);
                // Aquí luego puedes restar vida o consumir el escudo del jugador
            }
        }
    }

    private void moverFormacionZigzag() {
        boolean tocaBorde = false;

        for (EnemigoGrilla en : enemigos) {
            int siguienteX = en.x + gridDirection * stepX;
            if (siguienteX <= 12 || siguienteX + SPRITE_PX >= WIDTH - 12) {
                tocaBorde = true;
                break;
            }
        }

        if (tocaBorde) {
            gridDirection *= -1;
            for (EnemigoGrilla en : enemigos) {
                en.y += stepY;
            }
        } else {
            for (EnemigoGrilla en : enemigos) {
                en.x += gridDirection * stepX;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Dibujar formación de enemigos con cuadro sincronizado
        for (EnemigoGrilla en : enemigos) {
            AnimacionSprite sp = sprites.get(en.tipo);
            if (sp != null) {
                sp.setFrame(gridFrame);
                sp.draw(g, en.x, en.y, SCALE);
            }
        }

        // Dibujar balas del jugador (amarillo/cian brillante)
        g.setColor(new Color(255, 230, 80));
        for (Bala b : balasJugador) {
            g.fillRect(b.x, b.y, b.width, b.height);
        }

        // Dibujar balas de tiradores (azul eléctrico)
        g.setColor(new Color(80, 190, 255));
        for (Bala b : balasEnemigas) {
            g.fillRect(b.x, b.y, b.width, b.height);
        }

        // Dibujar jugador
        AnimacionSprite jugadorSp = sprites.get(TipoSprite.JUGADOR);
        if (jugadorSp != null) {
            jugadorSp.setFrame(playerFrame);
            jugadorSp.draw(g, playerX, playerY, SCALE);
        }

        // Guía rápida en pantalla
        g.setColor(new Color(180, 190, 210));
        g.setFont(new Font("SansSerif", Font.PLAIN, 12));
        g.drawString("Mover: Flechas / A-D   |   Disparar: Espacio   |   Reiniciar: R", 14, 22);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PruebaJuego - Jugador y Tiradores");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new PanelPruebaGrilla());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);
        });
    }
}