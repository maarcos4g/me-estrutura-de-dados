package dominio;

public class ItemKit {
    public int id;
    public String nome;
    public String funcao;
    public double custoEstimado;
    public boolean ehDescartavel;
    public String substitutoCaseiro;
    public String ondeComprar;
    public String validadeMedia;

    public ItemKit(String nome, String funcao) {
        this.nome = nome;
        this.funcao = funcao;
    }

    @Override
    public String toString() {
        return nome + ": " + funcao;
    }
}