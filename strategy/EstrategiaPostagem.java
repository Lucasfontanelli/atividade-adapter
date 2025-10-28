package strategy;
import adapter.MidiaSocial;
import model.Conteudo;
public interface EstrategiaPostagem {
    void postar(MidiaSocial plataforma, Conteudo conteudo);
}