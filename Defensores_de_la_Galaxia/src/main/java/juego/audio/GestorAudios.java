package juego.audio;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.BooleanControl;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

/**
 * Administra la reproducción de música y efectos de sonido del videojuego.
 * Permite controlar sus volúmenes de manera independiente, almacenar
 * audios previamente cargados y recuperar la música de una partida pausada.
 */
public class GestorAudios {

    // Almacena los efectos de sonido previamente cargados.
    private final Map<String, Clip> efectos = new HashMap<>();

    // Volumen inicial de los efectos de sonido.
    private int volumenEfectos = 50;

    // Variables que permiten identificar y recuperar la música de la partida.
    private String musicaActual;
    private long posicionMusicaJuego = 0;
    private String musicaJuegoPausada;

    // Clip correspondiente a la música actual y su volumen inicial.
    private Clip musica;
    private int volumen = 25;

    // Almacena las canciones previamente cargadas para reutilizarlas.
    private final Map<String, Clip> canciones = new HashMap<>();

    /**
     * Reproduce una canción de manera continua.
     * Reutiliza los audios previamente almacenados para evitar
     * cargar nuevamente el mismo archivo.
     *
     * @param archivo nombre del archivo de música.
     */
    public void reproducirMusica(String archivo) {

        // Evita reiniciar una canción que ya se encuentra reproduciéndose.
        if (archivo.equals(musicaActual) && musica != null && musica.isRunning()) {
            return;
        }

        try {

            // Busca la canción dentro del mapa de audios almacenados.
            Clip nuevaMusica = canciones.get(archivo);

            // Si la canción no está disponible, carga el recurso de audio.
            if (nuevaMusica == null || !nuevaMusica.isOpen()) {

                URL ruta = getClass().getResource("/audio/" + archivo);

                // Comprueba que el archivo exista dentro de los recursos.
                if (ruta == null) {
                    System.out.println("No se encontro el audio: " + archivo);
                    return;
                }

                // Utiliza try-with-resources para cerrar automáticamente
                // el flujo de entrada después de cargar el audio en el Clip.
                try (AudioInputStream audio = AudioSystem.getAudioInputStream(ruta)) {
                    nuevaMusica = AudioSystem.getClip();
                    nuevaMusica.open(audio);

                    // Almacena la canción para futuras reproducciones.
                    canciones.put(archivo, nuevaMusica);
                }
            }

            // Detiene la canción anterior sin liberar sus recursos,
            // permitiendo reutilizarla posteriormente.
            if (musica != null) {
                musica.stop();
            }

            musica = nuevaMusica;
            musicaActual = archivo;

            // Reinicia la reproducción desde el primer fotograma de audio.
            musica.setFramePosition(0);

            // Aplica el volumen configurado por el usuario.
            setVolumen(volumen);

            // Reproduce la canción de manera continua.
            musica.loop(Clip.LOOP_CONTINUOUSLY);

        } catch (Exception e) {

            // Informa sobre posibles errores durante la reproducción.
            e.printStackTrace();
        }
    }

    /**
     * Modifica el volumen de la música del videojuego.
     * Convierte el porcentaje recibido en una ganancia expresada
     * en decibelios, compatible con los controles de audio de Java.
     *
     * @param volumen porcentaje de volumen entre 0 y 100.
     */
    public void setVolumen(int volumen) {

        // Limita el volumen al intervalo comprendido entre 0 y 100.
        this.volumen = Math.max(0, Math.min(100, volumen));

        // Comprueba que exista una canción disponible.
        if (musica == null || !musica.isOpen()) {
            return;
        }

        // Comprueba si el dispositivo de audio permite silenciar el sonido.
        if (musica.isControlSupported(BooleanControl.Type.MUTE)) {

            BooleanControl silencio = (BooleanControl) musica.getControl(BooleanControl.Type.MUTE);

            // Activa el silencio cuando el volumen es igual a cero.
            silencio.setValue(this.volumen == 0);
        }

        // Comprueba si el dispositivo permite modificar la ganancia del audio.
        if (musica.isControlSupported(FloatControl.Type.MASTER_GAIN)) {

            FloatControl control = (FloatControl) musica.getControl(FloatControl.Type.MASTER_GAIN);

            // Convierte el porcentaje de volumen en decibelios
            // mediante la fórmula 20 * log10(volumen / 100).
            // Si el volumen es cero, utiliza la ganancia mínima
            // para evitar calcular el logaritmo de cero.
            float decibelios = this.volumen == 0 ? control.getMinimum() : (float) (20 * Math.log10(this.volumen / 100.0));

            // Limita la ganancia a los valores admitidos por el control.
            control.setValue(Math.max(control.getMinimum(), Math.min(control.getMaximum(), decibelios)));
        }
    }

    /**
     * Restablece la información almacenada sobre la música pausada.
     * Permite comenzar una nueva partida sin recuperar una posición anterior.
     */
    public void reiniciarMusicaJuego() {
        musicaJuegoPausada = null;
        posicionMusicaJuego = 0;
    }

    /**
     * Pausa la música de la partida y almacena su posición actual
     * para continuar posteriormente desde el mismo punto.
     */
    public void pausarMusicaJuego() {

        if (musica != null && musica.isOpen()) {

            // Almacena la posición de reproducción en microsegundos.
            posicionMusicaJuego = musica.getMicrosecondPosition();

            // Guarda el nombre de la canción que se está pausando.
            musicaJuegoPausada = musicaActual;

            musica.stop();
        }
    }

    /**
     * Detiene todas las canciones y libera los recursos
     * de audio almacenados en memoria.
     */
    public void detenerMusica() {

        // Recorre todas las canciones almacenadas.
        for (Clip cancion : canciones.values()) {
            cancion.stop();
            cancion.close();
        }

        // Elimina las referencias a las canciones almacenadas.
        canciones.clear();
        musica = null;
        musicaActual = null;

        reiniciarMusicaJuego();
    }

    /**
     * Recupera la música de una partida previamente pausada.
     * Restablece su posición de reproducción y aplica
     * el volumen actualmente configurado.
     */
    public void reanudarMusicaJuego() {

        // Comprueba que exista información de una canción pausada.
        if (musicaJuegoPausada != null) {

            Clip musicaGuardada = canciones.get(musicaJuegoPausada);

            if (musicaGuardada != null && musicaGuardada.isOpen()) {

                // Detiene cualquier canción que se encuentre activa.
                if (musica != null) {
                    musica.stop();
                }

                musica = musicaGuardada;
                musicaActual = musicaJuegoPausada;

                // Recupera la posición exacta almacenada antes de la pausa.
                musica.setMicrosecondPosition(posicionMusicaJuego);

                setVolumen(volumen);

                // Continúa la reproducción de manera indefinida.
                musica.loop(Clip.LOOP_CONTINUOUSLY);
            }

            // Elimina la información temporal de la pausa.
            musicaJuegoPausada = null;
            posicionMusicaJuego = 0;
        }
    }

    /**
     * Reproduce un efecto de sonido del videojuego.
     * Almacena los efectos previamente cargados para reutilizarlos
     * y aplica el volumen independiente de los efectos.
     *
     * @param archivo nombre del archivo de sonido.
     */
    public void reproducirEfecto(String archivo) {

        try {

            // Busca el efecto dentro del mapa de sonidos almacenados.
            Clip efecto = efectos.get(archivo);

            // Carga el efecto si todavía no se encuentra disponible.
            if (efecto == null || !efecto.isOpen()) {

                URL ruta = getClass().getResource("/sonidos/" + archivo);

                if (ruta == null) {
                    System.out.println("No se encontró el efecto: " + archivo);
                    return;
                }

                // Carga el archivo de sonido y lo almacena para reutilizarlo.
                try (AudioInputStream audio = AudioSystem.getAudioInputStream(ruta)) {
                    efecto = AudioSystem.getClip();
                    efecto.open(audio);
                    efectos.put(archivo, efecto);
                }
            }

            // Detiene el efecto si ya se encuentra reproduciéndose,
            // permitiendo reproducirlo nuevamente desde el comienzo.
            if (efecto.isRunning()) {
                efecto.stop();
            }

            efecto.setFramePosition(0);

            // Aplica el volumen configurado para los efectos de sonido.
            aplicarVolumenEfecto(efecto);

            // Aumenta la ganancia de la alerta de salud baja
            // para destacar su importancia durante la partida.
            // El aumento solamente se aplica si el sonido no está silenciado.
            if (archivo.equals("SaludBaja.wav") && volumenEfectos > 0) {

                if (efecto.isControlSupported(FloatControl.Type.MASTER_GAIN)) {

                    FloatControl control = (FloatControl) efecto.getControl(FloatControl.Type.MASTER_GAIN);

                    // Incrementa la ganancia en seis decibelios,
                    // respetando el límite máximo admitido por el control.
                    control.setValue(Math.min(control.getMaximum(), control.getValue() + 6.0f));
                }
            }

            // Reproduce el efecto de sonido una sola vez.
            efecto.start();

        } catch (Exception e) {

            // Informa sobre posibles errores durante la carga o reproducción.
            e.printStackTrace();
        }
    }

    /**
     * Modifica el volumen de los efectos de sonido
     * sin alterar el volumen de la música.
     *
     * @param volumen porcentaje de volumen entre 0 y 100.
     */
    public void setVolumenEfectos(int volumen) {

        // Garantiza que el porcentaje permanezca entre 0 y 100.
        this.volumenEfectos = Math.max(0, Math.min(100, volumen));

        // Actualiza el volumen de todos los efectos previamente cargados.
        for (Clip efecto : efectos.values()) {

            if (efecto.isOpen()) {
                aplicarVolumenEfecto(efecto);
            }
        }
    }

    /**
     * Aplica el volumen configurado a un efecto de sonido específico.
     * Administra el silencio y la conversión del porcentaje
     * de volumen a decibelios.
     *
     * @param efecto Clip correspondiente al efecto de sonido.
     */
    private void aplicarVolumenEfecto(Clip efecto) {

        // Activa o desactiva el silencio según el volumen configurado.
        if (efecto.isControlSupported(BooleanControl.Type.MUTE)) {

            BooleanControl silencio = (BooleanControl) efecto.getControl(BooleanControl.Type.MUTE);

            silencio.setValue(volumenEfectos == 0);
        }

        // Comprueba si el efecto admite modificaciones de ganancia.
        if (efecto.isControlSupported(FloatControl.Type.MASTER_GAIN)) {

            FloatControl control = (FloatControl) efecto.getControl(FloatControl.Type.MASTER_GAIN);

            // Convierte el porcentaje de volumen en decibelios.
            // Utiliza la ganancia mínima cuando el volumen es cero.
            float decibelios = volumenEfectos == 0 ? control.getMinimum() : (float) (20 * Math.log10(volumenEfectos / 100.0));

            // Restringe la ganancia a los límites permitidos.
            control.setValue(Math.max(control.getMinimum(), Math.min(control.getMaximum(), decibelios)));
        }
    }

    /**
     * Detiene todos los efectos de sonido y libera
     * los recursos asociados a sus archivos de audio.
     */
    public void detenerEfectos() {

        // Recorre todos los efectos almacenados y cierra sus recursos.
        for (Clip efecto : efectos.values()) {
            efecto.stop();
            efecto.close();
        }

        // Elimina las referencias a los efectos almacenados.
        efectos.clear();
    }

    /**
     * Detiene completamente el sistema de audio del videojuego.
     * Libera tanto los recursos musicales como los efectos de sonido.
     */
    public void detenerTodo() {
        detenerMusica();
        detenerEfectos();
    }
}