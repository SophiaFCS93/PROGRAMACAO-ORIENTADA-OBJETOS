
package SuporteTec;

import java.util.HashSet;

/*A classe denominada Interpretadora terá um único campo: palavraChave, do tipo HashSet<String>;
O conjunto palavraChave deverá ser preenchido através da interpretação do problema descrito pelo usuário. 
Essa interpretação consistirá em ler o problema (do teclado) e separar as palavras lidas em um conjunto, 
sem repetição, para possibilitar a busca da solução pela classe SuporteTecnico. 

Na classe Interpretadora, utilize a classe StringTokenizer ou o método split() para separar a String em palavras. */

public class Interpretadora { 
    private HashSet<String> palavraChave; //unico campo que a classe possui
    private String[] frase;

    public Interpretadora() { //metodo construtor       
        this.palavraChave = new HashSet<String>();//deverá ser preenchido através da interpretação do problema descrito pelo usuário
    }    

    //metodos get e set
    public HashSet<String> getPalavraChave() {
        return palavraChave;
    }

    public void setPalavraChave(HashSet<String> palavraChave) {
        this.palavraChave = palavraChave;
    }      
    
    //-------------------INTERPRETAÇÃO)----------------------------------------
    public void interpretar(String str){
        palavraChave.clear(); //limpa todos os elementos eo ArrayList passa ter zero elementos. Evita lixo
        //sintaxe:variavelString.split( [separador[, limite]]);
        String[] frase = str.split("[;,.] *| +"); //quebra a frase e retira repetições.>>> Separadores: ; , ..     
        int i;
        for(i=0;i<frase.length;i++) //percorre o vetor(i até o tamanho do vetor)
            palavraChave.add(frase[i]);//insere no array frase  
        
    //metodo interpretar que lerá o problema e separar as palavras lidas em um conjunto sem repetição
    //usar o métodosplit(), que permite dividir/separar strings.
    //O método split() divide uma string em um array de strings de acordo com algum separador; Ex espaço em branco ou pontuação
    //O caractere separador é removido das substrings resultantes no array.
    //stringExemplo.split(" "); ----- tira os espaços presentes.
    //stringExemplo.split("."); ------ tira pontos finais
    //stringExemplo.split("@");------- separa o e-mail em duas partes a partir do @
    //stringExemplo.split(/\d+/); ---- tira os numeros
    //names.split(/\s*;\s*/) --------- tira os ponto-e-virgula ;
    //lista.split(","); -------------- tira as virgulas ,
    //data.split("-", 2); ------------ tira os traços -, o limite é 2
    //texto.split(/[;,]/); ----------- tira ponto-e-virgula e virgula
    }
} 

//OBS: 

//https://www.devmedia.com.br/javascript-split-dividindo-separando-strings/39254
//https://www.homehost.com.br/blog/javascript/split-javascript/

/*A string é um tipo de dado primitivo em JavaScript. Isso significa que ela não pode ter o seu valor modificado, 
    pois os tipos primitivos são sempre imutáveis.*/

/*o método SPLIT lê uma string e a divide com base em um separador, que pode ser um caractere qualquer ou uma expressão regular.
A seguir, ela verifica se há um limite definido e devolve o resultado em forma de array.
o método split não altera o conteúdo original da string.*/


