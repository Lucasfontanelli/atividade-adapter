package adapter;
import api.LinkedInAPI;
import model.*;
public class LinkedInAdapter implements MidiaSocial {
    private LinkedInAPI linkedInAPI;
    public LinkedInAdapter(LinkedInAPI linkedInAPI) { this.linkedInAPI = linkedInAPI; }
    @Override
    public RespostaMidia postarConteudo(Conteudo conteudo) {
        linkedInAPI.compartilharPost(conteudo.getTexto());
        return new RespostaMidia(true, "Post compartilhado no LinkedIn!", null);
    }
}