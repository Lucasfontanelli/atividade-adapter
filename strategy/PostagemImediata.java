package strategy;
import adapter.MidiaSocial;
import model.Conteudo;
public class PostagemImediata implements EstrategiaPostagem {
    @Override
    public void postar(MidiaSocial plataforma, Conteudo conteudo) {
        plataforma.postarConteudo(conteudo);
    }
}