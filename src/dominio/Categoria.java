package dominio;

public class Categoria {
    public int id;
    public String nome;
    public String descricao;
    public String iconeTerminal;
    public String corDisplay;
    public int prioridade;
    public int qtdEmergencias;
    public boolean ativa;

    public Categoria(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.ativa = true;
    }

    @Override
    public String toString() {
        return nome;
    }
}