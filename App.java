import factory.*;
import main.GerenciadorMidiaSocial;
import model.Conteudo;
import strategy.*;
import java.time.LocalDateTime;
public class App {
    public static void main(String[] args) {
        GerenciadorMidiaSocial gerenciador = new GerenciadorMidiaSocial();
        boolean usarTwitter = true;
        boolean usarInstagram = true;
        if (usarTwitter) gerenciador.adicionarPlataforma(new CriadorTwitter().criarMidiaSocial());
        if (usarInstagram) gerenciador.adicionarPlataforma(new CriadorInstagram().criarMidiaSocial());
        Conteudo conteudo = new Conteudo("Olá, mundo!", "foto.png", LocalDateTime.now().plusHours(2));
        EstrategiaPostagem estrategia = new PostagemImediata();
        gerenciador.publicar(conteudo, estrategia);
    }
}