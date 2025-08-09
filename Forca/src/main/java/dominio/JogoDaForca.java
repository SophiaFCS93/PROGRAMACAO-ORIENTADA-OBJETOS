
package dominio;

import java.util.ArrayList;
import java.util.Random;
import servicos.TextFileApp;

/** Nesse jogo, o jogador deverá adivinhar a palavra sorteada, informando os palpites de letras existentes na palavra. 
 * Ao iniciar o jogo, será feito o sorteio da palavra que ficará oculta para o jogador. 
 * O adivinho terá até 15 tentativas para adivinhar a palavra oculta. Cada palpite do jogador consome uma tentativa. 
 * Caso exista a letra sugerida na palavra oculta, deverá ser exibida a posição que essa letra ocupa – em caso de repetição, exibir todas as posições.
 * Ao se completarem as 15 tentativas o jogo é finalizado e a palavra é exibida. 
 * Caso a palavra seja identificada até a 15ª tentativa, o jogador ganha o jogo. */

public class JogoDaForca {
    private String palavra;
    private ArrayList<String> palavrasjogo;
    private int numTentativas;
    private boolean venceu; 
    private ArrayList <String> letrasEscolhidas; //array que guarda as letras escolhidas pelo usuario
    
    //METODO CONSTRUTOR SEM PARAMETROS
    public JogoDaForca (){
        this.letrasEscolhidas = new ArrayList();//array que guarda as letras escolhidas pelo usuario
        this.numTentativas = 15; // numeto de tentativas é limitado em 15
    }
    
    //METODO CONSTRUTOR COM PARAMETROS
    public JogoDaForca(String palavra, ArrayList<String> palavrasjogo, int numTentativas, boolean venceu, ArrayList<String> letrasPalavra, String[] letras) {
        this.palavra = palavra;
        this.palavrasjogo = palavrasjogo;
        this.venceu = venceu;
        }

    //METODOS GETTER AND SETTER
    public String getPalavra() {
        return palavra;
    }

    public void setPalavra(String palavra) {
        this.palavra = palavra;
    }

    public ArrayList<String> getPalavrasjogo() {
        return palavrasjogo;
    }

    public void setPalavrasjogo(ArrayList<String> palavrasjogo) {
        this.palavrasjogo = palavrasjogo;
    }

    public int getNumTentativas() {
        return numTentativas;
    }

    public void setNumTentativas(int numTentativas) {
        this.numTentativas = numTentativas;
    }

    public boolean isVenceu() {
        return venceu;
    }

    public void setVenceu(boolean venceu) {
        this.venceu = venceu;
    }

    public ArrayList<String> getLetrasEscolhidas() {
        return letrasEscolhidas;
    }

    public void setLetrasEscolhidas(ArrayList<String> letrasEscolhidas) {
        this.letrasEscolhidas = letrasEscolhidas;
    }
    
    //METODOS NECESSÁRIOS A CLASSE
    
    //1. FAZ O SORTEIO DAS PALAVRAS, EM ORDEM ALEATORIA, CONFORME O ARQUIVO "PALAVRAS7LETRAS"
    public void sorteiaPalavraJogo(){
        
        this.palavrasjogo = TextFileApp.lerArquivo("palavras7letras");
        /*Utiliza o método "lerArquivo" da classe "TextFileApp" p/ ler o arquivo "palavras7letras" que contém as palavras.*/

        // sorteia uma palavra de forma randomica
        //usa um objeto Random para gerar um índice aleatório dentro do intervalo do tamanho da lista de palavras
        //A palavra é selecionada usando o índice aleatório gerado e é armazenada na variável "this.palavra"
        Random random = new Random();
        int indice = random.nextInt(this.palavrasjogo.size());
        this.palavra = this.palavrasjogo.get(indice);
        this.palavra = this.palavra.toUpperCase(); //A palavra escolhida é convertida para letras maiúsculas
        System.out.println(this.palavra);//a palavra sorteada em maiúsculas é exibida no console 
    }   
    
    //2.VERIFICA SE A LETRA EXISTE NA PALAVRA, RETORNA AS POSIÇÕES EM QUE ELA OCORRE E DIMINUI O NUMERO DE TENTATIVAS
    public ArrayList<Integer> verificaLetra(String letra) {
        
        ArrayList<Integer> posicoes = new ArrayList<>(); 
        // lista vazia para armazenar as posições onde a letra fornecida ocorre na palavra.
        
        char letrinha = letra.charAt(0);
        //Converte a string letra para um caractere por meio do comanda letra.charAt(0)
        //armazena o caractere gerado na variavel "letrinha"
        
        letrasEscolhidas.add(letra);
        //Adiciona a letra escolhida pelo usuario à lista "letrasEscolhidas"

        for (int i = 0; i < palavra.length(); i++) {
            if (letrinha == palavra.charAt(i)) {
                posicoes.add(i);
            }
        }
        verificaFimDoJogo(); //verifica se o jogo deve ser encerrado( acerto ou ao término das tentativas)
        numTentativas--; //Diminui o número de tentativas restantes
        return posicoes; //Retorna as posições onde a letra está presente na palavra sorteada
    }
    
    //3.VERIFICA SE O JOGO ACABOU 
    public boolean verificaFimDoJogo() {
    
        if (numTentativas == 0) {// Se o número de tentativas (numTentativas) chegou a zero, o jogador perdeu
            venceu = false;//define venceu como false (indicando que o jogador não venceu)  : PERDEU O JOGO
            return true; // retorna true - o fim do jogo!!!
        } else {
            boolean todasAsLetrasEncontradas = true;
            
            //Percorre cada letra da palavra oculta verificando se todas foram escolhidas pelo usuário 
             
            for (int i = 0; i < palavra.length(); i++) {
                String letra = Character.toString(palavra.charAt(i));
                if (!letrasEscolhidas.contains(letra)) {//Se alguma letra não foi escolhida (!letrasEscolhidas.contains(letra)) - JOGO CONTINUA!!
                    todasAsLetrasEncontradas = false; //se o jogo nao acabou,"todasAsLetrasEncontradas" se torna false
                    break;
                }
            }
            //Se todas as letras da palavra sorteadas foram escolhidas, "todasAsLetrasEncontradas" permanece true.
            if (todasAsLetrasEncontradas && numTentativas>=0) {//todas as letras encontradas + existem tentativas = o jogador venceu
                venceu = true;
                return true; //o jogador VENCEU!
            } else {
                return false;
                //nem todas as letras foram encontradas + existem tentativas: JOGO EM ANDAMENTO!!!
            }
        }
    }
}