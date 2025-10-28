package adapter;
import api.InstagramAPI;
import model.*;
public class InstagramAdapter implements MidiaSocial {
    private InstagramAPI instagramAPI;
    public InstagramAdapter(InstagramAPI instagramAPI) { this.instagramAPI = instagramAPI; }
    @Override
    public RespostaMidia postarConteudo(Conteudo conteudo) {
        instagramAPI.publicarFoto(conteudo.getTexto(), conteudo.getImagem());
        return new RespostaMidia(true, "Post no Instagram realizado!", null);
    }
}