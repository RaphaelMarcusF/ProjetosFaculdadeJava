/* a classe ListaClassificacao torna-se generica ao adicionar o diamante <T>.
    desta forma a classe passa a possuir um vetor de Objetos..
    Os metodos sao alterador para operar com o tipo generico T
    A classe ListaClassificacao fará uso de comparação entre objetos.
    sintaxe:
    int objetoComparador.compareTo(objetoComparado)
    Ao comparar objectos e  obter o resultado da comparação
    se o resultado for menor que zero, indica que o objeto comparador é menor que o 
        objeto comparado.
    se o resultado for igual a zero, os objetos são igualis
    se o resultado for maior que zero, indica que o objeto comparador é maior que o
        objeto comparado.
    Para utilizar o compareTo em uma classe generica, é necessario indicar que o
    generico <T> extende a classe Comparable<T>
    sintaxe:
    ListaClassificacao<T extends Comparable<T>>
 */

public class ListaClassificacao<T extends Comparable<T>> {
    private Object[] classificacao;
    int ultimo;
    
    @SuppressWarnings("unchecked")
    public ListaClassificacao(int tamanho){
        classificacao =  new Object[tamanho];
        ultimo = tamanho-1;
    }

public void adiciona(T info){
        if (classificacao[ultimo] == null){
            classificacao[ultimo] = info;
        }   
    
        classifica();
    }    
    
    private void classifica() {
        for (int ind = ultimo; ind >0 ; ind--){
            if(classificacao[ind - 1] == null){
                classificacao[ind-1] = classificacao[ind];
                classificacao[ind] = null;
            }
        }        
    }
    
    public String listar() {
        String retorno = "";
        for (Object t : classificacao) {
            if (t != null){
                retorno += t;
            }
            else{
                break;
            }
        }
        return retorno;
    }
    
    private void classifica2() {
        for (int ind = ultimo; ind > 0 ; ind--){
            if (classificacao[ind-1] == null){
                classificacao[ind-1] = classificacao[ind];
                classificacao[ind] = null;
            }
            else{
                T teste = (T) classificacao[ind-1];
                T teste2 = (T) classificacao[ind];
                if (teste.compareTo(teste2) < 0){
                    T aux = (T) classificacao[ind-1];
                    classificacao[ind-1] = classificacao[ind];
                    classificacao[ind] = aux;
                }
            }
        }    
    }
    
    // public void adiciona(T info){
    //     if (classificacao[ultimo] == null){
    //         classificacao[ultimo] = info;
    //     }
    //     else{
    //         T aux = (T) classificacao[ultimo];
    //         if (aux.compareTo(info) < 0){
    //             classificacao[ultimo] = info;
    //         }
    //     }
    
    //     classifica2();
    // }
}
