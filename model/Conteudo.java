package model;
import java.time.LocalDateTime;
public class Conteudo {
    private String texto;
    private String imagem;
    private LocalDateTime dataAgendada;
    public Conteudo(String texto, String imagem, LocalDateTime dataAgendada) {
        this.texto = texto;
        this.imagem = imagem;
        this.dataAgendada = dataAgendada;
    }
    public String getTexto() { return texto; }
    public String getImagem() { return imagem; }
    public LocalDateTime getDataAgendada() { return dataAgendada; }
}