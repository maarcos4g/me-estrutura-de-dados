package tads;

public class ListaDuplamenteEncadeada<T> {
  private NoDuplo<T> cabeca;
    private NoDuplo<T> cauda;
    private int tamanho;

    public ListaDuplamenteEncadeada() {
        this.cabeca = null;
        this.cauda = null;
        this.tamanho = 0;
    }

    public boolean estaVazia() {
        return this.tamanho == 0;
    }

    public int getTamanho() {
        return this.tamanho;
    }

    public void adicionarNoFim(T dado) {
        NoDuplo<T> novoNo = new NoDuplo<>(dado);

        if (estaVazia()) {
            this.cabeca = novoNo;
            this.cauda = novoNo;
        } else {
            this.cauda.setProximo(novoNo);
            novoNo.setAnterior(this.cauda);
            this.cauda = novoNo;
        }
        this.tamanho++;
    }

    public void adicionarNoInicio(T dado) {
        NoDuplo<T> novoNo = new NoDuplo<>(dado);

        if (estaVazia()) {
            this.cabeca = novoNo;
            this.cauda = novoNo;
        } else {
            this.cabeca.setAnterior(novoNo);
            novoNo.setProximo(this.cabeca);
            this.cabeca = novoNo;
        }
        this.tamanho++;
    }
    
    public T removerDoFim() {
        if (estaVazia()) {
            throw new RuntimeException("A lista está vazia.");
        }
        
        T dadoRemovido = this.cauda.getDado();
        
        if (this.tamanho == 1) {
            this.cabeca = null;
            this.cauda = null;
        } else {
            this.cauda = this.cauda.getAnterior();
            this.cauda.setProximo(null);
        }
        
        this.tamanho--;
        return dadoRemovido;
    }

    public T removerDoInicio() {
        if (estaVazia()) {
            throw new RuntimeException("A lista está vazia.");
        }

        T dadoRemovido = this.cabeca.getDado();

        if (this.tamanho == 1) {
            this.cabeca = null;
            this.cauda = null;
        } else {
            this.cabeca = this.cabeca.getProximo();
            this.cabeca.setAnterior(null);
        }

        this.tamanho--;
        return dadoRemovido;
    }

    public T get(int indice) {
        if (indice < 0 || indice >= this.tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }

        NoDuplo<T> atual;
        if (indice < this.tamanho / 2) {
            atual = this.cabeca;
            for (int i = 0; i < indice; i++) {
                atual = atual.getProximo();
            }
        } else {
            atual = this.cauda;
            for (int i = this.tamanho - 1; i > indice; i--) {
                atual = atual.getAnterior();
            }
        }
        return atual.getDado();
    }
    
    public T getDadoCabeca() {
        if (estaVazia()) return null;
        return this.cabeca.getDado();
    }
    
    public T getDadoCauda() {
        if (estaVazia()) return null;
        return this.cauda.getDado();
    }
}
