import java.util.Scanner;

public class cifraCesar {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        // 1 - Perguntar a frase para o usuário
        System.out.println("O você quer encriptar? ");
        String mensagem = leia.nextLine();

        // 2 - Perguntar a chave de criptografia para o usuário
        System.out.println("Qual é a chave de criptografação? ");
        int chave = leia.nextInt();

        // 3 - Mostrar a mensagem original
        System.out.println("Mensagem original: " + mensagem);
        String criptografada = "";
        String descriptografada = "";

        // 4 - Criptografar
        for (int i = 0 ; i < mensagem.length(); i++) {
            char letra = mensagem.charAt(i);
            char letraNova = (char) (letra+chave);
            criptografada += letraNova;
        }
        // 5 - Mostrar frase criptografada
        System.out.println("Frase criptografada: " + criptografada);

        // 6 - Descriptografar
        for (int i = 0; i < criptografada.length(); i++) {

            char letra = criptografada.charAt(i);
            char novaLetra = (char) (letra - chave); // operação inversa

            descriptografada += novaLetra;
        }

        // 7 - Mostrar frase descriptografada
        System.out.println("Frase descriptografada: " + descriptografada);
    }
    
}
