package dominio;

public class TermoGlossario {
    public int id;
    public String termo;
    public String definicaoSimples;
    public String definicaoTecnica;
    public String sinonimos;
    public String origemPalavra;
    public String exemploUso;
    public String categoriaGramatical;

    public TermoGlossario(String termo, String definicaoSimples) {
        this.termo = termo;
        this.definicaoSimples = definicaoSimples;
    }

    @Override
    public String toString() {
        return termo + ": " + definicaoSimples;
    }
}