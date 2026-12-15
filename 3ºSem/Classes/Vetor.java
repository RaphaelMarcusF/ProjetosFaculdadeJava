public class Vetor<T> {

    private T[] meuArray;
    private int posicao;

    public Vetor(int tamanho) {
        meuArray = (T[]) new Object[tamanho];
        posicao = 0;
    }

    public void novoItem(T item) {
        if (naoEstaCheio()) {
            meuArray[posicao] = item;
            posicao++;
        } else {
            System.out.println("Vetor cheio");
        }
    }

    private boolean naoEstaCheio() {
        return posicao < meuArray.length;
    }
}