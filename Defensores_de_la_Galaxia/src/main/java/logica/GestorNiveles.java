package logica;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import contratos.EstrategiaMovimiento;
import juego.pruebajuego.TipoSprite;
import modelo.EntidadJuego;
import modelo.Jugador;
import modelo.Proyectil;
import modelo.ProyectilEnemigo;
import modelo.enemigos.Enemigo;
import modelo.enemigos.EnemigoBasico;
import modelo.enemigos.EnemigoTirador;

public class GestorNiveles {

    private int nivelActual;
    private int oleadaActual;
    private boolean modoPesadilla;
    private final Random random = new Random();

    public GestorNiveles() {
        nivelActual = 1;
        oleadaActual = 1;
        modoPesadilla = false;
    }
    /**
    * Calcula la posición inicial para centrar la formación de enemigos.
    *
    * @param columnas cantidad de columnas de la formación.
    * @return posición horizontal inicial.
    */
    private double calcularInicioFormacion(int columnas) {
        // Calcula el ancho total considerando la separación y el tamaño del enemigo.
        int anchoFormacion = (columnas - 1) * 80 + 64;
        return (EntidadJuego.getAnchoJuegoActual() - anchoFormacion) / 2.0;
    }
    public List<Enemigo> cargarNivel(Jugador jugador) {

    List<Enemigo> enemigos = new ArrayList<>();

        switch (nivelActual) {

            case 1:

    // Segunda oleada
    if (oleadaActual == 2) {

        for (int fila = 0; fila < 3; fila++) {

            for (int columna = 0; columna < 6; columna++) {

                // Dejar espacios vacíos
                if ((fila == 0 || fila == 2)
                        && (columna == 1 || columna == 4)) {
                    continue;
                }

                double x = calcularInicioFormacion(6) + columna * 80;
                double y = 40 + fila * 75 + (columna % 2) * 20;

                if (fila == 0) {

                    EnemigoTirador tirador =
                        new EnemigoTirador(x, y, 250);

                    tirador.setEstrategiaMovimiento(
                        EstrategiaMovimiento.horizontal()
                    );

                    tirador.setColumna(columna);
                    enemigos.add(tirador);

                } else {

                    EnemigoBasico basico =
                        new EnemigoBasico(x, y, 0.0010);

                    basico.setColumna(columna);
                    enemigos.add(basico);
                }
            }
        }

    } else {

        // Primera oleada
        for (int fila = 0; fila < 3; fila++) {

            for (int columna = 0; columna < 6; columna++) {

                double x = 150 + columna * 80;
                double y = 40 + fila * 75;

                if (fila == 0) {

                    EnemigoTirador tirador =
                        new EnemigoTirador(x, y, 300);

                    tirador.setEstrategiaMovimiento(
                        EstrategiaMovimiento.horizontal()
                    );

                    tirador.setColumna(columna);
                    enemigos.add(tirador);

                } else {

                    EnemigoBasico basico =
                        new EnemigoBasico(x, y, 0.0008);

                    basico.setColumna(columna);
                    enemigos.add(basico);
                }
            }
        }
    }

    break;

            case 2:

    // Segunda oleada
    if (oleadaActual == 2) {

        for (int fila = 0; fila < 3; fila++) {

            for (int columna = 0; columna < 8; columna++) {

                // Dejar espacios vacíos
                if ((fila == 0 || fila == 2)
                        && (columna == 1 || columna == 3 || columna == 6)) {
                    continue;
                }

                double x = calcularInicioFormacion(8) + columna * 80;
                double y = 40 + fila * 75 + (columna % 2) * 20;

                if (fila == 0) {

                    EnemigoTirador tirador =
                        new EnemigoTirador(x, y, 180);

                    tirador.setEstrategiaMovimiento(
                        EstrategiaMovimiento.horizontal()
                    );

                    tirador.setColumna(columna);
                    enemigos.add(tirador);

                } else {

                    EnemigoBasico basico =
                        new EnemigoBasico(x, y, 0.0015);

                    basico.setColumna(columna);
                    enemigos.add(basico);
                }
            }
        }

    } else {

        // Primera oleada
        for (int fila = 0; fila < 3; fila++) {

            for (int columna = 0; columna < 8; columna++) {

                double x = 50 + columna * 80;
                double y = 40 + fila * 75;

                if (fila == 0) {

                    EnemigoTirador tirador =
                        new EnemigoTirador(x, y, 220);

                    tirador.setEstrategiaMovimiento(
                        EstrategiaMovimiento.horizontal()
                    );

                    tirador.setColumna(columna);
                    enemigos.add(tirador);

                } else {

                    EnemigoBasico basico =
                        new EnemigoBasico(x, y, 0.0012);

                    basico.setColumna(columna);
                    enemigos.add(basico);
                }
            }
        }
    }

    break;

            case 3:

            enemigos.add(crearJefe());

            break;

        case 4:

            if (oleadaActual % 5 == 0) {
                enemigos.add(crearJefe());
            } else {
                enemigos.addAll(generarEnemigosPesadilla());
            }

                break;

            default:
                break;
        }
        return enemigos;
    }
    /**
    * Genera una formación de refuerzos según la fase del jefe.
    *
    * @param fase fase actual del jefe.
    * @return lista de enemigos generados.
    */
    public List<Enemigo> generarRefuerzosJefe(int fase) {

        List<Enemigo> enemigos = new ArrayList<>();

        int columnas = 6;

        // Genera 12 enemigos en la fase amarilla y 18 en la roja.
        int filas = fase == 2 ? 2 : 3;

        for (int fila = 0; fila < filas; fila++) {

            for (int columna = 0; columna < columnas; columna++) {

                double x = calcularInicioFormacion(columnas) + columna * 80;
                double y = 40 + fila * 75;

                // La primera fila contiene tiradores y las restantes enemigos básicos.
                if (fila == 0) {
                    EnemigoTirador tirador = new EnemigoTirador(x, y, fase == 2 ? 220 : 180);
                    tirador.setEstrategiaMovimiento(EstrategiaMovimiento.horizontal());
                    tirador.setColumna(columna);
                    enemigos.add(tirador);

                } else {
                    EnemigoBasico basico = new EnemigoBasico(x, y, fase == 2 ? 0.0012 : 0.0015);
                    basico.setColumna(columna);
                    enemigos.add(basico);
                }
            }
        }
        return enemigos;
    }
    /**
    * Determina si corresponde generar un jefe avanzado.
    *
    * @return true en el nivel 3 o cada diez oleadas del modo Pesadilla.
    */
    public boolean esJefeAvanzado() {
        return nivelActual == 3 || (modoPesadilla && oleadaActual % 10 == 0);
    }
    /**
    * Crea un jefe mediante una clase anónima, definiendo su resistencia,
    * movimiento, fases de combate y patrones de disparo.
    *
    * @return jefe generado según el nivel y la oleada.
    */
    private Enemigo crearJefe() {
        // Aumenta la resistencia según la oleada, con un máximo de 90 para el avanzado y 60 para el clásico.
        final int resistenciaMaxima = !modoPesadilla ? 45 : esJefeAvanzado() ? Math.min(45 + (oleadaActual / 10 - 1) * 5, 90) : Math.min(15 + (oleadaActual / 5) * 5, 60);

        // Clase anónima que define el comportamiento particular del jefe.
            return new Enemigo(
                (EntidadJuego.getAnchoJuegoActual() - 128) / 2.0,
                60, 128, 500,
                resistenciaMaxima, 2, TipoSprite.EN_JEFE) {
            private int contadorDisparo = 0;
            private int fase = 1;
            private int frecuenciaDisparo = 90;

            /**
            * Ajusta la velocidad y frecuencia de disparo según la resistencia restante.
            */
            private void actualizarFase() {

            // Las fases cambian al alcanzar aproximadamente el 66,7 % y 26,7 % de resistencia.
            if (getResistencia() > resistenciaMaxima * (10.0 / 15)) {
                fase = 1;
                setVelocidad(2);
                frecuenciaDisparo = 90;

            } else if (getResistencia() > resistenciaMaxima * (4.0 / 15)) {

                fase = 2;
                setVelocidad(3);
                frecuenciaDisparo = 60;

            } else {
                fase = 3;
                setVelocidad(4);
                frecuenciaDisparo = 35;
            }

            if (contadorDisparo > frecuenciaDisparo) {
                contadorDisparo = frecuenciaDisparo;
            }
        }
            /**
            * Actualiza la fase, movimiento y contador de disparo del jefe.
            */
            @Override
            public void actualizar() {

                actualizarFase();

                if (tocaBorde()) {
                    invertirDireccion();
                }
                moverYAnimar();
                if (contadorDisparo > 0) {
                    contadorDisparo--;
                }
            }

            /**
             * Dibuja el jefe y su barra de resistencia.
            *
            * @param g contexto gráfico.
            */
            @Override
            public void dibujar(Graphics2D g) {
                dibujarSprite(g, Color.RED);

                int x = (int) getX();
                int y = (int) getY() - 15;

                int anchoBarra = getAncho();
                int altoBarra = 8;

                // Calcula la proporción de resistencia restante.
                double porcentaje = (double) getResistencia() / resistenciaMaxima;

                // Fondo de la barra.
                g.setColor(Color.DARK_GRAY);
                g.fillRect(x, y, anchoBarra, altoBarra);
                // Color según la fase del jefe.
                if (getResistencia() > resistenciaMaxima * (10.0 / 15)) {
                    g.setColor(Color.GREEN);
                } else if (getResistencia() > resistenciaMaxima * (4.0 / 15)) {
                    g.setColor(Color.YELLOW);
                } else {
                    g.setColor(Color.RED);
                }
                // Representa gráficamente la resistencia restante.
                g.fillRect(x, y, (int) (anchoBarra * porcentaje), altoBarra);
                g.setColor(Color.WHITE);
                g.drawRect(x, y, anchoBarra, altoBarra);
            }
            /**
            * Genera proyectiles según la fase de combate del jefe.
            *
            * @return lista de proyectiles generados.
            */
            @Override
            public List<Proyectil> disparar() {

                List<Proyectil> disparos = new ArrayList<>();

                if (contadorDisparo == 0) {
                    double x = getX() + getAncho() / 2 - 3;
                    double y = getY() + getAlto();
                    // Fase 1: disparo individual.
                    if (fase == 1) {
                        disparos.add(new ProyectilEnemigo(x, y, 7));
                    // Fase 2: disparo doble.
                    } else if (fase == 2) {
                        disparos.add(new ProyectilEnemigo(x - 30, y, 8));
                        disparos.add(new ProyectilEnemigo(x + 30, y, 8));
                    // Fase 3: disparo triple.
                    } else {
                        disparos.add(new ProyectilEnemigo(x - 40, y, 9));
                        disparos.add(new ProyectilEnemigo(x, y, 9));
                        disparos.add(new ProyectilEnemigo(x + 40, y, 9));
                    }
                    contadorDisparo = frecuenciaDisparo;
                }
                return disparos;
            }
        };
    }
    private List<Enemigo> generarEnemigosPesadilla() {

        List<Enemigo> enemigos = new ArrayList<>();

        for (int fila = 0; fila < 3; fila++) {

            for (int columna = 0; columna < 8; columna++) {

                // Probabilidad de dejar un espacio vacío
                if (random.nextDouble() < 0.25) {
                    continue;
                }
                double x = 50 + columna * 80;
                double y = 40 + fila * 75;
                if (random.nextBoolean()) {
                    EnemigoBasico basico =
                        new EnemigoBasico(x, y, 0.0015);

                    basico.setColumna(columna);
                    enemigos.add(basico);
                } else {
                    EnemigoTirador tirador =
                        new EnemigoTirador(x, y, 180);
                    tirador.setEstrategiaMovimiento(
                        EstrategiaMovimiento.horizontal()
                    );

                    tirador.setColumna(columna);
                    enemigos.add(tirador);
                }
            }
        }

        // Evitar una oleada completamente vacía
        if (enemigos.isEmpty()) {
            EnemigoBasico basico =
                new EnemigoBasico(370, 40, 0.0015);

            basico.setColumna(4);
            enemigos.add(basico);
        }
        return enemigos;
    }
    public int getNivelActual() {
        return nivelActual;
    }
    public int getOleadaActual() {
        return oleadaActual;
    }
    public boolean isModoPesadilla() {
        return modoPesadilla;
    }
    public boolean hayMasOleadas() {
        if (modoPesadilla) {
            return true;
        }
        return nivelActual < 3 && oleadaActual < 2;
    }
    public void siguienteOleada() {
        if (hayMasOleadas()) {
            oleadaActual++;
        }
    }
    public void activarModoPesadilla() {
        modoPesadilla = true;
        nivelActual = 4;
        oleadaActual = 1;
    }
    public boolean hayMasNiveles() {
        return nivelActual < 3;
    }
    public void setNivelActual(int nivel) {

        if (nivel >= 1 && nivel <= 3) {
        this.nivelActual = nivel;
        oleadaActual = 1;
        }
    }

    public void siguienteNivel() {
        if (hayMasNiveles()) {
            nivelActual++;
            oleadaActual = 1;
        }
    }

    public void reiniciarNiveles() {
        nivelActual = 1;
        oleadaActual = 1;
    }
}
