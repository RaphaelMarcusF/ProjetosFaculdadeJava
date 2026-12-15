package PilhaHanoi;

public class Pilha {

    private int[] dados; 
    private int topo;    

    public Pilha(int capacidade) {
        dados = new int[capacidade];
        topo = -1;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public boolean estaCheia() {
        return topo == dados.length - 1;
    }

    
    public int tamanho() {
        return topo + 1;
    }

    
    public boolean empilhar(int valor) {
        if (estaCheia()) {
            return false;
        }
        topo++;
        dados[topo] = valor;
        return true;
    }

    
    public int desempilhar() {
        if (estaVazia()) {
            return -1;
        }
        int valor = dados[topo];
        topo--;
        return valor;
    }

    
    public int verTopo() {
        if (estaVazia()) {
            return -1;
        }
        return dados[topo];
    }

    
    public int elementoNaPosicao(int i) {
        return dados[i];
    }
}
