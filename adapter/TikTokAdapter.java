package adapter;
import api.TikTokAPI;
import model.*;
public class TikTokAdapter implements MidiaSocial {
    private TikTokAPI tikTokAPI;
    public TikTokAdapter(TikTokAPI tikTokAPI) { this.tikTokAPI = tikTokAPI; }
    @Override
    public RespostaMidia postarConteudo(Conteudo conteudo) {
        tikTokAPI.postarVideo(conteudo.getTexto(), conteudo.getImagem());
        return new RespostaMidia(true, "Vídeo postado no TikTok!", null);
    }
}