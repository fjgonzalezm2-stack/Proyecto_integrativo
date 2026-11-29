package logica;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import juego.audio.GestorAudios;
import modelo.Barrera;
import modelo.EntidadJuego;
import modelo.Jugador;
import modelo.PowerUp;
import modelo.Proyectil;
import modelo.enemigos.Enemigo;
import modelo.enemigos.EnemigoBasico;
import modelo.enemigos.EnemigoKamikaze;
import modelo.enemigos.EnemigoTirador;
        
public class Partida {
    private GestorAudios gestorAudios;
    private Jugador jugador;
    private final List<EntidadJuego> entidades;
    private GestorNiveles gestorNiveles;
    private int cantidadInicialEnemigos;
    private int puntuacion;
    private int cantidadColumnas;
    private boolean derrotaPorInvasion = false;
    private boolean[] columnasUtilizadas;
    private boolean partidaTerminada;
    private enum EstadoJefe {
        COMBATE,
        RETIRADA,
        REFUERZOS,
        REGRESO
    }
    private Enemigo jefeFinal;
    private EstadoJefe estadoJefe = EstadoJefe.COMBATE;
    private boolean refuerzosAmarillos;
    private boolean refuerzosRojos;
    private int faseRefuerzos;
    private int resistenciaMaximaJefe;   
    public Partida() {
        jugador = new Jugador(
            (EntidadJuego.getAnchoJuegoActual() - 64) / 2.0,440
        );
        gestorNiveles = new GestorNiveles();
        entidades = new ArrayList<>();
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
    public void iniciarPesadilla() {
        gestorNiveles.activarModoPesadilla();
        cargarNivel();
    }

    public boolean isModoPesadilla() {
        return gestorNiveles.isModoPesadilla();
    }
    private void configurarJefe() {
        jefeFinal = null;
        estadoJefe = EstadoJefe.COMBATE;
        refuerzosAmarillos = false;
        refuerzosRojos = false;
        faseRefuerzos = 0;
        resistenciaMaximaJefe = 0;

        if (gestorNiveles.esJefeAvanzado() && !getEnemigos().isEmpty()) {
            jefeFinal = getEnemigos().get(0);
            resistenciaMaximaJefe = jefeFinal.getResistencia();
        }
    }
    private void cargarNivel() {
        entidades.clear();
        agregarEntidad(jugador);

        entidades.addAll(gestorNiveles.cargarNivel(jugador));

        cantidadInicialEnemigos = getEnemigos().size();

        configurarJefe();

        if (getNivelActual() == 1) {
            cantidadColumnas = 6;
        } else if (getNivelActual() == 2 || isModoPesadilla()) {
            cantidadColumnas = 8;
        } else {
            cantidadColumnas = 0;
        }

        columnasUtilizadas = new boolean[cantidadColumnas];
        configurarColumnas();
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

        if (getNivelActual() == 1 && getOleadaActual() == 2) {
            velocidadBase = 1.2;
        }

        if (getNivelActual() == 2) {
            velocidadBase = 1.3;

            if (getOleadaActual() == 2) {
                velocidadBase = 1.5;
            }
        }

        if (isModoPesadilla()) {
            velocidadBase = Math.min(
                1.5 + (getOleadaActual() - 1) * 0.1, 4.0
            );
        }
        if (estadoJefe == EstadoJefe.REFUERZOS) {
            velocidadBase = faseRefuerzos == 2 ? 1.5 : 1.8;
        }
        
        double velocidad = velocidadBase * (1 + progreso * 0.5);

        for (Enemigo enemigo : getEnemigos()) {
            if (enemigo.isActiva() && enemigo.isEnFormacion()) {
                enemigo.setVelocidad(velocidad);
            }
        }
    }
    private void actualizarDisparosEnemigos() {

        double progreso = calcularProgresoFormacion();
        double probabilidadBase = 0.0008;
        int frecuenciaBase = 300;

        if (getNivelActual() == 1 && getOleadaActual() == 2) {
            probabilidadBase = 0.0010;
            frecuenciaBase = 250;
        }

            if (getNivelActual() == 2) {
                probabilidadBase = 0.0012;
                frecuenciaBase = 220;

            if (getOleadaActual() == 2) {
                probabilidadBase = 0.0015;
                frecuenciaBase = 180;
            }
        }

        // Dificultad exclusiva de Pesadilla
        if (isModoPesadilla()) {

            probabilidadBase = Math.min(
                0.0015 + (getOleadaActual() - 1) * 0.0002,
                0.006
            );

            frecuenciaBase = Math.max(
                180 - (getOleadaActual() - 1) * 5,
                45
            );
        }
        if (estadoJefe == EstadoJefe.REFUERZOS) {
            probabilidadBase = faseRefuerzos == 2 ? 0.0012 : 0.0015;
            frecuenciaBase = faseRefuerzos == 2 ? 220 : 180;
        }

        for (Enemigo enemigo : getEnemigos()) {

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

        for (Enemigo enemigo : getEnemigos()) {

            if (enemigo.isActiva() && enemigo.isEnFormacion()
                    && enemigo.tocaBorde()) {

                tocaBorde = true;
                break;
            }
        }

        if (tocaBorde) {

            for (Enemigo enemigo : getEnemigos()){

                if (enemigo.isActiva() && enemigo.isEnFormacion()) {

                    enemigo.invertirDireccion();
                    enemigo.bajar(15);
                }
            }
        }
    }
    public void empujarEnemigosInicio() {
        double minY = Double.MAX_VALUE;

        for (Enemigo enemigo : getEnemigos()) {
            if (enemigo.isActiva() && enemigo.isEnFormacion()) {
                minY = Math.min(minY, enemigo.getY());
            }
        }

        if (minY != Double.MAX_VALUE && minY > 40) {
            double retroceso = minY - 40;

            for (Enemigo enemigo : getEnemigos()) {
                if (enemigo.isActiva() && enemigo.isEnFormacion()) {
                    enemigo.setY(enemigo.getY() - retroceso);
                }
            }
        }
    }
    private void generarKamikaze(int columna) {
        int columnas = cantidadColumnas;

        int anchoFormacion = (columnas - 1) * 80 + 64;

        double x = (EntidadJuego.getAnchoJuegoActual() - anchoFormacion)
            / 2.0 + columna * 80;

        double y = 40;
        double limiteDescenso = 0;

        boolean referenciaEncontrada = false;

        for (Enemigo enemigo : getEnemigos()) {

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
        kamikaze.setColumnaAtaque(columna);
        kamikaze.iniciarDescenso(limiteDescenso + 15);
        agregarEntidad(kamikaze);
    }
    private void sincronizarKamikazes() {

        Enemigo referencia = null;
        double limiteDescenso = 0;

        for (Enemigo enemigo : getEnemigos()) {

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

        for (Enemigo enemigo : getEnemigos()) {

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
    private boolean jefeEnTransicion(EntidadJuego entidad) {
        return entidad == jefeFinal && estadoJefe != EstadoJefe.COMBATE;
    }
    private void actualizarEstadoJefe() {

        if (jefeFinal == null || !jefeFinal.isActiva()) {
        return;
        }

        switch (estadoJefe) {

        case COMBATE:

            if (jefeFinal.getResistencia() <= resistenciaMaximaJefe * (10.0 / 15) && !refuerzosAmarillos) {

                refuerzosAmarillos = true;
                faseRefuerzos = 2;
                estadoJefe = EstadoJefe.RETIRADA;

            } else if (jefeFinal.getResistencia() <= resistenciaMaximaJefe * (4.0 / 15) && !refuerzosRojos) {

                refuerzosRojos = true;
                faseRefuerzos = 3;
                estadoJefe = EstadoJefe.RETIRADA;
            }

            break;

        case RETIRADA:

            jefeFinal.setY(jefeFinal.getY() - 2);

            if (jefeFinal.getY() <= -jefeFinal.getAlto()) {

                entidades.remove(jefeFinal);
                entidades.removeAll(getProyectiles());

                List<Enemigo> refuerzos = gestorNiveles.generarRefuerzosJefe(faseRefuerzos);

                entidades.addAll(refuerzos);

                cantidadInicialEnemigos = refuerzos.size();
                cantidadColumnas = 6;
                columnasUtilizadas = new boolean[cantidadColumnas];
                estadoJefe = EstadoJefe.REFUERZOS;
            }

            break;

        case REFUERZOS:

            if (getEnemigos().isEmpty()) {

                entidades.removeAll(getProyectiles());

                jefeFinal.setX((EntidadJuego.getAnchoJuegoActual() - jefeFinal.getAncho()) / 2.0);
                jefeFinal.setY(-jefeFinal.getAlto());

                agregarEntidad(jefeFinal);

                estadoJefe = EstadoJefe.REGRESO;
            }

            break;

        case REGRESO:

            jefeFinal.setY(Math.min(60, jefeFinal.getY() + 2));

            if (jefeFinal.getY() >= 60) {
                estadoJefe = EstadoJefe.COMBATE;
            }

            break;
        }
    }
    public void actualizar() {

        if (partidaTerminada) {
            return;
        }

        boolean escudoAnterior = jugador.isEscudoActivo();

        // Controlar movimiento de la formación
        if (getNivelActual() == 1 || getNivelActual() == 2 
            || (isModoPesadilla() && getOleadaActual() % 5 != 0) || estadoJefe == EstadoJefe.REFUERZOS) {

            actualizarVelocidadEnemigos();
            actualizarDisparosEnemigos();
            moverFormacion();
            detectarInvasion();

        if (partidaTerminada) {
                return;
            }
        }

        // Sincronizar kamikazes
        sincronizarKamikazes();

        // Actualización polimórfica
        for (EntidadJuego entidad : entidades) {
            if (entidad.isActiva() && !jefeEnTransicion(entidad)) {
                entidad.actualizar();
            }
        }

        // Sonido de desactivación del escudo
        if (escudoAnterior && !jugador.isEscudoActivo()) {
            if (gestorAudios != null) {
                gestorAudios.reproducirEfecto("EscudoDesactivado.wav");
            }
        }

        // Disparos enemigos
        dispararEnemigos();

        int vidasAnteriores = jugador.getVidas();

        // Detectar colisiones
        detectarColisiones();
        detectarColisionKamikazesBarreras();
        detectarColisionJugadorEnemigos();
        // Sonido de daño del jugador
        if (jugador.getVidas() < vidasAnteriores && !jugador.sinVidas() && gestorAudios != null) {
            gestorAudios.reproducirEfecto("danio.wav");
        }
        // Sonido de salud baja
        if (vidasAnteriores > 1 && jugador.getVidas() == 1) {
            if (gestorAudios != null) {
                gestorAudios.reproducirEfecto("SaludBaja.wav");
            }
        }
        // Eliminar todas las entidades inactivas
        entidades.removeIf(entidad -> !entidad.isActiva());

        // Detectar columnas vacías
        if (getNivelActual() == 2 || (isModoPesadilla() && getOleadaActual() % 5 != 0) 
            || (estadoJefe == EstadoJefe.REFUERZOS && faseRefuerzos == 3)) {
                detectarColumnasVacias();
        }
        // Comprobar derrota y transiciones
        if (jugador.sinVidas()) {
            partidaTerminada = true;
        } else if (jefeFinal != null && jefeFinal.isActiva()) {
            actualizarEstadoJefe();
        } else if (getEnemigos().isEmpty() && gestorNiveles.hayMasOleadas()) {
            cargarSiguienteOleada();
        }
    }
    private double calcularProgresoFormacion() {

        int restantes = 0;

        for (Enemigo enemigo : getEnemigos()) {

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

        List<Proyectil> disparos = jugador.disparar();

        if (!disparos.isEmpty()) {
            entidades.addAll(disparos);

            if (gestorAudios != null) {
                gestorAudios.reproducirEfecto("disparo.wav");
            }
        }
    }
    private void dispararEnemigos() {

        for (Enemigo enemigo : getEnemigos()) {

            if (enemigo.isActiva() && !jefeEnTransicion(enemigo)) {
                entidades.addAll(enemigo.disparar());
            }
        }
    }

    private void detectarColisiones() {

        // 1. Colisión del jugador con los Power-Ups
        for (PowerUp powerUp : getPowerUps()) {

            if (powerUp.isActiva()
                    && powerUp.getLimites().intersects(jugador.getLimites())) {

                boolean escudoAnterior = jugador.isEscudoActivo();

                powerUp.alColisionar(jugador);

            if (gestorAudios != null) {
                    gestorAudios.reproducirEfecto("PowerUpTomado.wav");
            }

            if (!escudoAnterior && jugador.isEscudoActivo()
                    && gestorAudios != null) {

                gestorAudios.reproducirEfecto("EscudoActivado.wav");
            }
        }
    }

        // 2. Colisiones de proyectiles
        for (Proyectil proyectil : getProyectiles()) {

            if (!proyectil.isActiva()) {
                continue;
            }

        // 3. Colisión de proyectiles contra barreras
        for (Barrera barrera : getBarreras()) {

            if (barrera.isActiva()
                        && proyectil.getLimites().intersects(barrera.getLimites())) {

                    barrera.alColisionar(proyectil);

                if (!barrera.isActiva() && gestorAudios != null) {
                        gestorAudios.reproducirEfecto("RoturaBarrera.wav");
                }

                break;
            }
        }

        // Evitar que un proyectil destruido siga causando daño
        if (!proyectil.isActiva()) {
            continue;
        }

        // 4. Proyectil del jugador contra enemigos
        if (proyectil.getDireccion() == Proyectil.ARRIBA) {

            for (Enemigo enemigo : getEnemigos()) {

                if (enemigo.isActiva()
                        && proyectil.getLimites().intersects(enemigo.getLimites())) {

                    proyectil.destruir();
                    if (jefeEnTransicion(enemigo)) {
                        break;
                    }

                    enemigo.recibirDanio(proyectil.getDanio());

                    if (enemigo == jefeFinal && enemigo.isActiva()) {
                        actualizarEstadoJefe();
                    }

                    // Comprobar si el enemigo fue destruido
                    if (!enemigo.isActiva()) {

                        // Sumar puntuación
                        puntuacion += enemigo.getPuntos();

                        // Probabilidad del 20% de generar un Power-Up
                        if (Math.random() < 0.20) {

                            PowerUp nuevoPowerUp = PowerUp.crearAleatorio(
                                enemigo.getX(), enemigo.getY(), this
                            );

                            agregarEntidad(nuevoPowerUp);
                        }
                    }

                    break;
                }
            }
        }

        // 5. Proyectil enemigo contra el jugador
        else if (proyectil.getDireccion() == Proyectil.ABAJO) {

            if (proyectil.isActiva()
                    && proyectil.getLimites().intersects(jugador.getLimites())) {

                    jugador.alColisionar(proyectil);
                    proyectil.destruir();
                }
            }
        }
    }
    private void detectarColisionKamikazesBarreras() {

        for (Enemigo enemigo : getEnemigos()) {

            if (enemigo instanceof EnemigoKamikaze kamikaze && kamikaze.isActiva()) {

                for (Barrera barrera : getBarreras()) {

                    if (barrera.isActiva() && kamikaze.getLimites().intersects(barrera.getLimites())) {

                        kamikaze.destruir();
                        barrera.recibirImpacto();

                        if (!barrera.isActiva() && gestorAudios != null) {
                            gestorAudios.reproducirEfecto("RoturaBarrera.wav");
                        }

                        break;
                    }
                }
            }
        }
    }
    private void detectarColisionJugadorEnemigos() {

        for (Enemigo enemigo : getEnemigos()) {

            if (enemigo.isActiva() && !jefeEnTransicion(enemigo) && enemigo.getLimites().intersects(jugador.getLimites())) {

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

            for (Enemigo enemigo : getEnemigos()) {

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
        }
    }
    private void detectarInvasion() {

        for (Enemigo enemigo : getEnemigos()) {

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
        return obtenerEntidades(Enemigo.class);
    }

    public List<Proyectil> getProyectiles() {
        return obtenerEntidades(Proyectil.class);
    }
    public int getPuntuacion() {
        return puntuacion;
    }
    public int getNivelActual() {
        return gestorNiveles.getNivelActual();
    }
    public int getOleadaActual() {
        if (getNivelActual() == 3) {

            if (refuerzosRojos) {
                return 3;
            }

            if (refuerzosAmarillos) {
                return 2;
            }

            return 1;
        }
        return gestorNiveles.getOleadaActual();
    }

    private void cargarSiguienteOleada() {
        gestorNiveles.siguienteOleada();

        entidades.removeAll(getProyectiles());

        List<Enemigo> nuevosEnemigos = gestorNiveles.cargarNivel(jugador);

        entidades.addAll(nuevosEnemigos);

        cantidadInicialEnemigos = nuevosEnemigos.size();

        configurarJefe();

        if (isModoPesadilla()) {
            cantidadColumnas = 8;
        }

        columnasUtilizadas = new boolean[cantidadColumnas];

        configurarColumnas();
    }
    private void configurarColumnas() {

        if (!isModoPesadilla()) {
            return;
        }

        for (int columna = 0; columna < cantidadColumnas; columna++) {

            boolean ocupada = false;

            for (Enemigo enemigo : getEnemigos()) {

                if (enemigo.getColumna() == columna) {
                    ocupada = true;
                    break;
                }
            }
            columnasUtilizadas[columna] = !ocupada;
        }
    }
    public boolean isDerrotaPorInvasion() {
        return derrotaPorInvasion;
    }
    public boolean isPartidaTerminada() {
        return partidaTerminada;
    }
    public boolean isNivelCompletado() {

        if (getNivelActual() == 3 && jefeFinal != null && jefeFinal.isActiva()) {
        return false;
        }

        return getEnemigos().isEmpty() && !jugador.sinVidas() && !derrotaPorInvasion && !gestorNiveles.hayMasOleadas();
    }
    public void agregarBarreras(Barrera barreraIzquierda, Barrera barreraDerecha) {

        entidades.removeAll(getBarreras());

        agregarEntidad(barreraIzquierda);
        agregarEntidad(barreraDerecha);
    }

    public List<Barrera> getBarreras() {
        return obtenerEntidades(Barrera.class);
    }

    public List<PowerUp> getPowerUps() {
        return obtenerEntidades(PowerUp.class);
    }
    public void agregarEntidad(EntidadJuego entidad) {
        if (entidad != null) {
            entidades.add(entidad);
        }
    }

    public List<EntidadJuego> getEntidades() {
        return Collections.unmodifiableList(entidades);
    }
    private <T extends EntidadJuego> List<T> obtenerEntidades(Class<T> tipo) {

    return entidades.stream()
            .filter(tipo::isInstance)
            .map(tipo::cast)
            .toList();
    }
}

