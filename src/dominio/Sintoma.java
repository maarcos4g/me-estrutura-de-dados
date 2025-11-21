package dominio;

public class Sintoma {
    public int id;
    public String nome;
    public String descricao;
    public String parteDoCorpo;
    public String intensidade;
    public int associadoEmergenciaID;
    public String palavrasChave;
    public String alerta;

    public Sintoma(String nome, int associadoEmergenciaID) {
        this.nome = nome;
        this.associadoEmergenciaID = associadoEmergenciaID;
    }
}