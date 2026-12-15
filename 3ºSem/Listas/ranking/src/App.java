public class App {
    private static ListaClassificacao<Jogador> meuRanking;
    public static void main(String[] args) throws Exception {
        meuRanking = new ListaClassificacao<>(4);
        meuRanking.adiciona(new Jogador("jose",10));
        meuRanking.adiciona(new Jogador("maria",5));
        meuRanking.adiciona(new Jogador("bernardo",20));
        meuRanking.adiciona(new Jogador("uguinho",10));
        meuRanking.adiciona(new Jogador("zezinho",50));
        meuRanking.adiciona(new Jogador("mauricio",150));
        System.out.println("Classificacao atual");
        System.out.println(meuRanking.listar());
    }
}
