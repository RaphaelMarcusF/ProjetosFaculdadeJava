package tabelahash;

public class Espalhamento<T,K> {

    private static final Object DELETADO = new Object();
    private Object[] tabela;
    private int elementos;
    private int buscas;
    private int colisao;
    
    public Espalhamento(int tamanho){
        tabela = new Object[tamanho];
        elementos = 0;
        buscas = 0;
        colisao = 0;
    }
    public boolean estaCheio(){
        return tabela.length == elementos;
    }
    public boolean estaVazio(){
        return elementos == 0;
    }
    
    private int chave(T info,int tentativa){
        int hash = info.hashCode() + tentativa;
        return (hash % this.tabela.length);
    }
    
    public void inserir(T info) throws RuntimeException {
        if (estaCheio()){
            throw new RuntimeException("Tabela de Espalhamento cheia.");
        }        
        colisao = 0;
        int posicaoLivre = -1; 
        for (int i = 0 ; i < tabela.length; i++){
            int posicao = chave(info,i);
            if (tabela[posicao] == null){
                int destino = (posicaoLivre != -1) ? posicaoLivre : posicao;
                tabela[destino] = info;
                elementos++;
                return;
            }
            else if (tabela[posicao] == DELETADO){
                if (posicaoLivre == -1){
                    posicaoLivre = posicao;
                }
                colisao++;
            }
            else{
                if (info.equals(tabela[posicao])){
                    return;
                }                
                colisao++;
            }
        }
        if (posicaoLivre != -1){
            tabela[posicaoLivre] = info;
            elementos++;
            return;
        }
        throw new RuntimeException("Impossível incluir a informação.");        
    }

    @Override
    public String toString() {
        String m ="";
        for (int i = 0 ; i < tabela.length; i++){
            m += (tabela[i] + ",\n ");
        }
        return "Espalhamento{\n" + m + "}";
    }
    
    public int getColisao(){
        return colisao;
    }
    
    public T busca (T info) throws RuntimeException{
            
        if (estaVazio()){
            throw new RuntimeException("Tabela de Espalhamento vazia.");
        }
        
        colisao = 0;
        for (int i = 0 ; i < tabela.length; i++){
            int posicao = chave(info,i);
            if (tabela[posicao] == null){                
                return null;
            }    
            else if (tabela[posicao] == DELETADO){ 
                colisao++; 
            }
            else{
                if (info.equals(tabela[posicao])){
                    return (T) tabela[posicao];
                }                
                colisao++;
            }
        }
        throw new RuntimeException("Impossível localizar a informação.");        
    };
    public T excluir(T info) throws RuntimeException{
        if (estaVazio()){
            throw new RuntimeException("Tabela de Espalhamento vazia");
        }
        colisao = 0;
        for (int i = 0; i < tabela.length; i++){
            int posicao = chave(info,i);

            if (tabela[posicao] == null){
                throw new RuntimeException("Informação não encontrada para exclusão.");
            }
            else if (tabela[posicao] == DELETADO){
                colisao++;
            }
            else{
                if (info.equals(tabela[posicao])){
                    T removido = (T) tabela[posicao];
                    tabela[posicao] = DELETADO; // exclusão lógica (lápide)
                    elementos--;
                    return removido;
                }
                colisao++;
            }
        }
        throw new RuntimeException("Impossível localizar a informação para exclusão.");
    }
}
