package factory;
import adapter.*;
import api.TikTokAPI;
public class CriadorTikTok extends CriadorMidiaSocial {
    @Override
    public MidiaSocial criarMidiaSocial() {
        return new TikTokAdapter(new TikTokAPI());
    }
}