package tads;

public class Fila<T> {
    private ListaDuplamenteEncadeada<T> lista;

    public Fila() {
        this.lista = new ListaDuplamenteEncadeada<>();
    }

    public void enfileirar(T dado) {
        this.lista.adicionarNoFim(dado);
    }

    public T desenfileirar() {
        if (estaVazia()) {
            throw new RuntimeException("A fila está vazia.");
        }
        return this.lista.removerDoInicio();
    }

    public T inicio() {
        if (estaVazia()) return null;
        return this.lista.getDadoCabeca();
    }

    public boolean estaVazia() {
        return this.lista.estaVazia();
    }
    
    public int getTamanho() {
        return this.lista.getTamanho();
    }
}