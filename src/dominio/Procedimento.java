package dominio;

public class Procedimento {
    public int id;
    public int ordem;
    public String textoAcao;
    public String imagemRef;
    public String tempoExecucao;
    public String dificuldade;
    public String observacao;
    public int emergenciaID;

    public Procedimento(int ordem, String textoAcao, int emergenciaID) {
        this.ordem = ordem;
        this.textoAcao = textoAcao;
        this.emergenciaID = emergenciaID;
    }
}