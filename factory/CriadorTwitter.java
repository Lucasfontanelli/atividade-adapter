package factory;
import adapter.*;
import api.TwitterAPI;
public class CriadorTwitter extends CriadorMidiaSocial {
    @Override
    public MidiaSocial criarMidiaSocial() {
        return new TwitterAdapter(new TwitterAPI());
    }
}