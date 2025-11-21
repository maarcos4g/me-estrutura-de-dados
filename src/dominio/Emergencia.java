package dominio;

public class Emergencia {
    
    public int id;
    public String titulo;
    public String descricao;
    public String gravidade;       
    public String passoAPasso;     
    public String tempoResposta;   
    public boolean requer192;      
    public String fonteBiblio;     
    
    public Emergencia(int id, String titulo, String descricao, String gravidade, 
                      String passoAPasso, String tempoResposta, boolean requer192, String fonteBiblio) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.gravidade = gravidade;
        this.passoAPasso = passoAPasso;
        this.tempoResposta = tempoResposta;
        this.requer192 = requer192;
        this.fonteBiblio = fonteBiblio;
    }

    @Override
    public String toString() {
        return titulo + " [Gravidade: " + gravidade + "]";
    }
}