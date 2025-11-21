package dominio;

public class HospitalRef {
    public int id;
    public String nome;
    public String endereco;
    public String telefoneGeral;
    public boolean temEmergencia24h;
    public String especialidadeForte;
    public String tipoGestao;
    public String coordenadas;

    public HospitalRef(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return nome + " - " + endereco;
    }
}