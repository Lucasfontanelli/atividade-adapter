package main;
import adapter.MidiaSocial;
import model.Conteudo;
import strategy.EstrategiaPostagem;
import java.util.ArrayList;
import java.util.List;
public class GerenciadorMidiaSocial {
    private List<MidiaSocial> plataformas = new ArrayList<>();
    public void adicionarPlataforma(MidiaSocial plataforma) {
        plataformas.add(plataforma);
    }
    public void publicar(Conteudo conteudo, EstrategiaPostagem estrategia) {
        for (MidiaSocial p : plataformas) {
            estrategia.postar(p, conteudo);
        }
    }
}