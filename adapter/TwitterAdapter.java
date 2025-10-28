package adapter;
import api.TwitterAPI;
import model.*;
public class TwitterAdapter implements MidiaSocial {
    private TwitterAPI twitterAPI;
    public TwitterAdapter(TwitterAPI twitterAPI) { this.twitterAPI = twitterAPI; }
    @Override
    public RespostaMidia postarConteudo(Conteudo conteudo) {
        twitterAPI.postarTweet(conteudo.getTexto());
        return new RespostaMidia(true, "Tweet publicado com sucesso!", null);
    }
}