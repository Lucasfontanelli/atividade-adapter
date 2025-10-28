package factory;
import adapter.*;
import api.InstagramAPI;
public class CriadorInstagram extends CriadorMidiaSocial {
    @Override
    public MidiaSocial criarMidiaSocial() {
        return new InstagramAdapter(new InstagramAPI());
    }
}