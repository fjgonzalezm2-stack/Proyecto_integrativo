package modelo;

import contratos.Colisionable;
import contratos.EfectoPowerUp;
import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;
import logica.Partida;

public class PowerUp extends EntidadJuego {

public enum Tipo {
        VIDA,
        ESCUDO,
        BARRERA,
        DISPARO_DOBLE,
        EMPUJE,
        VELOCIDAD
    }

    private static final int TAMANO_PIXEL = 2; // 12 * 2 = 24x24 px
    private static final double VELOCIDAD_CAIDA = 2.2;
    private static final Random RANDOM = new Random();

    private final Tipo tipo;
    private final EfectoPowerUp efecto;
    private final Partida partida;
    private int tickAnimacion = 0;

    // Iconos pixel-art 12x12 (0 = transparente, 1 = borde blanco, 2 = color principal, 3 = brillo)
    private static final int[][] ICONO_VIDA = {
        {0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 0, 0},
        {0, 1, 2, 2, 1, 0, 0, 1, 2, 2, 1, 0},
        {1, 2, 3, 2, 2, 1, 1, 2, 2, 2, 2, 1},
        {1, 2, 3, 2, 2, 2, 2, 2, 2, 2, 2, 1},
        {1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1},
        {0, 1, 2, 2, 2, 2, 2, 2, 2, 2, 1, 0},
        {0, 0, 1, 2, 2, 2, 2, 2, 2, 1, 0, 0},
        {0, 0, 0, 1, 2, 2, 2, 2, 1, 0, 0, 0},
        {0, 0, 0, 0, 1, 2, 2, 1, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
    };

    private static final int[][] ICONO_ESCUDO = {
        {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0},
        {1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1},
        {1, 2, 3, 3, 2, 2, 2, 2, 2, 2, 2, 1},
        {1, 2, 3, 2, 2, 2, 2, 2, 2, 2, 2, 1},
        {1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1},
        {1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1},
        {0, 1, 2, 2, 2, 2, 2, 2, 2, 2, 1, 0},
        {0, 1, 2, 2, 2, 2, 2, 2, 2, 2, 1, 0},
        {0, 0, 1, 2, 2, 2, 2, 2, 2, 1, 0, 0},
        {0, 0, 0, 1, 2, 2, 2, 2, 1, 0, 0, 0},
        {0, 0, 0, 0, 1, 2, 2, 1, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0}
    };

    private static final int[][] ICONO_BARRERA = {
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0},
        {0, 1, 3, 3, 3, 3, 3, 3, 3, 3, 1, 0},
        {1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1},
        {1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1},
        {1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1},
        {1, 2, 2, 2, 1, 1, 1, 1, 2, 2, 2, 1},
        {1, 2, 2, 1, 0, 0, 0, 0, 1, 2, 2, 1},
        {1, 2, 2, 1, 0, 0, 0, 0, 1, 2, 2, 1},
        {0, 1, 1, 0, 0, 0, 0, 0, 0, 1, 1, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
    };
    
    private static final int[][] ICONO_DISPARO_DOBLE = {
        {0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 0, 0},
        {0, 1, 3, 3, 1, 0, 0, 1, 3, 3, 1, 0},
        {1, 3, 2, 2, 3, 1, 1, 3, 2, 2, 3, 1},
        {1, 2, 2, 2, 2, 1, 1, 2, 2, 2, 2, 1},
        {1, 2, 2, 2, 2, 1, 1, 2, 2, 2, 2, 1},
        {1, 2, 2, 2, 2, 1, 1, 2, 2, 2, 2, 1},
        {1, 2, 2, 2, 2, 1, 1, 2, 2, 2, 2, 1},
        {1, 2, 2, 2, 2, 1, 1, 2, 2, 2, 2, 1},
        {1, 2, 2, 2, 2, 1, 1, 2, 2, 2, 2, 1},
        {0, 1, 2, 2, 1, 0, 0, 1, 2, 2, 1, 0},
        {0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
    };
    
    private static final int[][] ICONO_EMPUJE = {
        {0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 1, 3, 3, 1, 0, 0, 0, 0},
        {0, 0, 0, 1, 3, 2, 2, 3, 1, 0, 0, 0},
        {0, 0, 1, 2, 2, 2, 2, 2, 2, 1, 0, 0},
        {0, 1, 2, 2, 1, 2, 2, 1, 2, 2, 1, 0},
        {1, 2, 2, 1, 0, 1, 1, 0, 1, 2, 2, 1},
        {0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0},
        {0, 0, 0, 1, 1, 3, 3, 1, 1, 0, 0, 0},
        {0, 0, 1, 2, 2, 2, 2, 2, 2, 1, 0, 0},
        {0, 1, 2, 2, 1, 1, 1, 1, 2, 2, 1, 0},
        {0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
    };

    private static final int[][] ICONO_VELOCIDAD = {
        {0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0},
        {0, 0, 0, 0, 1, 3, 3, 2, 1, 0, 0, 0},
        {0, 0, 0, 1, 3, 2, 2, 1, 0, 0, 0, 0},
        {0, 0, 1, 3, 2, 2, 1, 0, 0, 0, 0, 0},
        {0, 1, 2, 2, 2, 2, 1, 1, 1, 1, 0, 0},
        {0, 1, 1, 1, 1, 2, 2, 2, 2, 1, 0, 0},
        {0, 0, 0, 0, 1, 2, 2, 2, 1, 0, 0, 0},
        {0, 0, 0, 1, 2, 2, 2, 1, 0, 0, 0, 0},
        {0, 0, 1, 2, 2, 1, 1, 0, 0, 0, 0, 0},
        {0, 0, 1, 2, 1, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
    };

    public PowerUp(double x, double y, Tipo tipo, EfectoPowerUp efecto, Partida partida) {
        super(x, y, 12 * TAMANO_PIXEL, 12 * TAMANO_PIXEL);
        this.tipo = tipo;
        this.efecto = efecto;
        this.partida = partida;
    }

    public static PowerUp crearAleatorio(double x, double y, Partida partida) {
        Tipo[] tipos = Tipo.values();
        Tipo elegido = tipos[RANDOM.nextInt(tipos.length)];
        switch (elegido) {
            case VIDA:
                return new PowerUp(x, y, Tipo.VIDA, new EfectoVida(), partida);
            case ESCUDO:
                return new PowerUp(x, y, Tipo.ESCUDO, new EfectoEscudo(), partida);
            case BARRERA:
                return new PowerUp(x, y, Tipo.BARRERA, new EfectoBarrera(), partida);
            case DISPARO_DOBLE:
                return new PowerUp(x, y, Tipo.DISPARO_DOBLE, new EfectoDisparoDoble(), partida);
            case EMPUJE:
                return new PowerUp(x, y, Tipo.EMPUJE, new EfectoEmpuje(), partida);
            case VELOCIDAD:
            default:
                return new PowerUp(x, y, Tipo.VELOCIDAD, new EfectoVelocidad(), partida);
        }
    }

    @Override
    public void actualizar() {
        setY(getY() + VELOCIDAD_CAIDA);
        tickAnimacion++;

        if (getY() > ALTO_JUEGO) {
            destruir();
        }
    }

    @Override
    public void dibujar(Graphics2D g) {
        if (!isActiva()) return;

        int[][] matriz;
        Color colorPrincipal;
        Color colorBrillo;

        // Dentro de dibujar(Graphics2D g):
        switch (tipo) {
            case VIDA:
                matriz = ICONO_VIDA;
                colorPrincipal = new Color(230, 30, 60);
                colorBrillo = new Color(255, 140, 160);
                break;
            case ESCUDO:
                matriz = ICONO_ESCUDO;
                colorPrincipal = new Color(0, 190, 255);
                colorBrillo = new Color(180, 245, 255);
                break;
            case BARRERA:
                matriz = ICONO_BARRERA;
                colorPrincipal = new Color(50, 220, 50);
                colorBrillo = new Color(170, 255, 170);
                break;
            case DISPARO_DOBLE:
                matriz = ICONO_DISPARO_DOBLE;
                colorPrincipal = new Color(255, 190, 0);
                colorBrillo = new Color(255, 245, 160);
                break;
            case EMPUJE:
                matriz = ICONO_EMPUJE;
                colorPrincipal = new Color(200, 50, 255);
                colorBrillo = new Color(240, 170, 255);
                break;
            case VELOCIDAD:
            default:
                matriz = ICONO_VELOCIDAD;
                colorPrincipal = new Color(255, 110, 0);
                colorBrillo = new Color(255, 220, 130);
                break;
        }

        // Parpadeo sutil del borde blanco cada 15 frames
        Color colorBorde = (tickAnimacion / 15) % 2 == 0 ? Color.WHITE : new Color(200, 200, 200);

        int baseX = (int) getX();
        int baseY = (int) getY();

        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                int pixel = matriz[fila][col];
                if (pixel == 0) continue;

                if (pixel == 1) g.setColor(colorBorde);
                else if (pixel == 2) g.setColor(colorPrincipal);
                else g.setColor(colorBrillo);

                g.fillRect(
                    baseX + col * TAMANO_PIXEL,
                    baseY + fila * TAMANO_PIXEL,
                    TAMANO_PIXEL,
                    TAMANO_PIXEL
                );
            }
        }
    }

    @Override
    public void alColisionar(Colisionable otro) {
        if (!isActiva()) return;

        if (otro instanceof Jugador) {
            efecto.aplicar((Jugador) otro, partida);
            destruir();
        }
    }

    public Tipo getTipo() {
        return tipo;
    }
}