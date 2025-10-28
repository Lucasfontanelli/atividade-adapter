package factory;
import adapter.*;
import api.LinkedInAPI;
public class CriadorLinkedIn extends CriadorMidiaSocial {
    @Override
    public MidiaSocial criarMidiaSocial() {
        return new LinkedInAdapter(new LinkedInAPI());
    }
}