package dominio;

public class ContraIndicacao {
    public int id;
    public String tituloErro;
    public String explicacaoCientifica;
    public String riscoAssociado;
    public String consequencia;
    public String origemMito;
    public String fonteCorrecao;
    public String nivelPerigo;

    public ContraIndicacao(String tituloErro, String explicacaoCientifica) {
        this.tituloErro = tituloErro;
        this.explicacaoCientifica = explicacaoCientifica;
    }

    @Override
    public String toString() {
        return "MITO: " + tituloErro;
    }
}