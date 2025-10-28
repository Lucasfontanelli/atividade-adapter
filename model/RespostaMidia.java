package model;
public class RespostaMidia {
    private boolean sucesso;
    private String mensagem;
    private Estatisticas estatisticas;
    public RespostaMidia(boolean sucesso, String mensagem, Estatisticas estatisticas) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
        this.estatisticas = estatisticas;
    }
    public String toString() {
        return (sucesso ? "✅ " : "❌ ") + mensagem + (estatisticas != null ? " | " + estatisticas : "");
    }
}