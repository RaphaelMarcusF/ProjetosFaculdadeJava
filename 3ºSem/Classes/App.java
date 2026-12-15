public class App {

    public static Vetor<String> vetor;

    public static void main(String[] args) throws Exception {

        vetor = new Vetor<String>(10);

        vetor.novoItem("João");
    }
}