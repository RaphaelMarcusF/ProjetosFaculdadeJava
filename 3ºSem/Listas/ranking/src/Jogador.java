/*
    A classe Jogador pode realizar comparação com outros objetos quando
    implementa a interface Comparable<T>, onde T indica a classe que será 
    comparada.
    Com a inserção do comando "implements Comparable<T>" faz-se necessario
    sobrescrever o métodos "compareTo", pois a interface apenas indica a obrigatoriedade
    da existencia do método, mas não define como ele deve funcionar.
    A definição do funcionamento do método é obrigação da classe que implementa
    a interface Comparable.
 */

public class Jogador implements Comparable<Jogador> {
    private String nome;
    private int pontos;

    public Jogador(String jogadorNome,int jogorPontos){
        nome = jogadorNome;
        pontos = jogorPontos;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPontos() {
        return pontos;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }

    @Override
    public String toString() {
        return "Jogador [nome=" + nome + ", pontos=" + pontos + "]\n";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((nome == null) ? 0 : nome.hashCode());
        result = prime * result + pontos;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Jogador other = (Jogador) obj;
        if (nome == null) {
            if (other.nome != null)
                return false;
        } else if (!nome.equals(other.nome))
            return false;
        if (pontos != other.pontos)
            return false;
        return true;
    }

    @Override
    public int compareTo(Jogador outroJogado) {
        if (outroJogado == null){
            return -1;
        }
        
        if (this.pontos < outroJogado.getPontos()){
            return -1;
        }
        if (this.pontos > outroJogado.getPontos()){
            return 1;
        }
        return 0;
    }

    

    

}
