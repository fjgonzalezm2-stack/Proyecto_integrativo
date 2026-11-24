package juego.audio;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.BooleanControl;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
public class GestorAudios {

    private Clip musica;
    private int volumen = 50;

    public void reproducirMusica(String archivo) {
        try {
            URL ruta = getClass().getResource("/audio/" + archivo);

            if (ruta == null) {
                System.out.println("No se encontró el audio: " + archivo);
                return;
            }

            if (musica != null) {
                musica.stop();
                musica.close();
            }

            try (AudioInputStream audio = AudioSystem.getAudioInputStream(ruta)) {
                musica = AudioSystem.getClip();
                musica.open(audio);
                setVolumen(volumen);
                musica.loop(Clip.LOOP_CONTINUOUSLY);
            }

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
public void detenerMusica() {
    if (musica != null) {
        musica.stop();
        musica.close();
        musica = null;
    }
}
}

