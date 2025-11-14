package tads;

public class Pilha<T> {
  private ListaDuplamenteEncadeada<T> lista;

    public Pilha() {
        this.lista = new ListaDuplamenteEncadeada<>();
    }

    public void empilhar(T dado) {
        this.lista.adicionarNoFim(dado);
    }

    public T desempilhar() {
        if (estaVazia()) {
            throw new RuntimeException("A pilha está vazia.");
        }
        return this.lista.removerDoFim();
    }

    public T topo() {
        if (estaVazia()) {
            return null;
        }
        return this.lista.getDadoCauda();
    }

    public boolean estaVazia() {
        return this.lista.estaVazia();
    }

    public int getTamanho() {
        return this.lista.getTamanho();
    }
}
