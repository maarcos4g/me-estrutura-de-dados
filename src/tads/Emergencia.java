package tads;

public class Emergencia {
  private String titulo;
    private String instrucoes;

    public Emergencia(String titulo, String instrucoes) {
        this.titulo = titulo;
        this.instrucoes = instrucoes;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getInstrucoes() {
        return instrucoes;
    }

    @Override
    public String toString() {
        return this.titulo;
    }
}
