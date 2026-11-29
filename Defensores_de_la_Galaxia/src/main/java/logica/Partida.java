package logica;

import java.util.ArrayList;
import java.util.List;

import juego.audio.GestorAudios;
import modelo.Barrera;
import modelo.Jugador;
import modelo.PowerUp;
import modelo.Proyectil;
import modelo.enemigos.Enemigo;
import modelo.enemigos.EnemigoBasico;
import modelo.enemigos.EnemigoKamikaze;
import modelo.enemigos.EnemigoTirador;
        
public class Partida {
    private GestorAudios gestorAudios;
    private List<Barrera> barreras;
    private List<PowerUp> powerUps;
    private Jugador jugador;
    private List<Enemigo> enemigos;
    private List<Proyectil> proyectiles;
    private GestorNiveles gestorNiveles;
    private int cantidadInicialEnemigos;
    private int puntuacion;
    private int cantidadColumnas;
    private boolean derrotaPorInvasion = false;
    private boolean[] columnasUtilizadas;
    private boolean partidaTerminada;
    

    public Partida() {
        barreras = new ArrayList<>();
        powerUps = new ArrayList<>();
        jugador = new Jugador(368, 440);
        enemigos = new ArrayList<>();
        proyectiles = new ArrayList<>();
        gestorNiveles = new GestorNiveles();

        puntuacion = 0;
        partidaTerminada = false;
    }
    public Partida(GestorAudios gestorAudios) {
    this();
    this.gestorAudios = gestorAudios;
    }
    public void iniciarPartida() {
        cargarNivel();
    }
    public void iniciarPartida(int nivel) {
        gestorNiveles.setNivelActual(nivel);
        cargarNivel();
    }

    private void cargarNivel() {

        enemigos = gestorNiveles.cargarNivel(jugador);
        cantidadInicialEnemigos = enemigos.size();

        if (getNivelActual() == 1) {
            cantidadColumnas = 6;
        } else if (getNivelActual() == 2) {
            cantidadColumnas = 8;
        } else {
            cantidadColumnas = 0;
        }

        columnasUtilizadas = new boolean[cantidadColumnas];

        proyectiles.clear();
        barreras.clear();
        powerUps.clear();
    }
    public void siguienteNivel() {
        if (gestorNiveles.hayMasNiveles()) {
            gestorNiveles.siguienteNivel();
            cargarNivel();
        } else {
            partidaTerminada = true;
        }
    }
    private void actualizarVelocidadEnemigos() {

        double progreso = calcularProgresoFormacion();

        double velocidadBase = 1.0;

        if (getNivelActual() == 2) {
            velocidadBase = 1.3;
        }

        double velocidad = velocidadBase * (1 + progreso * 0.5);

        for (Enemigo enemigo : enemigos) {
            if (enemigo.isActiva() && enemigo.isEnFormacion()) {
                enemigo.setVelocidad(velocidad);
            }
        }
    }
    private void actualizarDisparosEnemigos() {

        double progreso = 1.0 -
            (double) enemigos.size() / cantidadInicialEnemigos;

        double probabilidadBase = 0.0008;
        int frecuenciaBase = 300;

        if (getNivelActual() == 2) {
            probabilidadBase = 0.0012;
            frecuenciaBase = 220;
        }

        for (Enemigo enemigo : enemigos) {

            if (enemigo instanceof EnemigoBasico basico) {

                basico.setProbabilidadDisparo(
                    probabilidadBase * (1 + progreso)
            );

            } else if (enemigo instanceof EnemigoTirador tirador) {

                tirador.setFrecuenciaDisparo(
                    (int) (frecuenciaBase / (1 + progreso))
                );
            }
        }
    }
    private void moverFormacion() {

        boolean tocaBorde = false;

        for (Enemigo enemigo : enemigos) {

            if (enemigo.isActiva() && enemigo.isEnFormacion()
                    && enemigo.tocaBorde()) {

                tocaBorde = true;
                break;
            }
        }

        if (tocaBorde) {

            for (Enemigo enemigo : enemigos) {

                if (enemigo.isActiva() && enemigo.isEnFormacion()) {

                    enemigo.invertirDireccion();
                    enemigo.bajar(15);
                }
            }
        }
    }
    private void generarKamikaze(int columna) {

        double x = (getNivelActual() == 1 ? 150 : 50)
                + columna * 80;

        double y = 40;
        double limiteDescenso = 0;

        boolean referenciaEncontrada = false;

        for (Enemigo enemigo : enemigos) {

            if (enemigo.isActiva() && enemigo.getColumna() >= 0) {

                if (!referenciaEncontrada) {

                    x = enemigo.getX()
                        + (columna - enemigo.getColumna()) * 80;

                    referenciaEncontrada = true;
                }

                limiteDescenso = Math.max(
                    limiteDescenso,
                    enemigo.getY() + enemigo.getAlto()
                );
            }
        }

        EnemigoKamikaze kamikaze =
            new EnemigoKamikaze(x, y, jugador);

        kamikaze.setColumnaAtaque(columna);
        kamikaze.iniciarDescenso(limiteDescenso + 15);

        enemigos.add(kamikaze);
    }
    private void sincronizarKamikazes() {

        Enemigo referencia = null;
        double limiteDescenso = 0;

        for (Enemigo enemigo : enemigos) {

            if (enemigo.isActiva() && enemigo.getColumna() >= 0) {

                if (referencia == null) {
                    referencia = enemigo;
                }

                limiteDescenso = Math.max(
                    limiteDescenso,
                    enemigo.getY() + enemigo.getAlto()
                );
            }
        }

        for (Enemigo enemigo : enemigos) {

            if (enemigo instanceof EnemigoKamikaze kamikaze
                    && kamikaze.isActiva()
                    && kamikaze.isDescendiendo()) {

                if (referencia != null) {

                    double x = referencia.getX()
                        + (kamikaze.getColumnaAtaque()
                        - referencia.getColumna()) * 80;

                    kamikaze.setX(x);
                }

                kamikaze.setLimiteDescenso(limiteDescenso + 15);
            }
        }
    }

    public void actualizar() {

        if (partidaTerminada) {
            return;
        }

        // Actualizar al jugador
        boolean escudoAnterior = jugador.isEscudoActivo();

        jugador.actualizar();

        if (escudoAnterior && !jugador.isEscudoActivo()) {
            if (gestorAudios != null) {
                gestorAudios.reproducirEfecto("EscudoDesactivado.wav");
            }
        }
        // Controlar movimiento de la formacion
        if (getNivelActual() == 1 || getNivelActual() == 2) {
                actualizarVelocidadEnemigos();
                actualizarDisparosEnemigos();
                moverFormacion();
                 // Detectar invasion
                detectarInvasion();

                if (partidaTerminada) {
                    return;
                }
        }

        // Actualizar enemigos normales
        for (Enemigo enemigo : enemigos) {

            if (!(enemigo instanceof EnemigoKamikaze)) {
                enemigo.actualizar();
            }
        }

        // Sincronizar kamikazes
        sincronizarKamikazes();

        // Actualizar kamikazes
        for (Enemigo enemigo : enemigos) {

            if (enemigo instanceof EnemigoKamikaze) {
                enemigo.actualizar();
            }
        }

        // Disparos de enemigos
        dispararEnemigos();

        // Actualizar proyectiles
        for (Proyectil proyectil : proyectiles) {
                proyectil.actualizar();
        }
        
        for (Barrera barrera : barreras) {
            barrera.actualizar();
        }
        for (PowerUp powerUp : powerUps) {
            powerUp.actualizar();
        }
        int vidasAnteriores = jugador.getVidas();

        // Detectar colisiones
        detectarColisiones();

        // Detectar contacto entre jugador y enemigos
        detectarColisionJugadorEnemigos();

        if (vidasAnteriores > 1 && jugador.getVidas() == 1) {
            if (gestorAudios != null) {
                gestorAudios.reproducirEfecto("SaludBaja.wav");
            }
        }
        // Eliminar enemigos destruidos
        enemigos.removeIf(enemigo -> !enemigo.isActiva());

        // Detectar columnas vacias
        if (getNivelActual() == 2) {
                detectarColumnasVacias();
        }

        // Eliminar proyectiles inactivos
        proyectiles.removeIf(proyectil -> !proyectil.isActiva());
        barreras.removeIf(barrera -> !barrera.isActiva());
        powerUps.removeIf(powerUp -> !powerUp.isActiva());

        // Comprobar si el jugador perdió todas sus vidas
        if (jugador.sinVidas()) {
                partidaTerminada = true;
        }
    }
    private double calcularProgresoFormacion() {

        int restantes = 0;

        for (Enemigo enemigo : enemigos) {

            if (enemigo.isActiva() && enemigo.getColumna() >= 0) {
                restantes++;
            }
        }

        return 1.0 - (double) restantes / cantidadInicialEnemigos;
    }

    public void dispararJugador() {

        if (partidaTerminada) {
            return;
        }

        proyectiles.addAll(jugador.disparar());
    }

    private void dispararEnemigos() {

        for (Enemigo enemigo : enemigos) {
            if (enemigo.isActiva()) {
                proyectiles.addAll(enemigo.disparar());
            }
        }
    }

    private void detectarColisiones() {

        // 1. Colisión del jugador con los Power-Ups que caen
        for (PowerUp powerUp : powerUps) {
            if (powerUp.isActiva()
                    && powerUp.getLimites().intersects(jugador.getLimites())) {
            boolean escudoAnterior = jugador.isEscudoActivo();
            powerUp.alColisionar(jugador);

            if (gestorAudios != null) {
                gestorAudios.reproducirEfecto("PowerUpTomado.wav");
            }
            if (!escudoAnterior && jugador.isEscudoActivo()) {
                gestorAudios.reproducirEfecto("EscudoActivado.wav");
            }
        }
    }

        // 2. Colisiones de proyectiles
        for (Proyectil proyectil : proyectiles) {

            if (!proyectil.isActiva()) {
                continue;
            }

            // Proyectil del jugador: busca enemigos
            if (proyectil.getDireccion() == Proyectil.ARRIBA) {

                for (Enemigo enemigo : enemigos) {

                    if (enemigo.isActiva()
                            && proyectil.getLimites().intersects(enemigo.getLimites())) {

                        enemigo.recibirDanio(proyectil.getDanio());
                        proyectil.destruir();

                        // Sumar puntos y posible caída de Power-Up si el enemigo fue eliminado
                        if (!enemigo.isActiva()) {
                            puntuacion += enemigo.getPuntos();
                            if (Math.random() < 0.20) {
                                powerUps.add(PowerUp.crearAleatorio(enemigo.getX(), enemigo.getY(), this));
                            }
                        }

                        break;
                    }
                }
            }

            // Proyectil enemigo: primero choca contra barreras, luego contra el jugador
            else if (proyectil.getDireccion() == Proyectil.ABAJO) {

                for (Barrera barrera : barreras) {
                    if (barrera.isActiva()
                        && proyectil.getLimites().intersects(barrera.getLimites())) {

                    barrera.alColisionar(proyectil);

                        if (!barrera.isActiva() && gestorAudios != null) {
                            gestorAudios.reproducirEfecto("RoturaBarrera.wav");
                        }

                    break;
                }
            }

                if (proyectil.isActiva()
                        && proyectil.getLimites().intersects(jugador.getLimites())) {
                    jugador.alColisionar(proyectil);
                    proyectil.destruir();
                }
            }
        }
    }

    private void detectarColisionJugadorEnemigos() {

        for (Enemigo enemigo : enemigos) {

            if (enemigo.isActiva()
                    && enemigo.getLimites().intersects(jugador.getLimites())) {

                jugador.alColisionar(enemigo);

                enemigo.destruir();
            }
        }
    }
    private void detectarColumnasVacias() {

        List<Integer> columnasVacias = new ArrayList<>();

        for (int columna = 0; columna < cantidadColumnas; columna++) {

            if (columnasUtilizadas[columna]) {
                continue;
            }

            boolean vacia = true;

            for (Enemigo enemigo : enemigos) {

                if (enemigo.isActiva()
                        && enemigo.getColumna() == columna) {

                    vacia = false;
                    break;
                }
            }

            if (vacia) {
                columnasVacias.add(columna);
            }
        }

        if (columnasVacias.size() >= 2) {

            int columna1 = columnasVacias.get(0);
            int columna2 = columnasVacias.get(1);

            columnasUtilizadas[columna1] = true;
            columnasUtilizadas[columna2] = true;

            generarKamikaze(columna1);
            generarKamikaze(columna2);

            System.out.println("Columnas destruidas: "+ columna1 + " y " + columna2);
        }
    }
    private void detectarInvasion() {

        for (Enemigo enemigo : enemigos) {

            if (enemigo.isActiva()&& enemigo.getColumna() >= 0
                && enemigo.getY() + enemigo.getAlto() >= 440) {

                derrotaPorInvasion = true;
                partidaTerminada = true;
                break;
            }
        }
    }

    public Jugador getJugador() {
        return jugador;
    }

    public List<Enemigo> getEnemigos() {
        return enemigos;
    }

    public List<Proyectil> getProyectiles() {
        return proyectiles;
    }
    public int getPuntuacion() {
        return puntuacion;
    }
    public int getNivelActual() {
        return gestorNiveles.getNivelActual();
    }
    public boolean isDerrotaPorInvasion() {
        return derrotaPorInvasion;
    }
    public boolean isPartidaTerminada() {
        return partidaTerminada;
    }
    public boolean isNivelCompletado() {
        return enemigos.isEmpty()
                && !jugador.sinVidas()
                && !derrotaPorInvasion;
    }
    public void agregarBarreras(Barrera barreraIzquierda, Barrera barreraDerecha) {
        barreras.clear();
        barreras.add(barreraIzquierda);
        barreras.add(barreraDerecha);
    }

    public List<Barrera> getBarreras() {
        return barreras;
    }

    public List<PowerUp> getPowerUps() {
        return powerUps;
    }
}
