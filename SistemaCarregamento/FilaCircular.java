public class FilaCircular<T> {

    private final Object[] dados;
    private int inicio = 0; 
    private int fim = 0;     
    private int tamanho = 0; 

    public FilaCircular(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade precisa ser maior que zero.");
        }
        dados = new Object[capacidade];
    }

    public void enfileirar(T item) {
        if (estaCheia()) {
            throw new IllegalStateException("Fila cheia (capacidade " + dados.length + ").");
        }
        dados[fim] = item;
        fim = (fim + 1) % dados.length; 
        tamanho++;
    }

    @SuppressWarnings("unchecked")
    public T desenfileirar() {
        if (estaVazia()) {
            throw new IllegalStateException("Fila vazia.");
        }
        T item = (T) dados[inicio];
        dados[inicio] = null;
        inicio = (inicio + 1) % dados.length;
        tamanho--;
        return item;
    }

    @SuppressWarnings("unchecked")
    public T primeiro() {
        if (estaVazia()) {
            throw new IllegalStateException("Fila vazia.");
        }
        return (T) dados[inicio];
    }

    public boolean estaVazia() { return tamanho == 0; }
    public boolean estaCheia() { return tamanho == dados.length; }
    public int getTamanho() { return tamanho; }
    public int getCapacidade() { return dados.length; }
}
