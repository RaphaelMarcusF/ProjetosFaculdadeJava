package tabelahash;

import java.util.Locale;
import java.util.Scanner;

public class TabelaHash {

    public static void main(String[] args) {
        Espalhamento<Pessoa,String> e = new Espalhamento<Pessoa,String>(10);
        try{
            
            Pessoa p =new Pessoa(15,"joao") ;
            e.inserir(p);
            saida( p.toString() , e.getColisao());

            p =new Pessoa(15,"joao") ;
            e.inserir(p);
            saida( p.toString() , e.getColisao());
            
            p =new Pessoa(20,"maria");
            e.inserir(p);
            saida( p.toString() , e.getColisao());

            p =new Pessoa(30,"julio");
            e.inserir(p);
            saida( p.toString() , e.getColisao());

            p =new Pessoa(5,"julia");
            e.inserir(p);
            saida( p.toString() , e.getColisao());

            System.out.println("Primeira listagem==========\n"+ e);

            p =new Pessoa(15,"beto");
            e.inserir(p);
            saida( p.toString() , e.getColisao());

            p =new Pessoa(18,"junior");
            e.inserir(p);
            saida( p.toString() , e.getColisao());

            p =new Pessoa(25,"alberto");
            e.inserir(p);
            saida( p.toString() , e.getColisao());

            p =new Pessoa(28,"bernardo");
            
            e.inserir(p);
            saida( p.toString() , e.getColisao());

            p =new Pessoa(45,"napoliao");
            e.inserir(p);
            saida( p.toString() , e.getColisao());

            p =new Pessoa(25,"Juliana");
            e.inserir(p);
            saida( p.toString() , e.getColisao());

            
        }
        catch(RuntimeException err){
            System.out.println(err.getMessage());
        }
        System.out.println("Segunda listagem==========\n"+ e);
        Scanner t = new Scanner(System.in);
        do{
            String valor ="";
            System.out.println("Digite o nome para localizar ou 9 para terminar");
            valor = t.nextLine();
            if (valor.equals("9")){
                break;
            }
            Pessoa b = new Pessoa(0,valor);
            try {
                System.out.println("Localizando... " + valor );
                b = e.busca(b);
                System.out.println("Localizado: " + b);
                System.out.println("Colisoes: " + e.getColisao());
                
            } catch (RuntimeException err) {
                System.out.println(err.getMessage());
            }            
        }while (true);
    }
    
    private static void saida(String e, int valor){
        System.out.printf(Locale.UK,"Inclusao de %s \n Colisao: %d \n", e, valor);
    }

    private static void demonstrarExclusao(Espalhamento<Pessoa, String> e) {
        System.out.println("PROCESSO DE EXCLUSÃO");

        Pessoa maria = new Pessoa(0, "maria");
        Pessoa julio = new Pessoa(0, "julio");

        System.out.println("Antes da exclusão:");
        System.out.println("  busca(maria) = " + buscarSeguro(e, maria));
        System.out.println("  busca(julio) = " + buscarSeguro(e, julio) + " | colisões: " + e.getColisao());

        System.out.println("\nExcluindo 'maria'...");
        Pessoa removida = e.excluir(maria);
        System.out.println("  Removido: " + removida);

        System.out.println("\nDepois da exclusão de 'maria':");

        System.out.println("  busca(maria) = " + buscarSeguro(e, maria) + "  (elemento não existe mais)");
        System.out.println("  busca(julio) = " + buscarSeguro(e, julio)
                + "  (continua encontrado mesmo com uma lápide no caminho)");

        System.out.println("\nTabela após a exclusão (posição de 'maria' aparece como REMOVIDO):");
        System.out.println(e);

        Pessoa nova = new Pessoa(22, "marcia");
        e.inserir(nova);
        System.out.println("Após inserir '" + nova + "' (pode reaproveitar a posição da lápide):");
        System.out.println(e);

        try {
            e.excluir(new Pessoa(0, "inexistente"));
        } catch (RuntimeException err) {
            System.out.println("Tentativa de excluir quem não existe -> " + err.getMessage());
        }
    }

    private static Pessoa buscarSeguro(Espalhamento<Pessoa, String> e, Pessoa alvo) {
        try {
            Pessoa achado = e.busca(alvo);
            return achado; 
        } catch (RuntimeException err) {
            return null;
        }
    }
}
