package dominio;

public class TelefoneUtil {
    public int id;
    public String nomeOrgao;
    public String numero;
    public String descricaoServico;
    public String horarioAtendimento;
    public String custoLigacao;
    public String siteOficial;
    public String areaCobertura;

    public TelefoneUtil(String nomeOrgao, String numero, String descricaoServico) {
        this.nomeOrgao = nomeOrgao;
        this.numero = numero;
        this.descricaoServico = descricaoServico;
    }

    @Override
    public String toString() {
        return nomeOrgao + " - " + numero;
    }
}