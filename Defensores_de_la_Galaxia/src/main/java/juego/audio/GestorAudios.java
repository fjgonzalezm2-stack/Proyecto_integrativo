package juego.audio;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.BooleanControl;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
public class GestorAudios {
    private final Map<String, Clip> efectos = new HashMap<>();
    private int volumenEfectos = 50;
    private String musicaActual;
    private long posicionMusicaJuego = 0;
    private String musicaJuegoPausada;

    private Clip musica;
    private int volumen = 25;
    private final Map<String, Clip> canciones = new HashMap<>();

    public void reproducirMusica(String archivo) {
    if (archivo.equals(musicaActual) && musica != null && musica.isRunning()) {
        return;
    }

    try {
        Clip nuevaMusica = canciones.get(archivo);

        // Si la cancion no esta cargada, la cargamos
        if (nuevaMusica == null || !nuevaMusica.isOpen()) {
            URL ruta = getClass().getResource("/audio/" + archivo);

            if (ruta == null) {
                System.out.println("No se encontro el audio: " + archivo);
                return;
            }

            try (AudioInputStream audio = AudioSystem.getAudioInputStream(ruta)) {
                nuevaMusica = AudioSystem.getClip();
                nuevaMusica.open(audio);
                canciones.put(archivo, nuevaMusica);
            }
        }

        // Detenemos la cancion anterior sin cerrarla
        if (musica != null) {
            musica.stop();
        }

        musica = nuevaMusica;
        musicaActual = archivo;

        musica.setFramePosition(0);
        setVolumen(volumen);
        musica.loop(Clip.LOOP_CONTINUOUSLY);

    } catch (Exception e) {
        e.printStackTrace();
    }
    }
    public void setVolumen(int volumen) {
    this.volumen = Math.max(0, Math.min(100, volumen));

    if (musica == null || !musica.isOpen()) {
        return;
    }

    if (musica.isControlSupported(BooleanControl.Type.MUTE)) {
        BooleanControl silencio = (BooleanControl)
                musica.getControl(BooleanControl.Type.MUTE);

        silencio.setValue(this.volumen == 0);
    }

    if (musica.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
        FloatControl control = (FloatControl)
                musica.getControl(FloatControl.Type.MASTER_GAIN);

        float decibelios = this.volumen == 0
                ? control.getMinimum()
                : (float) (20 * Math.log10(this.volumen / 100.0));

        control.setValue(Math.max(control.getMinimum(),
                Math.min(control.getMaximum(), decibelios)));
         }
    }
    public void reiniciarMusicaJuego() {
        musicaJuegoPausada = null;
        posicionMusicaJuego = 0;
    }
    public void pausarMusicaJuego() {
    if (musica != null && musica.isOpen()) {
        posicionMusicaJuego = musica.getMicrosecondPosition();
        musicaJuegoPausada = musicaActual;
        musica.stop();
        }
    }
    public void detenerMusica() {
    for (Clip cancion : canciones.values()) {
        cancion.stop();
        cancion.close();
    }

    canciones.clear();
    musica = null;
    musicaActual = null;

    reiniciarMusicaJuego();
    }
    public void reanudarMusicaJuego() {
    if (musicaJuegoPausada != null) {
        Clip musicaGuardada = canciones.get(musicaJuegoPausada);

        if (musicaGuardada != null && musicaGuardada.isOpen()) {
            if (musica != null) {
                musica.stop();
            }

            musica = musicaGuardada;
            musicaActual = musicaJuegoPausada;

            musica.setMicrosecondPosition(posicionMusicaJuego);
            setVolumen(volumen);
            musica.loop(Clip.LOOP_CONTINUOUSLY);
        }

        musicaJuegoPausada = null;
        posicionMusicaJuego = 0;
        }
    }   
    public void reproducirEfecto(String archivo) {
    try {
        Clip efecto = efectos.get(archivo);

        if (efecto == null || !efecto.isOpen()) {
            URL ruta = getClass().getResource("/sonidos/" + archivo);

            if (ruta == null) {
                System.out.println("No se encontró el efecto: " + archivo);
                return;
            }

            try (AudioInputStream audio = AudioSystem.getAudioInputStream(ruta)) {
                efecto = AudioSystem.getClip();
                efecto.open(audio);
                efectos.put(archivo, efecto);
            }
        }

        if (efecto.isRunning()) {
            efecto.stop();
        }

        efecto.setFramePosition(0);
        aplicarVolumenEfecto(efecto);
        // Aumentar el volumen de la alerta de salud baja
        if (archivo.equals("SaludBaja.wav") && volumenEfectos > 0) {
            if (efecto.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                FloatControl control = (FloatControl)
                efecto.getControl(FloatControl.Type.MASTER_GAIN);

            control.setValue(Math.min(
                control.getMaximum(),
                control.getValue() + 6.0f));
        }
    }

    efecto.start();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void setVolumenEfectos(int volumen) {
    this.volumenEfectos = Math.max(0, Math.min(100, volumen));

    for (Clip efecto : efectos.values()) {
        if (efecto.isOpen()) {
            aplicarVolumenEfecto(efecto);
        }
    }
}

private void aplicarVolumenEfecto(Clip efecto) {
    if (efecto.isControlSupported(BooleanControl.Type.MUTE)) {
        BooleanControl silencio = (BooleanControl)
                efecto.getControl(BooleanControl.Type.MUTE);

        silencio.setValue(volumenEfectos == 0);
    }

    if (efecto.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
        FloatControl control = (FloatControl)
                efecto.getControl(FloatControl.Type.MASTER_GAIN);

        float decibelios = volumenEfectos == 0
                ? control.getMinimum()
                : (float) (20 * Math.log10(volumenEfectos / 100.0));

        control.setValue(Math.max(control.getMinimum(),
                Math.min(control.getMaximum(), decibelios)));
        }
    }
    public void detenerEfectos() {
    for (Clip efecto : efectos.values()) {
        efecto.stop();
        efecto.close();
        }

        efectos.clear();
    }

    public void detenerTodo() {
        detenerMusica();
        detenerEfectos();
    }
}