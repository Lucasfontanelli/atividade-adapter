package strategy;
import adapter.MidiaSocial;
import model.Conteudo;
public class PostagemAgendada implements EstrategiaPostagem {
    @Override
    public void postar(MidiaSocial plataforma, Conteudo conteudo) {
        System.out.println("[Agendamento] Postagem programada para " + conteudo.getDataAgendada());
    }
}