package dominio;

public class Historico {
    public int id;
    public String dataAcesso;
    public String termoBuscado;
    public String emergenciaVisualizada;
    public String tempoLeitura;
    public String sessaoID;
    public String origemAcesso;
    public boolean sucesso;

    public Historico(String emergenciaVisualizada) {
        this.emergenciaVisualizada = emergenciaVisualizada;
        this.dataAcesso = "Agora";
    }

    @Override
    public String toString() {
        return "Acessou: " + emergenciaVisualizada;
    }
}